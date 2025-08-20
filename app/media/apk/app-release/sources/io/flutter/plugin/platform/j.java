package io.flutter.plugin.platform;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public final class j extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public int f1656a;

    /* renamed from: b  reason: collision with root package name */
    public int f1657b;
    public int c;

    /* renamed from: d  reason: collision with root package name */
    public int f1658d;

    /* renamed from: e  reason: collision with root package name */
    public a3.b f1659e;

    /* renamed from: f  reason: collision with root package name */
    public h f1660f;

    /* renamed from: g  reason: collision with root package name */
    public i f1661g;

    public j(Context context) {
        super(context);
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Canvas lockHardwareCanvas;
        h hVar = this.f1660f;
        if (hVar == null) {
            super.draw(canvas);
            Log.e("PlatformViewWrapper", "Platform view cannot be composed without a RenderTarget.");
            return;
        }
        Surface surface = hVar.getSurface();
        if (surface.isValid()) {
            lockHardwareCanvas = surface.lockHardwareCanvas();
            if (lockHardwareCanvas == null) {
                invalidate();
                return;
            }
            try {
                lockHardwareCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                super.draw(lockHardwareCanvas);
                return;
            } finally {
                this.f1660f.scheduleFrame();
                surface.unlockCanvasAndPost(lockHardwareCanvas);
            }
        }
        Log.e("PlatformViewWrapper", "Platform view cannot be composed without a valid RenderTarget surface.");
    }

    public ViewTreeObserver.OnGlobalFocusChangeListener getActiveFocusListener() {
        return this.f1661g;
    }

    public int getRenderTargetHeight() {
        h hVar = this.f1660f;
        if (hVar != null) {
            return hVar.getHeight();
        }
        return 0;
    }

    public int getRenderTargetWidth() {
        h hVar = this.f1660f;
        if (hVar != null) {
            return hVar.getWidth();
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        invalidate();
        return super.invalidateChildInParent(iArr, rect);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i5;
        float f6;
        if (this.f1659e == null) {
            return super.onTouchEvent(motionEvent);
        }
        Matrix matrix = new Matrix();
        int action = motionEvent.getAction();
        if (action == 0) {
            int i6 = this.c;
            this.f1656a = i6;
            i5 = this.f1658d;
            this.f1657b = i5;
            f6 = i6;
        } else if (action == 2) {
            matrix.postTranslate(this.f1656a, this.f1657b);
            this.f1656a = this.c;
            this.f1657b = this.f1658d;
            this.f1659e.d(motionEvent, matrix);
            return true;
        } else {
            f6 = this.c;
            i5 = this.f1658d;
        }
        matrix.postTranslate(f6, i5);
        this.f1659e.d(motionEvent, matrix);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getImportantForAccessibility() != 4) {
            return super.requestSendAccessibilityEvent(view, accessibilityEvent);
        }
        return false;
    }

    public void setLayoutParams(FrameLayout.LayoutParams layoutParams) {
        setLayoutParams((ViewGroup.LayoutParams) layoutParams);
        this.c = layoutParams.leftMargin;
        this.f1658d = layoutParams.topMargin;
    }

    public void setOnDescendantFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        i iVar;
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive() && (iVar = this.f1661g) != null) {
            this.f1661g = null;
            viewTreeObserver.removeOnGlobalFocusChangeListener(iVar);
        }
        ViewTreeObserver viewTreeObserver2 = getViewTreeObserver();
        if (viewTreeObserver2.isAlive() && this.f1661g == null) {
            i iVar2 = new i(this, onFocusChangeListener);
            this.f1661g = iVar2;
            viewTreeObserver2.addOnGlobalFocusChangeListener(iVar2);
        }
    }

    public void setTouchProcessor(a3.b bVar) {
        this.f1659e = bVar;
    }
}
