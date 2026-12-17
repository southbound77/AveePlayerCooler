package com.daaw;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/** 1.2.252's row divider (LibraryFragment / PlaylistFragment): a 1 px line under every row, 1 px above the first. */
public class DividerItemDecoration extends RecyclerView.ItemDecoration {
    public Paint a;
    public int b;

    public DividerItemDecoration(int i, int i2) {
        Paint paint = new Paint();
        this.a = paint;
        this.b = i;
        paint.setColor(i2);
    }

    @Override
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        rect.left = 0;
        rect.right = 0;
        rect.bottom = this.b;
        if (recyclerView.getChildLayoutPosition(view) == 0) {
            rect.top = this.b;
        }
    }

    @Override
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount - 1; i++) {
            View childAt = recyclerView.getChildAt(i);
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).bottomMargin;
            canvas.drawRect(paddingLeft, bottom, width, this.b + bottom, this.a);
        }
    }
}
