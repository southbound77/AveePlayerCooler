package com.southbound.aveecooler

import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.PopupWindow
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.RelativeLayout

/** 1.2's "View" pop-up (com.daaw.C1777Oe1, popup_dialog_view): list size and Show Art, applied as they are tapped. */
class ViewPopup(anchor: View, size: Int, art: Boolean, private val onChange: (Int, Boolean) -> Unit) :
    PopupWindow(anchor.context, null, 0, R.style.MyListPopupWindowDarkStyle) {

    init {
        val root = View.inflate(anchor.context, R.layout.popup_dialog_view, null)
        val group: RadioGroup = root.findViewById(R.id.radioGroupOptions)
        val radios = listOf<RadioButton>(root.findViewById(R.id.radioViewSmall), root.findViewById(R.id.radioViewMedium), root.findViewById(R.id.radioViewLarge))
        val check: CheckBox = root.findViewById(R.id.chkShowArt)
        radios.getOrNull(size)?.let { group.check(it.id) }
        check.isChecked = art
        val changed = { onChange(radios.indexOfFirst { it.isChecked }.coerceAtLeast(0), check.isChecked) }
        check.setOnCheckedChangeListener { _, _ -> changed() }
        group.setOnCheckedChangeListener { _, _ -> changed() }
        dropDown(root, anchor)
    }
}

/** 1.2's "Sort" pop-up (com.daaw.OU0, dialog_sort) with NU0's choices. */
class SortPopup(anchor: View, private val onChange: () -> Unit) : PopupWindow(anchor.context, null, 0, R.style.MyListPopupWindowDarkStyle) {

    init {
        val ctx: Context = anchor.context
        val root = View.inflate(ctx, R.layout.dialog_sort, null)
        val box: LinearLayout = root.findViewById(R.id.layoutCheckOptions)
        val group: RadioGroup = root.findViewById(R.id.radioGroupOptions)
        val lp = RelativeLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { addRule(9, -1) }
        val now = Prefs.int(ctx, Prefs.SORT_MODE, 8)
        for ((mode, text) in MODES) {
            val r = RadioButton(ctx)
            r.tag = mode
            r.setText(text)
            group.addView(r, lp)
            if (mode == now) group.check(r.id)
        }
        val desc = CheckBox(ctx)
        desc.setText(R.string.sort_Descending)
        desc.isChecked = Prefs.int(ctx, Prefs.SORT_FLAGS, 0) and 1 != 0
        box.addView(desc, lp)
        val changed = {
            val mode = (0 until group.childCount).map { group.getChildAt(it) as RadioButton }.firstOrNull { it.isChecked }?.tag as? Int ?: 0
            Prefs.setInt(ctx, Prefs.SORT_MODE, mode)
            Prefs.setInt(ctx, Prefs.SORT_FLAGS, if (desc.isChecked) 1 else 0)
            onChange()
        }
        desc.setOnCheckedChangeListener { _, _ -> changed() }
        group.setOnCheckedChangeListener { _, _ -> changed() }
        dropDown(root, anchor)
    }

    private companion object {
        val MODES = listOf(8 to R.string.sort_mode_Default, 0 to R.string.sort_mode_Title, 1 to R.string.sort_mode_Artist,
            2 to R.string.sort_mode_Album, 3 to R.string.sort_mode_Path, 4 to R.string.sort_mode_DateAdded,
            5 to R.string.sort_mode_DateModified, 6 to R.string.sort_mode_Duration, 7 to R.string.sort_mode_Size)
    }
}

private fun PopupWindow.dropDown(root: View, anchor: View) {
    contentView = root
    height = ViewGroup.LayoutParams.WRAP_CONTENT
    width = ViewGroup.LayoutParams.WRAP_CONTENT
    isOutsideTouchable = true
    isFocusable = true
    showAsDropDown(anchor)
}
