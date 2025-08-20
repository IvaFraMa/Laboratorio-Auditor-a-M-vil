package x3;

import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public abstract class c extends n implements i0, c4 {

    /* renamed from: i  reason: collision with root package name */
    public static final Logger f3630i = Logger.getLogger(c.class.getName());
    public final l6 c;

    /* renamed from: d  reason: collision with root package name */
    public final p1 f3631d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f3632e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f3633f;

    /* renamed from: g  reason: collision with root package name */
    public v3.j1 f3634g;

    /* renamed from: h  reason: collision with root package name */
    public volatile boolean f3635h;

    public c(l1.b bVar, f6 f6Var, l6 l6Var, v3.j1 j1Var, v3.e eVar, boolean z5) {
        m2.d0.j(j1Var, "headers");
        m2.d0.j(l6Var, "transportTracer");
        this.c = l6Var;
        this.f3632e = !Boolean.TRUE.equals(eVar.a(t1.f4039n));
        this.f3633f = z5;
        if (!z5) {
            this.f3631d = new d4(this, bVar, f6Var);
            this.f3634g = j1Var;
            return;
        }
        this.f3631d = new z1.v(this, j1Var, f6Var);
    }

    @Override // x3.i0
    public final void b(int i5) {
        this.f3631d.b(i5);
    }

    @Override // x3.i0
    public final void d(int i5) {
        ((y3.l) this).f4329n.f3697a.d(i5);
    }

    @Override // x3.n, x3.g6
    public final boolean e() {
        return super.e() && !this.f3635h;
    }

    @Override // x3.i0
    public final void f(v3.y1 y1Var) {
        m2.d0.d("Should not cancel with OK status", !y1Var.e());
        this.f3635h = true;
        o.a0 a0Var = ((y3.l) this).f4330o;
        a0Var.getClass();
        f4.b.d();
        try {
            synchronized (((y3.l) a0Var.f2161b).f4329n.f4321x) {
                ((y3.l) a0Var.f2161b).f4329n.o(null, y1Var, true);
            }
            f4.b.f1274a.getClass();
        } catch (Throwable th) {
            try {
                f4.b.f1274a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // x3.i0
    public final void i(v3.a0 a0Var) {
        boolean z5;
        y3.k kVar = ((y3.l) this).f4329n;
        if (kVar.f3612j == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        m2.d0.n("Already called start", z5);
        m2.d0.j(a0Var, "decompressorRegistry");
        kVar.f3614l = a0Var;
    }

    @Override // x3.i0
    public final void j(v3.y yVar) {
        v3.j1 j1Var = this.f3634g;
        v3.e1 e1Var = t1.c;
        j1Var.a(e1Var);
        this.f3634g.f(e1Var, Long.valueOf(Math.max(0L, yVar.c(TimeUnit.NANOSECONDS))));
    }

    @Override // x3.i0
    public final void k(k0 k0Var) {
        boolean z5;
        y3.l lVar = (y3.l) this;
        y3.k kVar = lVar.f4329n;
        if (kVar.f3612j == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        m2.d0.n("Already called setListener", z5);
        kVar.f3612j = k0Var;
        if (!this.f3633f) {
            lVar.f4330o.v(this.f3634g, null);
            this.f3634g = null;
        }
    }

    @Override // x3.i0
    public final void m() {
        y3.l lVar = (y3.l) this;
        if (!lVar.f4329n.f3617o) {
            lVar.f4329n.f3617o = true;
            this.f3631d.close();
        }
    }

    @Override // x3.i0
    public final void n(w wVar) {
        wVar.c(((y3.l) this).p.f3156a.get(v3.f.f3189a), "remote_addr");
    }

    @Override // x3.i0
    public final void o(boolean z5) {
        ((y3.l) this).f4329n.f3613k = z5;
    }

    @Override // x3.n
    public final p1 q() {
        return this.f3631d;
    }

    public final void y(y3.v vVar, boolean z5, boolean z6, int i5) {
        boolean z7;
        e5.e eVar;
        if (vVar == null && !z5) {
            z7 = false;
        } else {
            z7 = true;
        }
        m2.d0.d("null frame before EOS", z7);
        o.a0 a0Var = ((y3.l) this).f4330o;
        a0Var.getClass();
        f4.b.d();
        try {
            if (vVar == null) {
                eVar = y3.l.f4324r;
            } else {
                eVar = vVar.f4375a;
                int i6 = (int) eVar.f1197d;
                if (i6 > 0) {
                    y3.l.z((y3.l) a0Var.f2161b, i6);
                }
            }
            synchronized (((y3.l) a0Var.f2161b).f4329n.f4321x) {
                y3.k.n(((y3.l) a0Var.f2161b).f4329n, eVar, z5, z6);
                l6 l6Var = ((y3.l) a0Var.f2161b).c;
                if (i5 == 0) {
                    l6Var.getClass();
                } else {
                    l6Var.getClass();
                    ((r4) l6Var.f3862a).a();
                }
            }
            f4.b.f1274a.getClass();
        } catch (Throwable th) {
            try {
                f4.b.f1274a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
