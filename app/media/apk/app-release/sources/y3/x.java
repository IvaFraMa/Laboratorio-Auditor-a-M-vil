package y3;

import java.io.IOException;
import m2.d0;
/* loaded from: classes.dex */
public final class x {

    /* renamed from: b  reason: collision with root package name */
    public final int f4378b;
    public int c;

    /* renamed from: d  reason: collision with root package name */
    public int f4379d;

    /* renamed from: e  reason: collision with root package name */
    public final w f4380e;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ z f4382g;

    /* renamed from: a  reason: collision with root package name */
    public final e5.e f4377a = new Object();

    /* renamed from: f  reason: collision with root package name */
    public boolean f4381f = false;

    /* JADX WARN: Type inference failed for: r1v1, types: [e5.e, java.lang.Object] */
    public x(z zVar, int i5, int i6, k kVar) {
        this.f4382g = zVar;
        this.f4378b = i5;
        this.c = i6;
        this.f4380e = kVar;
    }

    public final int a(int i5) {
        if (i5 <= 0 || Integer.MAX_VALUE - i5 >= this.c) {
            int i6 = this.c + i5;
            this.c = i6;
            return i6;
        }
        throw new IllegalArgumentException("Window size overflow for stream: " + this.f4378b);
    }

    public final void b(int i5, e5.e eVar, boolean z5) {
        boolean z6;
        boolean z7;
        boolean z8;
        do {
            int min = Math.min(i5, this.f4382g.f4384b.z());
            int i6 = -min;
            this.f4382g.f4385d.a(i6);
            a(i6);
            try {
                boolean z9 = false;
                if (eVar.f1197d == min && z5) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                this.f4382g.f4384b.I(z6, this.f4378b, eVar, min);
                x3.f fVar = (x3.f) this.f4380e;
                synchronized (fVar.f3698b) {
                    d0.n("onStreamAllocated was not called, but it seems the stream is active", fVar.f3701f);
                    int i7 = fVar.f3700e;
                    if (i7 < 32768) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    int i8 = i7 - min;
                    fVar.f3700e = i8;
                    if (i8 < 32768) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (!z7 && z8) {
                        z9 = true;
                    }
                }
                if (z9) {
                    fVar.f();
                }
                i5 -= min;
            } catch (IOException e6) {
                throw new RuntimeException(e6);
            }
        } while (i5 > 0);
    }

    public final void c(int i5, com.google.protobuf.j jVar) {
        int i6 = this.c;
        z zVar = this.f4382g;
        int min = Math.min(i5, Math.min(i6, zVar.f4385d.c));
        int i7 = 0;
        while (true) {
            e5.e eVar = this.f4377a;
            long j5 = eVar.f1197d;
            if (j5 > 0 && min > 0) {
                if (min >= j5) {
                    int i8 = (int) j5;
                    i7 += i8;
                    b(i8, eVar, this.f4381f);
                } else {
                    i7 += min;
                    b(min, eVar, false);
                }
                jVar.f686a++;
                min = Math.min(i5 - i7, Math.min(this.c, zVar.f4385d.c));
            } else {
                return;
            }
        }
    }
}
