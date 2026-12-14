package com.southbound.aveecooler

import android.annotation.SuppressLint
import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.viewpager.widget.PagerAdapter
import androidx.viewpager.widget.ViewPager

/** 1.2's CustomViewPager: the Library | Queue | Visualizer pages, with swiping that can be switched off. */
class SwipePager @JvmOverloads constructor(context: Context, attrs: AttributeSet? = null) : ViewPager(context, attrs) {
    /** Asked on every touch; false while something on a page (editor, chooser) needs the swipes. */
    var canSwipe: () -> Boolean = { true }

    override fun onInterceptTouchEvent(ev: MotionEvent): Boolean = canSwipe() && super.onInterceptTouchEvent(ev)

    @SuppressLint("ClickableViewAccessibility")
    override fun onTouchEvent(ev: MotionEvent): Boolean = canSwipe() && super.onTouchEvent(ev)

    /** Fixed pages made up front. */
    class Pages(private val views: List<View>) : PagerAdapter() {
        override fun getCount() = views.size
        override fun isViewFromObject(view: View, obj: Any) = view === obj
        override fun instantiateItem(container: ViewGroup, position: Int): Any {
            val v = views[position]
            if (v.parent == null) container.addView(v)
            return v
        }
        override fun destroyItem(container: ViewGroup, position: Int, obj: Any) {
            container.removeView(obj as View)
        }
    }
}
