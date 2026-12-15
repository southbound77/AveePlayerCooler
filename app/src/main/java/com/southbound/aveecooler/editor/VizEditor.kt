package com.southbound.aveecooler.editor

import android.annotation.SuppressLint
import android.graphics.Color
import android.os.Handler
import android.os.Looper
import android.text.Editable
import android.text.InputType
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.GridLayout
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.PopupMenu
import android.widget.SeekBar
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.daaw.avee.comp.Common.MeasureDefs
import com.daaw.avee.comp.Visualizer.CustomComposition
import com.daaw.avee.comp.Visualizer.CustomPropertiesList
import com.daaw.avee.comp.Visualizer.CustomScene
import com.daaw.avee.comp.Visualizer.Elements.ElementsFactory
import com.daaw.avee.comp.Visualizer.Graphic.GraphicsUtils
import com.flask.colorpicker.ColorPickerView
import com.southbound.aveecooler.R
import com.southbound.vizengine.VizGLView
import java.io.File
import java.util.Locale

/**
 * Avee 1.2's visualizer editor (CustomizeVisDialog), on 1.2's own layouts:
 * element tree on the left with reset / add, the selected element's settings on the right
 * grouped by tag, and a detail editor for the tapped setting. Like 1.2 it is driven entirely by
 * each property's type string ("i 5 13", "f 0 1", "crgba", "sel A B", "_child A B", "mvarf a b", ...).
 */
