package w2;

import android.graphics.Canvas;
import android.widget.TextView;
/* loaded from: classes.dex */
public final class c extends TextView {

    /* renamed from: a  reason: collision with root package name */
    public int f3375a;

    /* renamed from: b  reason: collision with root package name */
    public int f3376b;

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.translate(this.f3376b / 2, this.f3375a / 2);
        super.draw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i5, int i6) {
        super.onMeasure(i5, i6);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int max = Math.max(measuredWidth, measuredHeight);
        if (measuredWidth > measuredHeight) {
            this.f3375a = measuredWidth - measuredHeight;
            this.f3376b = 0;
        } else {
            this.f3375a = 0;
            this.f3376b = measuredHeight - measuredWidth;
        }
        setMeasuredDimension(max, max);
    }
}
