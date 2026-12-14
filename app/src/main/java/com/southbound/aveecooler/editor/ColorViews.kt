package com.southbound.aveecooler.editor

import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent
import com.flask.colorpicker.ColorPickerView
import com.flask.colorpicker.slider.AlphaSlider
import com.flask.colorpicker.slider.LightnessSlider

/** Avee 1.2's colour wheel (QuadFlask ColorPicker) that keeps the touch inside scroll views. */
class MyColorPickerView(context: Context, attrs: AttributeSet?) : ColorPickerView(context, attrs) {
    override fun onTouchEvent(event: MotionEvent): Boolean {
        val handled = super.onTouchEvent(event)
        if ((event.action == MotionEvent.ACTION_DOWN || event.action == MotionEvent.ACTION_MOVE) && handled) {
            parent?.requestDisallowInterceptTouchEvent(true)
        }
        return handled
    }
}

class MyLightnessSlider(context: Context, attrs: AttributeSet?) : LightnessSlider(context, attrs) {
    override fun onTouchEvent(event: MotionEvent): Boolean {
        parent?.requestDisallowInterceptTouchEvent(true)
        return super.onTouchEvent(event)
    }
}

class MyAlphaSlider(context: Context, attrs: AttributeSet?) : AlphaSlider(context, attrs) {
    override fun onTouchEvent(event: MotionEvent): Boolean {
        parent?.requestDisallowInterceptTouchEvent(true)
        return super.onTouchEvent(event)
    }
}
