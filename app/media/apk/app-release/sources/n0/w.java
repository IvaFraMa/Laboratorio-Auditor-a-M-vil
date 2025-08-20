package n0;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
/* loaded from: classes.dex */
public final class w implements f1.d {

    /* renamed from: a  reason: collision with root package name */
    public final e f2103a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2104b;
    public final a c;

    /* renamed from: d  reason: collision with root package name */
    public final long f2105d;

    /* renamed from: e  reason: collision with root package name */
    public final long f2106e;

    public w(e eVar, int i5, a aVar, long j5, long j6) {
        this.f2103a = eVar;
        this.f2104b = i5;
        this.c = aVar;
        this.f2105d = j5;
        this.f2106e = j6;
    }

    @Override // f1.d
    public final void c(f1.h hVar) {
        boolean z5;
        int i5;
        int i6;
        int i7;
        long j5;
        long j6;
        int i8;
        e eVar = this.f2103a;
        if (!eVar.a()) {
            return;
        }
        o0.j.b().getClass();
        q qVar = (q) eVar.f2062j.get(this.c);
        if (qVar != null) {
            com.google.android.gms.common.internal.a aVar = qVar.f2083b;
            if (aVar instanceof com.google.android.gms.common.internal.a) {
                long j7 = this.f2105d;
                if (j7 > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                int i9 = aVar.p;
                if (hVar.m()) {
                    i5 = 0;
                    i7 = 0;
                } else {
                    if (hVar.k()) {
                        i5 = 100;
                    } else {
                        Exception i10 = hVar.i();
                        if (i10 instanceof m0.c) {
                            Status status = ((m0.c) i10).c;
                            int i11 = status.c;
                            l0.a aVar2 = status.f585f;
                            if (aVar2 == null) {
                                i6 = -1;
                            } else {
                                i6 = aVar2.f1884d;
                            }
                            i7 = i6;
                            i5 = i11;
                        } else {
                            i5 = 101;
                        }
                    }
                    i7 = -1;
                }
                if (z5) {
                    j5 = j7;
                    j6 = System.currentTimeMillis();
                    i8 = (int) (SystemClock.elapsedRealtime() - this.f2106e);
                } else {
                    j5 = 0;
                    j6 = 0;
                    i8 = -1;
                }
                w0.e eVar2 = eVar.f2065m;
                eVar2.sendMessage(eVar2.obtainMessage(18, new x(new o0.i(this.f2104b, i5, i7, j5, j6, null, null, i9, i8), 0, 5000, 100)));
            }
        }
    }
}
