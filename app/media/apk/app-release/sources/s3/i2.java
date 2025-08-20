package s3;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
/* loaded from: classes.dex */
public final class i2 implements b1.a0 {

    /* renamed from: b  reason: collision with root package name */
    public final String f2758b;
    public final f.e c;

    /* renamed from: d  reason: collision with root package name */
    public final Handler f2759d = new Handler(Looper.getMainLooper());

    public i2(f.e eVar, String str) {
        this.f2758b = str;
        this.c = eVar;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [s3.q1, java.lang.Object] */
    @Override // b1.a0
    public final b1.x a(int i5, int i6, int i7) {
        h2 h2Var = new h2(this, i5, i6, i7);
        int i8 = h2Var.f2725d;
        b1.x xVar = b1.a0.f310a;
        int i9 = h2Var.f2724b;
        Long valueOf = Long.valueOf(i9);
        int i10 = h2Var.c;
        Long valueOf2 = Long.valueOf(i10);
        ?? obj = new Object();
        if (valueOf != null) {
            obj.f2830a = valueOf;
            if (valueOf2 != null) {
                obj.f2831b = valueOf2;
                this.f2759d.post(new n3.e(h2Var, 5, obj));
                try {
                    h2Var.f2723a.await();
                    try {
                        u1 u1Var = h2Var.f2726e;
                        if (u1Var == null) {
                            Log.e("TileProviderController", String.format("Did not receive tile data for tile: x = %d, y= %d, zoom = %d", Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i8)));
                        } else {
                            xVar = new b1.x(u1Var.c, u1Var.f2866a.intValue(), u1Var.f2867b.intValue());
                        }
                    } catch (Exception e6) {
                        Log.e("TileProviderController", "Can't parse tile data", e6);
                    }
                } catch (InterruptedException e7) {
                    Log.e("TileProviderController", String.format("countDownLatch: can't get tile: x = %d, y= %d, zoom = %d", Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i8)), e7);
                }
                return xVar;
            }
            throw new IllegalStateException("Nonnull field \"y\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"x\" is null.");
    }
}
