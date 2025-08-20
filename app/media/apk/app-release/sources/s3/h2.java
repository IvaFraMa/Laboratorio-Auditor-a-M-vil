package s3;

import android.util.Log;
import java.util.concurrent.CountDownLatch;
/* loaded from: classes.dex */
public final class h2 implements y1 {

    /* renamed from: a  reason: collision with root package name */
    public final CountDownLatch f2723a = new CountDownLatch(1);

    /* renamed from: b  reason: collision with root package name */
    public final int f2724b;
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2725d;

    /* renamed from: e  reason: collision with root package name */
    public u1 f2726e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ i2 f2727f;

    public h2(i2 i2Var, int i5, int i6, int i7) {
        this.f2727f = i2Var;
        this.f2724b = i5;
        this.c = i6;
        this.f2725d = i7;
    }

    @Override // s3.y1
    public final void a(w wVar) {
        Log.e("TileProviderController", "Can't get tile: errorCode = " + wVar.c + ", errorMessage = " + wVar.getMessage() + ", date = " + wVar.f2881d);
        this.f2726e = null;
        this.f2723a.countDown();
    }

    @Override // s3.y1
    public final void b(Object obj) {
        this.f2726e = (u1) obj;
        this.f2723a.countDown();
    }
}
