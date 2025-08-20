package f3;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
/* loaded from: classes.dex */
public final class b extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public FlutterMutatorsStack f1262a;

    /* renamed from: b  reason: collision with root package name */
    public final float f1263b;
    public int c;

    /* renamed from: d  reason: collision with root package name */
    public int f1264d;

    /* renamed from: e  reason: collision with root package name */
    public int f1265e;

    /* renamed from: f  reason: collision with root package name */
    public int f1266f;

    /* renamed from: g  reason: collision with root package name */
    public final a3.b f1267g;

    /* renamed from: h  reason: collision with root package name */
    public a f1268h;

    public b(Context context, float f6, a3.b bVar) {
        super(context, null);
        this.f1263b = f6;
        this.f1267g = bVar;
    }

    private Matrix getPlatformViewMatrix() {
        Matrix matrix = new Matrix(this.f1262a.getFinalMatrix());
        float f6 = this.f1263b;
        matrix.preScale(1.0f / f6, 1.0f / f6);
        matrix.postTranslate(-this.c, -this.f1264d);
        return matrix;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.concat(getPlatformViewMatrix());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.save();
        for (Path path : this.f1262a.getFinalClippingPaths()) {
            Path path2 = new Path(path);
            path2.offset(-this.c, -this.f1264d);
            canvas.clipPath(path2);
        }
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i5;
        float f6;
        a3.b bVar = this.f1267g;
        if (bVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        Matrix matrix = new Matrix();
        int action = motionEvent.getAction();
        if (action == 0) {
            int i6 = this.c;
            this.f1265e = i6;
            i5 = this.f1264d;
            this.f1266f = i5;
            f6 = i6;
        } else if (action == 2) {
            matrix.postTranslate(this.f1265e, this.f1266f);
            this.f1265e = this.c;
            this.f1266f = this.f1264d;
            bVar.d(motionEvent, matrix);
            return true;
        } else {
            f6 = this.c;
            i5 = this.f1264d;
        }
        matrix.postTranslate(f6, i5);
        bVar.d(motionEvent, matrix);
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

    public void setOnDescendantFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        a aVar;
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive() && (aVar = this.f1268h) != null) {
            this.f1268h = null;
            viewTreeObserver.removeOnGlobalFocusChangeListener(aVar);
        }
        ViewTreeObserver viewTreeObserver2 = getViewTreeObserver();
        if (viewTreeObserver2.isAlive() && this.f1268h == null) {
            a aVar2 = new a(onFocusChangeListener, this);
            this.f1268h = aVar2;
            viewTreeObserver2.addOnGlobalFocusChangeListener(aVar2);
        }
    }
}
