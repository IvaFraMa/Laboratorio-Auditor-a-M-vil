package com.google.maps.android.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public class RotationLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public int f648a;

    public RotationLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height;
        int i5;
        int i6 = this.f648a;
        if (i6 == 0) {
            super.dispatchDraw(canvas);
            return;
        }
        if (i6 == 1) {
            canvas.translate(getWidth(), 0.0f);
            canvas.rotate(90.0f, getWidth() / 2, 0.0f);
            height = getHeight() / 2;
            i5 = getWidth();
        } else if (i6 == 2) {
            canvas.rotate(180.0f, getWidth() / 2, getHeight() / 2);
            super.dispatchDraw(canvas);
        } else {
            canvas.translate(0.0f, getHeight());
            canvas.rotate(270.0f, getWidth() / 2, 0.0f);
            height = getHeight() / 2;
            i5 = -getWidth();
        }
        canvas.translate(height, i5 / 2);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i5, int i6) {
        int i7 = this.f648a;
        if (i7 != 1 && i7 != 3) {
            super.onMeasure(i5, i6);
            return;
        }
        super.onMeasure(i5, i6);
        setMeasuredDimension(getMeasuredHeight(), getMeasuredWidth());
    }

    public void setViewRotation(int i5) {
        this.f648a = ((i5 + 360) % 360) / 90;
    }
}
