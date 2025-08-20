package a3;

import android.content.Context;
import android.graphics.Matrix;
import android.os.Build;
import android.util.LongSparseArray;
import android.util.TypedValue;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.PriorityQueue;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: f  reason: collision with root package name */
    public static final Matrix f73f = new Matrix();

    /* renamed from: a  reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.l f74a;

    /* renamed from: b  reason: collision with root package name */
    public final z f75b;
    public final boolean c;

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f76d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    public int f77e;

    public b(io.flutter.embedding.engine.renderer.l lVar, boolean z5) {
        this.f74a = lVar;
        if (z.c == null) {
            z.c = new z();
        }
        this.f75b = z.c;
        this.c = z5;
    }

    public static int b(int i5) {
        if (i5 == 0) {
            return 4;
        }
        if (i5 == 1) {
            return 6;
        }
        if (i5 == 5) {
            return 4;
        }
        if (i5 == 6) {
            return 6;
        }
        if (i5 == 2) {
            return 5;
        }
        if (i5 == 7) {
            return 3;
        }
        if (i5 == 3) {
            return 0;
        }
        return i5 == 8 ? 3 : -1;
    }

    public final void a(MotionEvent motionEvent, int i5, int i6, int i7, Matrix matrix, ByteBuffer byteBuffer, Context context) {
        int i8;
        long j5;
        long j6;
        long j7;
        double d6;
        double d7;
        MotionEvent motionEvent2;
        int i9;
        double d8;
        double d9;
        double d10;
        b bVar;
        float c;
        float c6;
        float scaledHorizontalScrollFactor;
        InputDevice.MotionRange motionRange;
        int i10 = -1;
        if (i6 == -1) {
            return;
        }
        int pointerId = motionEvent.getPointerId(i5);
        int toolType = motionEvent.getToolType(i5);
        if (toolType == 1) {
            i8 = 0;
        } else if (toolType != 2) {
            i8 = 3;
            if (toolType == 3) {
                i8 = 1;
            } else if (toolType != 4) {
                i8 = 5;
            }
        } else {
            i8 = 2;
        }
        float[] fArr = {motionEvent.getX(i5), motionEvent.getY(i5)};
        matrix.mapPoints(fArr);
        HashMap hashMap = this.f76d;
        if (i8 == 1) {
            j5 = motionEvent.getButtonState() & 31;
            if (j5 == 0 && motionEvent.getSource() == 8194 && i6 == 4) {
                hashMap.put(Integer.valueOf(pointerId), fArr);
            }
        } else {
            j5 = i8 == 2 ? (motionEvent.getButtonState() >> 4) & 15 : 0L;
        }
        boolean containsKey = hashMap.containsKey(Integer.valueOf(pointerId));
        if (containsKey) {
            int i11 = i6 == 4 ? 7 : i6 == 5 ? 8 : (i6 == 6 || i6 == 0) ? 9 : -1;
            if (i11 == -1) {
                return;
            }
            i10 = i11;
        }
        if (this.c) {
            z zVar = this.f75b;
            zVar.getClass();
            j6 = l0.f116b.incrementAndGet();
            ((LongSparseArray) zVar.f153a).put(j6, MotionEvent.obtain(motionEvent));
            ((PriorityQueue) zVar.f154b).add(Long.valueOf(j6));
        } else {
            j6 = 0;
        }
        int i12 = motionEvent.getActionMasked() == 8 ? 1 : 0;
        byteBuffer.putLong(j6);
        byteBuffer.putLong(motionEvent.getEventTime() * 1000);
        if (containsKey) {
            byteBuffer.putLong(i10);
            j7 = 4;
        } else {
            byteBuffer.putLong(i6);
            j7 = i8;
        }
        byteBuffer.putLong(j7);
        byteBuffer.putLong(i12);
        byteBuffer.putLong(pointerId);
        byteBuffer.putLong(0L);
        if (containsKey) {
            float[] fArr2 = (float[]) hashMap.get(Integer.valueOf(pointerId));
            byteBuffer.putDouble(fArr2[0]);
            byteBuffer.putDouble(fArr2[1]);
        } else {
            byteBuffer.putDouble(fArr[0]);
            byteBuffer.putDouble(fArr[1]);
        }
        byteBuffer.putDouble(0.0d);
        byteBuffer.putDouble(0.0d);
        byteBuffer.putLong(j5);
        byteBuffer.putLong(0L);
        byteBuffer.putLong(0L);
        byteBuffer.putDouble(motionEvent.getPressure(i5));
        if (motionEvent.getDevice() == null || (motionRange = motionEvent.getDevice().getMotionRange(2)) == null) {
            d6 = 0.0d;
            d7 = 1.0d;
        } else {
            d6 = motionRange.getMin();
            d7 = motionRange.getMax();
        }
        byteBuffer.putDouble(d6);
        byteBuffer.putDouble(d7);
        if (i8 == 2) {
            motionEvent2 = motionEvent;
            i9 = i5;
            byteBuffer.putDouble(motionEvent2.getAxisValue(24, i9));
        } else {
            motionEvent2 = motionEvent;
            i9 = i5;
            byteBuffer.putDouble(0.0d);
        }
        byteBuffer.putDouble(0.0d);
        byteBuffer.putDouble(motionEvent.getSize(i5));
        byteBuffer.putDouble(motionEvent.getToolMajor(i5));
        byteBuffer.putDouble(motionEvent.getToolMinor(i5));
        byteBuffer.putDouble(0.0d);
        byteBuffer.putDouble(0.0d);
        byteBuffer.putDouble(motionEvent2.getAxisValue(8, i9));
        if (i8 == 2) {
            byteBuffer.putDouble(motionEvent2.getAxisValue(25, i9));
        } else {
            byteBuffer.putDouble(0.0d);
        }
        byteBuffer.putLong(i7);
        if (i12 == 1) {
            if (context != null) {
                int i13 = Build.VERSION.SDK_INT;
                if (i13 >= 26) {
                    scaledHorizontalScrollFactor = ViewConfiguration.get(context).getScaledHorizontalScrollFactor();
                    c = scaledHorizontalScrollFactor;
                    bVar = this;
                } else {
                    bVar = this;
                    c = bVar.c(context);
                }
                d9 = c;
                if (i13 >= 26) {
                    c6 = ViewConfiguration.get(context).getScaledVerticalScrollFactor();
                } else {
                    c6 = bVar.c(context);
                }
                d10 = c6;
            } else {
                d9 = 48.0d;
                d10 = 48.0d;
            }
            byteBuffer.putDouble(d9 * (-motionEvent2.getAxisValue(10, i9)));
            byteBuffer.putDouble(d10 * (-motionEvent2.getAxisValue(9, i9)));
        } else {
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
        }
        if (containsKey) {
            float[] fArr3 = (float[]) hashMap.get(Integer.valueOf(pointerId));
            byteBuffer.putDouble(fArr[0] - fArr3[0]);
            byteBuffer.putDouble(fArr[1] - fArr3[1]);
            d8 = 0.0d;
        } else {
            d8 = 0.0d;
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
        }
        byteBuffer.putDouble(d8);
        byteBuffer.putDouble(d8);
        byteBuffer.putDouble(1.0d);
        byteBuffer.putDouble(d8);
        byteBuffer.putLong(0L);
        if (containsKey && i10 == 9) {
            hashMap.remove(Integer.valueOf(pointerId));
        }
    }

    public final int c(Context context) {
        if (this.f77e == 0) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(16842829, typedValue, true)) {
                return 48;
            }
            this.f77e = (int) typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f77e;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(android.view.MotionEvent r16, android.graphics.Matrix r17) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a3.b.d(android.view.MotionEvent, android.graphics.Matrix):void");
    }
}