class VizEditor(
    private val activity: AppCompatActivity,
    private val container: FrameLayout,
    private val engine: VizGLView,
    private val workspace: File,
    startScene: CustomScene,
    private val onSave: (CustomScene) -> Unit,
    private val onPickImage: ((String) -> Unit) -> Unit,
    private val onClose: () -> Unit,
) {
    private val inflater = LayoutInflater.from(activity)
    private val root: View = inflater.inflate(R.layout.dialog_customize_vis, container, false)
    private val handler = Handler(Looper.getMainLooper())
    private var scene: CustomScene = startScene
    private var selComp = -1
    private var selElem = -1 // -1 = the composition itself
    private val expanded = HashMap<String, Boolean>()

    // left
    private val tree: RecyclerView = root.findViewById(R.id.recyclerViewItems)
    private val addGrid: GridLayout = root.findViewById(R.id.expandAddElements)
    private val resetGrid: GridLayout = root.findViewById(R.id.expandReset)
    // right
    private val propsRoot: View = root.findViewById(R.id.view1RootView)
    private val propsContent: LinearLayout = root.findViewById(R.id.linearLayoutContent)
    private val title: TextView = root.findViewById(R.id.txtElementTitle)
    private val detailRoot: View = root.findViewById(R.id.propertyViewRoot)
    private val detailContent: LinearLayout = root.findViewById(R.id.layoutPropertyContent)

    private val pushRunnable = Runnable { engine.applyCustomization(scene) }
    private val saveRunnable = Runnable { onSave(scene) }


    /** Test hook: select an element and open its first setting (debug smoke test only). */
    fun debugSelectAndOpen(comp: Int, elem: Int) {
        select(comp, elem)
        handler.postDelayed({
            fun firstRow(g: ViewGroup): View? {
                for (i in 0 until g.childCount) {
                    val c = g.getChildAt(i)
                    if (c.id == R.id.elementRoot) return c
                    if (c is ViewGroup) firstRow(c)?.let { return it }
                }
                return null
            }
            firstRow(propsContent)?.performClick()
        }, 300)
    }

    fun dismiss() {
        handler.removeCallbacksAndMessages(null)
        onSave(scene)
        container.removeView(root)
    }

    /** Back button: close the detail, then the settings, then the editor. */
    fun onBack(): Boolean {
        when {
            detailRoot.visibility == View.VISIBLE -> detailRoot.visibility = View.GONE
            propsRoot.visibility == View.VISIBLE -> closeProperties()
            else -> onClose()
        }
        return true
    }

    // ------------------------------------------------------------------ helpers

    private fun dp(v: Int) = (v * activity.resources.displayMetrics.density).toInt()

    private fun toggle(show: View, hide: View) {
        hide.visibility = View.GONE
        if (show.visibility == View.VISIBLE) { show.visibility = View.GONE; return }
        show.alpha = 1f
        show.visibility = View.VISIBLE
        val sv = root.findViewById<android.widget.ScrollView>(R.id.scrollView1)
        sv.post { sv.fullScroll(View.FOCUS_DOWN) }
    }

    /** Value changed: update the picture right away (coalesced) and save a moment later. */
    private fun changed() {
        handler.removeCallbacks(pushRunnable)
        handler.postDelayed(pushRunnable, 16)
        handler.removeCallbacks(saveRunnable)
        handler.postDelayed(saveRunnable, 800)
    }

    /** Structure changed (child type, add, delete, move): rebuild and re-read the live scene. */
    private fun rebuild(full: Boolean, after: () -> Unit = {}) {
        val cb = VizGLView.SceneCallback { live ->
            scene = live
            refreshTree()
            currentList()?.let { showProperties(it) } ?: closeProperties()
            after()
            handler.removeCallbacks(saveRunnable)
            handler.postDelayed(saveRunnable, 300)
        }
        if (full) engine.rebuildForEditing(scene, workspace, cb) else engine.applyAndRead(scene, cb)
    }

    private fun currentList(): CustomPropertiesList? {
        val comp = scene.getEntry(selComp) ?: return null
        return if (selElem < 0) comp else comp.getData(selElem)
    }

    // ------------------------------------------------------------------ tree (left)

    private data class TreeItem(val comp: Int, val elem: Int, val label: String)

    private var items: List<TreeItem> = emptyList()

    private fun refreshTree() {
        val list = ArrayList<TreeItem>()
        for (c in 0 until scene.entryCount) {
            val comp = scene.getEntry(c) ?: continue
            list += TreeItem(c, -1, if (c == 0) "Final Composition" else "Composition $c")
            for (e in 0 until comp.entryCount) {
                val el = comp.getData(e) ?: continue
                list += TreeItem(c, e, el.getTypeName("?"))
            }
        }
        items = list
        @Suppress("NotifyDataSetChanged")
        treeAdapter.notifyDataSetChanged()
    }

    private val treeAdapter: RecyclerView.Adapter<RecyclerView.ViewHolder> by lazy { object : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
        override fun getItemViewType(position: Int) = if (items[position].elem < 0) 1 else 0
        override fun getItemCount() = items.size
        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
            val v = inflater.inflate(if (viewType == 1) R.layout.custom_section else R.layout.custom_simple_item, parent, false)
            return object : RecyclerView.ViewHolder(v) {}
        }

        override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
            val item = items[position]
            val v = holder.itemView
            v.findViewById<TextView>(R.id.txtItemLine1).text = item.label
            val selected = item.comp == selComp && item.elem == selElem && propsRoot.visibility == View.VISIBLE
            v.setBackgroundColor(if (selected) 0xFF8ED6F6.toInt() else Color.TRANSPARENT)
            v.findViewById<TextView>(R.id.txtItemLine1).setTextColor(if (selected) Color.WHITE else 0x8AFFFFFF.toInt())
            v.findViewById<View>(R.id.collapsible)?.visibility = if (treeCollapsed) View.GONE else View.VISIBLE
            v.setOnClickListener { select(item.comp, item.elem) }
            v.setOnLongClickListener { showItemMenu(v, item); true }
            v.findViewById<ImageButton>(R.id.btnItemMore).setOnClickListener { select(item.comp, item.elem) }
            v.findViewById<ImageButton>(R.id.btnItemMore).setOnLongClickListener { showItemMenu(v, item); true }
        }
    } }

    /** 1.2 (CustomizeVisDialog.D = screenWidthAtLeastX00): on screens 500dp+ wide the list keeps its names. */
    private val wide get() = activity.resources.configuration.screenWidthDp >= 500
    private val treeCollapsed get() = propsRoot.visibility == View.VISIBLE && !wide
    private val treeActions: View = root.findViewById(R.id.actionsElements)

    private fun refreshCollapse() {
        treeActions.visibility = if (treeCollapsed) View.GONE else View.VISIBLE
        if (treeCollapsed) { addGrid.visibility = View.GONE; resetGrid.visibility = View.GONE }
        @Suppress("NotifyDataSetChanged")
        treeAdapter.notifyDataSetChanged()
        tree.requestLayout()
    }

    private fun select(comp: Int, elem: Int) {
        selComp = comp
        selElem = elem
        detailRoot.visibility = View.GONE
        currentList()?.let { showProperties(it) }
        if (elem >= 0) engine.highlight(comp, elem)
        @Suppress("NotifyDataSetChanged")
        treeAdapter.notifyDataSetChanged()
    }

    private fun showItemMenu(anchor: View, item: TreeItem) {
        val menu = PopupMenu(activity, anchor)
        if (item.elem >= 0) {
            menu.menu.add(0, 1, 0, "Move Up")
            menu.menu.add(0, 2, 1, "Move Down")
            menu.menu.add(0, 3, 2, "Duplicate")
            menu.menu.add(0, 4, 3, "Delete")
        } else if (item.comp > 0) {
            menu.menu.add(0, 5, 0, "Delete")
        } else return
        menu.setOnMenuItemClickListener { mi ->
            val comp = scene.getEntry(item.comp) ?: return@setOnMenuItemClickListener true
            when (mi.itemId) {
                1, 2 -> {
                    val to = item.elem + if (mi.itemId == 1) -1 else 1
                    if (to in 0 until comp.entryCount) {
                        val a = comp.getData(item.elem); val b = comp.getData(to)
                        comp.setEntry(item.elem, b); comp.setEntry(to, a)
                        if (selComp == item.comp && selElem == item.elem) selElem = to
                        rebuild(full = true)
                    }
                }
                3 -> { comp.createDataEntryClonedFrom(comp.getData(item.elem)); rebuild(full = true) }
                4 -> {
                    comp.removeEntry(item.elem)
                    if (selComp == item.comp) { selElem = -1; propsRoot.visibility = View.GONE }
                    rebuild(full = true)
                }
                5 -> {
                    scene.removeEntry(item.comp)
                    selComp = -1; propsRoot.visibility = View.GONE
                    rebuild(full = true)
                }
            }
            true
        }
        menu.show()
    }

    /** "+" grid, in 1.2's order (COMPOSITION, TEXT, BARS, ...), limited to what the engine supports. */
    private fun buildAddGrid() {
        addGrid.removeAllViews()
        val supported = ElementsFactory.getAddableTypeNames()
        val order = listOf("Composition", "Text", "Bars", "Particles", "Image", "AudioProvider",
            "BlurEffect", "RgbSplitEffect", "MotionBlurEffect", "MirrorEffect")
        for (type in order) {
            if (type != "Composition" && type !in supported) continue
            val v = inflater.inflate(R.layout.dialog_custom_vis_add_element, addGrid, false)
            val btn = v.findViewById<Button>(R.id.btnElement)
            btn.text = type.uppercase(Locale.US)
            btn.setOnClickListener { addElement(type) }
            addGrid.addView(v)
        }
    }

    private fun addElement(type: String) {
        addGrid.visibility = View.GONE
        if (type == "Composition") {
            scene.createDataEntry().putChildTypeValue("Composition")
            val newComp = scene.entryCount - 1
            rebuild(full = true) { select(newComp, -1) }
            return
        }
        val c = if (selComp >= 0) selComp else 0
        val comp = scene.getEntry(c) ?: return
        comp.createDataEntry().putChildTypeValue(type)
        val newIdx = comp.entryCount - 1
        rebuild(full = true) { select(c, newIdx) }
    }

    private fun resetAll() {
        resetGrid.visibility = View.GONE
        val base = scene.basedOnTemplate
        val fresh = try {
            com.southbound.vizengine.VizTemplates.loadBuiltIn(activity, if (base in 0 until com.southbound.vizengine.VizTemplates.BUILT_IN_COUNT) base else 0)
        } catch (e: Exception) { null } ?: return
        scene = fresh
        selComp = -1; selElem = -1
        closeProperties()
        rebuild(full = true)
    }

    // ------------------------------------------------------------------ settings (right)

    private fun closeProperties() {
        propsRoot.visibility = View.GONE
        detailRoot.visibility = View.GONE
        refreshCollapse()
    }

    private fun showInfo() {
        val list = currentList() ?: return
        Toast.makeText(activity, list.getTypeName(""), Toast.LENGTH_SHORT).show()
    }

    /** 1.2's per-element reset: replace it with a fresh element of the same type. */
    private fun resetElement() {
        val comp = scene.getEntry(selComp) ?: return
        if (selElem < 0) return
        val type = comp.getData(selElem)?.getTypeName("") ?: return
        val fresh = CustomPropertiesList(0, org.json.JSONObject(), null)
        fresh.putChildTypeValue(type)
        comp.setEntry(selElem, fresh)
        rebuild(full = true)
    }

    private fun showProperties(list: CustomPropertiesList) {
        propsRoot.visibility = View.VISIBLE
        refreshCollapse()
        title.text = prettyName(list.getTypeName(if (selElem < 0) "Composition" else ""))
        propsContent.removeAllViews()
        addGroups(list, propsContent, "")
    }

    private fun addGroups(list: CustomPropertiesList, into: ViewGroup, path: String) {
        for ((tag, entries) in list.GetAllPropertiesGroupedSortedByOrder()) {
            val group = inflater.inflate(R.layout.dialog_customize_vis_element_group, into, false)
            val content = group.findViewById<LinearLayout>(R.id.linearLayoutContent)
            val arrow = group.findViewById<ImageView>(R.id.btnExpand)
            group.findViewById<TextView>(R.id.groupTitle).text = prettyTag(tag)
            var rows = 0
            for (t in entries) if (addRow(list, t.obj1, content, "$path/$tag")) rows++
            if (rows == 0) continue
            val key = "$path/$tag"
            fun apply(open: Boolean) {
                content.visibility = if (open) View.VISIBLE else View.GONE
                arrow.rotation = if (open) -90f else 0f
            }
            apply(expanded[key] ?: true)
            group.findViewById<View>(R.id.groupHeader).setOnClickListener {
                val open = !(expanded[key] ?: true)
                expanded[key] = open
                apply(open)
            }
            into.addView(group)
        }
    }

    /** One setting row, by its type string (port of 1.2's C8887uv.m). Returns false for hidden types. */
    private fun addRow(list: CustomPropertiesList, key: String, into: ViewGroup, path: String): Boolean {
        val type = list.getPropertyType(key)
        val parts = type.trim().split(Regex("\\s+"))
        val kind = parts.firstOrNull() ?: return false
        val label = prettyName(key)
        return when (kind) {
            "i" -> if (parts.size >= 3) { barRow(list, key, label, into, parts[1].toFloat(), parts[2].toFloat(), true); true } else false
            "f" -> if (parts.size >= 3) { barRow(list, key, label, into, parts[1].toFloat(), parts[2].toFloat(), false); true } else false
            "f2" -> if (parts.size >= 3) { barXyRow(list, key, label, into, parts[1].toFloat(), parts[2].toFloat()); true } else false
            "b", "pb" -> { toggleRow(list, key, label, into); true }
            "crgb", "crgba", "crgb_hl" -> { colorRow(list, key, label, into, alpha = kind == "crgba", hsl = false, floats = false); true }
            "chsl4f", "chsla4f" -> { colorRow(list, key, label, into, alpha = kind == "chsla4f", hsl = true, floats = true); true }
            "crgb4f", "crgba4f" -> { colorRow(list, key, label, into, alpha = kind == "crgba4f", hsl = false, floats = true); true }
            "txt", "ptxt", "etxt" -> { textRow(list, key, label, into); true }
            "img", "pimg", "asset", "passet" -> { imageRow(list, key, label, into, parts.drop(1)); true }
            "sel" -> { selRow(list, key, label, into, parts.drop(1)); true }
            "mvarf", "mvarf2", "mea" -> {
                val min = parts.getOrNull(1)?.toFloatOrNull() ?: -10f
                val max = parts.getOrNull(2)?.toFloatOrNull() ?: 10f
                varRow(list, key, label, into, min, max, kind == "mvarf2"); true
            }
            "_child" -> { childRow(list, key, label, into, parts.drop(1), path); true }
            "_dyn" -> { list.getChild(key)?.let { addGroups(it, into, "$path/$key") }; true }
            else -> false
        }
    }

    // ---- rows

    private fun fmt(v: Float, int: Boolean) =
        if (int) v.toInt().toString() else String.format(Locale.US, "%.3f", v).trimEnd('0').trimEnd('.').ifEmpty { "0" }

    private fun setLine(bg: View, value: View, f: Float) {
        bg.post { value.layoutParams = value.layoutParams.apply { width = (bg.width * f.coerceIn(0f, 1f)).toInt().coerceAtLeast(1) }; value.requestLayout() }
    }

    private fun barRow(list: CustomPropertiesList, key: String, label: String, into: ViewGroup, min: Float, max: Float, int: Boolean) {
        val row = inflater.inflate(R.layout.dialog_customize_vis_element_bar, into, false)
        row.findViewById<TextView>(R.id.title).text = label
        val txt = row.findViewById<TextView>(R.id.txtValue)
        val bg = row.findViewById<View>(R.id.lineBarBg); val line = row.findViewById<View>(R.id.lineBarValue)
        fun get() = if (int) list.getPropertyInt(key, 0).toFloat() else list.getPropertyFloat(key, 0f)
        fun show() { val v = get(); txt.text = fmt(v, int); setLine(bg, line, if (max > min) (v - min) / (max - min) else 0f) }
        show()
        row.findViewById<View>(R.id.elementRoot).setOnClickListener {
            openDetail(R.layout.dialog_customize_vis_elementdetail_bar, label) { d ->
                val dt = d.findViewById<TextView>(R.id.txtValue)
                val dbg = d.findViewById<View>(R.id.lineBarBg); val dl = d.findViewById<View>(R.id.lineBarValue)
                val seek = d.findViewById<InfiniteSeekBar>(R.id.iSeekBar)
                val edit = d.findViewById<EditText>(R.id.iEditTxt)
                var fromCode = false
                fun set(v0: Float, fromEdit: Boolean) {
                    val v = v0.coerceIn(min, max)
                    if (int) list.putPropertyIntValue(key, Math.round(v)) else list.putPropertyFloatValue(key, v)
                    val shown = get()
                    dt.text = fmt(shown, int); setLine(dbg, dl, if (max > min) (shown - min) / (max - min) else 0f)
                    if (!fromEdit) { fromCode = true; edit.setText(fmt(shown, int)); fromCode = false }
                    show(); changed()
                }
                seek.setStep(if (int) 1f else (max - min) / 100f)
                seek.setProgress(get())
                dt.text = fmt(get(), int); setLine(dbg, dl, if (max > min) (get() - min) / (max - min) else 0f)
                edit.inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_SIGNED or (if (int) 0 else InputType.TYPE_NUMBER_FLAG_DECIMAL)
                edit.setText(fmt(get(), int))
                seek.setOnProgressChangeListener { s, v, _ ->
                    val c = v.coerceIn(min, max)
                    if (c != v) s.setProgress(c)
                    set(c, false)
                }
                edit.addTextChangedListener(afterText { if (!fromCode) it.toFloatOrNull()?.let { v -> set(v, true); seek.setProgress(get()) } })
            }
        }
        into.addView(row)
    }

    private fun barXyRow(list: CustomPropertiesList, key: String, label: String, into: ViewGroup, min: Float, max: Float) {
        val row = inflater.inflate(R.layout.dialog_customize_vis_element_bar_xy, into, false)
        row.findViewById<TextView>(R.id.title).text = label
        val txt = row.findViewById<TextView>(R.id.txtValue)
        fun get() = list.getPropertyVec2f(key, com.daaw.avee.Common.Vec2f(0f, 0f))
        fun frac(v: Float) = if (max > min) (v - min) / (max - min) else 0f
        fun show(r: View) {
            val v = get()
            r.findViewById<TextView>(R.id.txtValue).text = "${fmt(v.x, false)}, ${fmt(v.y, false)}"
            setLine(r.findViewById(R.id.lineBarBgX), r.findViewById(R.id.lineBarValueX), frac(v.x))
            setLine(r.findViewById(R.id.lineBarBgY), r.findViewById(R.id.lineBarValueY), frac(v.y))
        }
        show(row)
        txt.tag = key
        row.findViewById<View>(R.id.elementRoot).setOnClickListener {
            openDetail(R.layout.dialog_customize_vis_elementdetail_bar_xy, label) { d ->
                show(d)
                val sx = d.findViewById<InfiniteSeekBar>(R.id.iSeekBarX); val sy = d.findViewById<InfiniteSeekBar>(R.id.iSeekBarY)
                val ex = d.findViewById<EditText>(R.id.iEditTxt); val ey = d.findViewById<EditText>(R.id.editTxtY)
                val step = (max - min) / 40f
                sx.setStep(step); sy.setStep(step)
                sx.setProgress(get().x); sy.setProgress(get().y)
                ex.setText(fmt(get().x, false)); ey.setText(fmt(get().y, false))
                var fromCode = false
                fun set(x: Float?, y: Float?, fromEdit: Boolean) {
                    val v = get()
                    val nv = com.daaw.avee.Common.Vec2f((x ?: v.x).coerceIn(min, max), (y ?: v.y).coerceIn(min, max))
                    list.putPropertyVec2fValue(key, nv)
                    show(d); show(row)
                    if (!fromEdit) { fromCode = true; ex.setText(fmt(nv.x, false)); ey.setText(fmt(nv.y, false)); fromCode = false }
                    changed()
                }
                sx.setOnProgressChangeListener { _, v, _ -> set(v, null, false) }
                sy.setOnProgressChangeListener { _, v, _ -> set(null, v, false) }
                ex.addTextChangedListener(afterText { if (!fromCode) it.toFloatOrNull()?.let { v -> set(v, null, true); sx.setProgress(get().x) } })
                ey.addTextChangedListener(afterText { if (!fromCode) it.toFloatOrNull()?.let { v -> set(null, v, true); sy.setProgress(get().y) } })
            }
        }
        into.addView(row)
    }

    private fun toggleRow(list: CustomPropertiesList, key: String, label: String, into: ViewGroup) {
        val row = inflater.inflate(R.layout.dialog_customize_vis_element_toggle, into, false)
        row.findViewById<TextView>(R.id.title).text = label
        val cb = row.findViewById<CheckBox>(R.id.checkbox)
        cb.isChecked = list.getPropertyBool(key, false)
        cb.setOnCheckedChangeListener { _, on -> list.putPropertyBoolValue(key, on); changed() }
        row.findViewById<View>(R.id.elementRoot).setOnClickListener { cb.toggle() }
        into.addView(row)
    }

    private fun colorRow(list: CustomPropertiesList, key: String, label: String, into: ViewGroup, alpha: Boolean, hsl: Boolean, floats: Boolean) {
        val row = inflater.inflate(R.layout.dialog_customize_vis_element_crgba, into, false)
        row.findViewById<TextView>(R.id.title).text = label
        fun get(): Int = if (!floats) list.getPropertyInt(key, -1) else {
            val f = list.getPropertyArray4f(key, floatArrayOf(1f, 1f, 1f, 1f))
            if (hsl) GraphicsUtils.hlsa1ColorToInt(f) else GraphicsUtils.f4ColorToIntColor(f)
        }
        fun put(c0: Int) {
            val c = if (alpha) c0 else (c0 or 0xFF000000.toInt())
            if (!floats) list.putPropertyIntValue(key, c) else {
                val f = FloatArray(4)
                if (hsl) GraphicsUtils.intColorToHlsa1(f, c) else GraphicsUtils.intColorToF4Color(f, c)
                list.putPropertyArray4fValue(key, f)
            }
        }
        fun show(r: View) {
            val c = get()
            r.findViewById<TextView>(R.id.txtValue).text = String.format(Locale.US, "%08X", c)
            r.findViewById<View>(R.id.solidValue).setBackgroundColor(c)
        }
        show(row)
        row.findViewById<View>(R.id.elementRoot).setOnClickListener {
            openDetail(R.layout.dialog_customize_vis_elementdetail_crgba, label) { d ->
                show(d)
                val picker = d.findViewById<ColorPickerView>(R.id.colorPicker)
                val light = d.findViewById<MyLightnessSlider>(R.id.lightnessSlider)
                val alphaSlider = d.findViewById<MyAlphaSlider>(R.id.alphaSlider)
                picker.setLightnessSlider(light)
                if (alpha) picker.setAlphaSlider(alphaSlider) else alphaSlider.visibility = View.GONE
                picker.setInitialColor(get(), false)
                picker.addOnColorChangedListener { c -> put(c); show(d); show(row); changed() }
            }
        }
        into.addView(row)
    }

    private fun textRow(list: CustomPropertiesList, key: String, label: String, into: ViewGroup) {
        val row = inflater.inflate(R.layout.dialog_customize_vis_element_txt, into, false)
        row.findViewById<TextView>(R.id.title).text = label
        val txt = row.findViewById<TextView>(R.id.txtValue)
        txt.text = list.getPropertyString(key, "")
        row.findViewById<View>(R.id.elementRoot).setOnClickListener {
            openDetail(R.layout.dialog_customize_vis_elementdetail_txt, label) { d ->
                val dt = d.findViewById<TextView>(R.id.txtValue)
                dt.text = list.getPropertyString(key, "")
                val edit = d.findViewById<EditText>(R.id.editTxt)
                edit.setText(list.getPropertyString(key, ""))
                edit.addTextChangedListener(afterText { list.putPropertyStringValue(key, it); dt.text = it; txt.text = it; changed() })
            }
        }
        into.addView(row)
    }

    private fun imageRow(list: CustomPropertiesList, key: String, label: String, into: ViewGroup, options: List<String>) {
        val row = inflater.inflate(R.layout.dialog_customize_vis_element_image, into, false)
        row.findViewById<TextView>(R.id.title).text = label
        fun showValue(r: View) {
            val v = list.getPropertyString(key, "")
            r.findViewById<View>(R.id.elemValue)?.findViewById<TextView>(R.id.txt0)?.text = imageName(v)
        }
        showValue(row)
        row.findViewById<View>(R.id.elementRoot).setOnClickListener {
            openDetail(R.layout.dialog_customize_vis_elementdetail_image, label) { d ->
                showValue(d)
                val edit = d.findViewById<EditText>(R.id.editTxt)
                d.findViewById<TextView>(R.id.txtV)?.text = list.getPropertyString(key, "")
                edit?.setText(list.getPropertyString(key, ""))
                var fromCode = false
                fun set(v: String) {
                    list.putPropertyStringValue(key, v)
                    showValue(d); showValue(row)
                    d.findViewById<TextView>(R.id.txtV)?.text = v
                    fromCode = true; edit?.setText(v); fromCode = false
                    rebuild(full = false)
                }
                edit?.addTextChangedListener(afterText { if (!fromCode) { list.putPropertyStringValue(key, it); changed() } })
                val box = d.findViewById<LinearLayout>(R.id.layoutContent)
                box?.removeAllViews()
                for (opt in options) {
                    val ov = inflater.inflate(R.layout.dialog_customize_vis_element_asset_elem, box, false)
                    ov.findViewById<TextView>(R.id.txt0)?.text = imageName(opt)
                    ov.findViewById<View>(R.id.btn0)?.setOnClickListener { set(opt) }
                    box?.addView(ov)
                }
                d.findViewById<Button>(R.id.btnValue)?.setOnClickListener { onPickImage { local -> set(local) } }
                d.findViewById<Button>(R.id.btnResetValue)?.setOnClickListener { set(options.firstOrNull() ?: "") }
            }
        }
        into.addView(row)
    }

    private fun selRow(list: CustomPropertiesList, key: String, label: String, into: ViewGroup, options: List<String>) {
        val row = inflater.inflate(R.layout.dialog_customize_vis_element_sel, into, false)
        row.findViewById<TextView>(R.id.title).text = label
        val spinner = row.findViewById<Spinner>(R.id.spinnerType)
        spinner.adapter = whiteAdapter(options.map { prettyName(it) })
        val cur = list.getPropertySelectString(key, options.firstOrNull() ?: "")
        spinner.setSelection(options.indexOf(cur).coerceAtLeast(0), false)
        spinner.onItemSelectedListener = onSelected { pos ->
            if (options[pos] != list.getPropertySelectString(key, "")) {
                list.putPropertySelectStringValue(key, options[pos]); changed()
            }
        }
        into.addView(row)
    }

    private fun childRow(list: CustomPropertiesList, key: String, label: String, into: ViewGroup, types: List<String>, path: String) {
        val child = list.getChild(key) ?: return
        val row = inflater.inflate(R.layout.dialog_customize_vis_element_child, into, false)
        row.findViewById<TextView>(R.id.title).text = label
        val spinner = row.findViewById<Spinner>(R.id.spinnerType)
        spinner.adapter = whiteAdapter(types.map { prettyName(it) })
        spinner.setSelection(types.indexOf(child.getTypeName("")).coerceAtLeast(0), false)
        spinner.onItemSelectedListener = onSelected { pos ->
            if (types[pos] != child.getTypeName("")) {
                child.putChildTypeValue(types[pos])
                rebuild(full = false) // the new type brings its own settings
            }
        }
        addGroups(child, row.findViewById(R.id.linearLayoutContent), "$path/$key")
        into.addView(row)
    }

    /** "mvarf": one or more animated values ("Constant 1 1;beat 0.5 0.5"), like 1.2's var bar. */
    private fun varRow(list: CustomPropertiesList, key: String, label: String, into: ViewGroup, min: Float, max: Float, twoD: Boolean) {
        val row = inflater.inflate(R.layout.dialog_customize_vis_element_var_bar, into, false)
        row.findViewById<TextView>(R.id.title).text = label
        fun vars(): MutableList<Triple<String, Float, Float>> =
            list.getPropertyString(key, "Constant 0 0").split(";").mapNotNull { s ->
                val p = s.trim().split(Regex("\\s+"))
                if (p.isEmpty() || p[0].isEmpty()) null
                else Triple(p[0], p.getOrNull(1)?.toFloatOrNull() ?: 0f, p.getOrNull(2)?.toFloatOrNull() ?: (p.getOrNull(1)?.toFloatOrNull() ?: 0f))
            }.toMutableList()
        fun store(v: List<Triple<String, Float, Float>>) {
            list.putPropertyStringValue(key, v.joinToString(";") { String.format(Locale.US, "%s %f %f", it.first, it.second, it.third) })
        }
        fun show(r: View) {
            val v = vars()
            r.findViewById<TextView>(R.id.txtValue).text = v.joinToString(" + ") {
                if (it.first == MeasureDefs.Constant) fmt(it.second, false) + (if (twoD) ", " + fmt(it.third, false) else "")
                else prettyName(it.first)
            }
            val x = v.firstOrNull()?.second ?: 0f
            setLine(r.findViewById(R.id.lineBarBg), r.findViewById(R.id.lineBarValue), if (max > min) (x - min) / (max - min) else 0f)
        }
        show(row)
        val measures = if (twoD) MeasureDefs.measures2dMVar.toList() else MeasureDefs.measures1dMVar.toList()
        row.findViewById<View>(R.id.elementRoot).setOnClickListener {
            openDetail(R.layout.dialog_customize_vis_elementdetail_var_bar, label) { d ->
                val box = d.findViewById<LinearLayout>(R.id.varContainer)
                fun build() {
                    box.removeAllViews()
                    show(d)
                    val v = vars()
                    v.forEachIndexed { i, (m, a, b) ->
                        val e = inflater.inflate(R.layout.dialog_customize_vis_element_var_bar_elem, box, false)
                        val sp = e.findViewById<Spinner>(R.id.spinnerType)
                        sp.adapter = whiteAdapter(measures.map { prettyName(it) })
                        sp.setSelection(measures.indexOf(m).coerceAtLeast(0), false)
                        val ea = e.findViewById<EditText>(R.id.editTxt); val eb = e.findViewById<EditText>(R.id.editTxt2)
                        val sa = e.findViewById<SeekBar>(R.id.seekBar); val sb = e.findViewById<SeekBar>(R.id.seekBar2)
                        ea.setText(fmt(a, false)); eb.setText(fmt(b, false))
                        sa.max = 1000; sb.max = 1000
                        fun toSeek(x: Float) = if (max > min) (((x - min) / (max - min)) * 1000).toInt().coerceIn(0, 1000) else 0
                        fun fromSeek(p: Int) = min + (max - min) * p / 1000f
                        sa.progress = toSeek(a); sb.progress = toSeek(b)
                        var fromCode = false
                        fun upd(nm: String? = null, na: Float? = null, nb: Float? = null) {
                            val cur = vars()
                            if (i >= cur.size) return
                            val o = cur[i]
                            val aa = na ?: o.second
                            val bb = nb ?: if (twoD) o.third else aa
                            cur[i] = Triple(nm ?: o.first, aa, bb)
                            store(cur); show(d); show(row); changed()
                        }
                        sp.onItemSelectedListener = onSelected { pos -> if (measures[pos] != vars().getOrNull(i)?.first) upd(nm = measures[pos]) }
                        ea.addTextChangedListener(afterText { if (!fromCode) it.toFloatOrNull()?.let { x -> upd(na = x); fromCode = true; sa.progress = toSeek(x); fromCode = false } })
                        eb.addTextChangedListener(afterText { if (!fromCode) it.toFloatOrNull()?.let { x -> upd(nb = x); fromCode = true; sb.progress = toSeek(x); fromCode = false } })
                        sa.setOnSeekBarChangeListener(onSeek { p -> if (!fromCode) { val x = fromSeek(p); upd(na = x); fromCode = true; ea.setText(fmt(x, false)); fromCode = false } })
                        sb.setOnSeekBarChangeListener(onSeek { p -> if (!fromCode) { val x = fromSeek(p); upd(nb = x); fromCode = true; eb.setText(fmt(x, false)); fromCode = false } })
                        if (!twoD) { e.findViewById<View>(R.id.hintB)?.visibility = View.GONE; sb.visibility = View.GONE; eb.visibility = View.GONE }
                        box.addView(e)
                    }
                }
                build()
                d.findViewById<Button>(R.id.btnAdd).setOnClickListener {
                    val v = vars(); v.add(Triple(MeasureDefs.beat, 0.5f, 0.5f)); store(v); build(); changed()
                }
                d.findViewById<Button>(R.id.btnRemove).setOnClickListener {
                    val v = vars(); if (v.size > 1) { v.removeAt(v.size - 1); store(v); build(); changed() }
                }
            }
        }
        into.addView(row)
    }

    // ---- detail panel (dialog_customize_vis_2)

    private fun openDetail(layout: Int, label: String, bind: (View) -> Unit) {
        detailContent.removeAllViews()
        val d = inflater.inflate(layout, detailContent, false)
        d.findViewById<TextView>(R.id.title)?.text = label
        d.findViewById<View>(R.id.elementDetailContent)?.visibility = View.VISIBLE
        detailContent.addView(d)
        detailRoot.visibility = View.VISIBLE
        detailRoot.animate().cancel()
        detailRoot.alpha = 0f
        detailRoot.animate().alpha(1f).setDuration(150).start()
        bind(d)
    }

    // ---- small utilities

    private fun whiteAdapter(items: List<String>) =
        object : ArrayAdapter<String>(activity, android.R.layout.simple_spinner_item, items) {
            override fun getView(position: Int, convertView: View?, parent: ViewGroup): View =
                super.getView(position, convertView, parent).also { (it as? TextView)?.apply { setTextColor(0xDEFFFFFF.toInt()); textSize = 12f } }
        }.apply { setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }

    private fun onSelected(f: (Int) -> Unit) = object : AdapterView.OnItemSelectedListener {
        override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) = f(position)
        override fun onNothingSelected(parent: AdapterView<*>?) {}
    }

    private fun onSeek(f: (Int) -> Unit) = object : SeekBar.OnSeekBarChangeListener {
        override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) { if (fromUser) f(progress) }
        override fun onStartTrackingTouch(seekBar: SeekBar?) {}
        override fun onStopTrackingTouch(seekBar: SeekBar?) {}
    }

    private fun afterText(f: (String) -> Unit) = object : TextWatcher {
        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        override fun afterTextChanged(s: Editable?) = f(s?.toString() ?: "")
    }

    // runs last, after every property above is initialised
    init {
        container.addView(root, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))
        // keep the editor clear of the status bar, navigation bar and camera cutout
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
            val bars = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.systemBars() or androidx.core.view.WindowInsetsCompat.Type.displayCutout())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        androidx.core.view.ViewCompat.requestApplyInsets(root)
        tree.layoutManager = LinearLayoutManager(activity)
        tree.adapter = treeAdapter
        root.findViewById<ImageButton>(R.id.btnExpandAdd).setOnClickListener { toggle(addGrid, resetGrid) }
        root.findViewById<ImageButton>(R.id.btnExpandReset).setOnClickListener { toggle(resetGrid, addGrid) }
        root.findViewById<Button>(R.id.btnReset).setOnClickListener { resetAll() }
        root.findViewById<ImageButton>(R.id.btnBack).setOnClickListener { closeProperties() }
        root.findViewById<ImageButton>(R.id.btnResetElement).setOnClickListener { resetElement() }
        root.findViewById<ImageButton>(R.id.btnInfo).setOnClickListener { showInfo() }
        root.findViewById<ImageButton>(R.id.btnClose).setOnClickListener { detailRoot.visibility = View.GONE }
        buildAddGrid()
        // get the live scene so every property carries its type and group
        engine.rebuildForEditing(scene, workspace) { live -> scene = live; refreshTree() }
    }

    companion object {
        /** "0_general" -> "General", like 1.2's group headers. */
        fun prettyTag(tag: String): String {
            val t = tag.substringAfter('_', tag).replace('_', ' ')
            return prettyName(t.replaceFirstChar { it.uppercase() })
        }

        /** Port of 1.2's property naming: "sampleOutCountPower" -> "Sample Out Count Power". */
        fun prettyName(key: String): String {
            if (key.isEmpty()) return key
            val k = key.removePrefix("_")
            val sb = StringBuilder()
            sb.append(k[0].uppercaseChar())
            var prevSplit = k[0].isDigit()
            for (i in 1 until k.length) {
                val c = k[i]
                val split = c.isUpperCase() || c.isDigit()
                if (prevSplit && split) sb.append(' ') else if (split && !k[i - 1].isUpperCase() && !k[i - 1].isDigit()) sb.append(' ')
                sb.append(c)
                prevSplit = !split
            }
            return sb.toString().replace("  ", " ")
        }

        fun imageName(v: String): String = when {
            v.isEmpty() -> "Album art"
            v.startsWith("internalres:") -> v.removePrefix("internalres:")
            v.startsWith("local:") -> v.removePrefix("local:")
            v.startsWith("composition:") -> "Composition " + v.removePrefix("composition:")
            else -> v.substringAfterLast('/')
        }
    }
}
