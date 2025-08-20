package x3;

import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public final class x extends m1 {

    /* renamed from: a  reason: collision with root package name */
    public final p0 f4093a;
    public volatile v3.y1 c;

    /* renamed from: d  reason: collision with root package name */
    public v3.y1 f4095d;

    /* renamed from: e  reason: collision with root package name */
    public v3.y1 f4096e;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ y f4098g;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicInteger f4094b = new AtomicInteger(-2147483647);

    /* renamed from: f  reason: collision with root package name */
    public final w f4097f = new w(0, this);

    public x(y yVar, p0 p0Var, String str) {
        this.f4098g = yVar;
        m2.d0.j(p0Var, "delegate");
        this.f4093a = p0Var;
        m2.d0.j(str, "authority");
    }

    public static void i(x xVar) {
        synchronized (xVar) {
            try {
                if (xVar.f4094b.get() == 0) {
                    v3.y1 y1Var = xVar.f4095d;
                    v3.y1 y1Var2 = xVar.f4096e;
                    xVar.f4095d = null;
                    xVar.f4096e = null;
                    if (y1Var != null) {
                        super.a(y1Var);
                    }
                    if (y1Var2 != null) {
                        super.c(y1Var2);
                    }
                }
            } finally {
            }
        }
    }

    @Override // x3.m1, x3.w3
    public final void a(v3.y1 y1Var) {
        m2.d0.j(y1Var, "status");
        synchronized (this) {
            try {
                if (this.f4094b.get() < 0) {
                    this.c = y1Var;
                    this.f4094b.addAndGet(Integer.MAX_VALUE);
                    if (this.f4094b.get() != 0) {
                        this.f4095d = y1Var;
                    } else {
                        super.a(y1Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // x3.m1, x3.w3
    public final void c(v3.y1 y1Var) {
        m2.d0.j(y1Var, "status");
        synchronized (this) {
            try {
                if (this.f4094b.get() < 0) {
                    this.c = y1Var;
                    this.f4094b.addAndGet(Integer.MAX_VALUE);
                } else if (this.f4096e != null) {
                    return;
                }
                if (this.f4094b.get() != 0) {
                    this.f4096e = y1Var;
                } else {
                    super.c(y1Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // x3.l0
    public final i0 g(v3.n1 n1Var, v3.j1 j1Var, v3.e eVar, v3.l[] lVarArr) {
        e1 e1Var;
        v3.f fVar = eVar.f3179d;
        if (fVar == null) {
            fVar = this.f4098g.f4121d;
        } else {
            v3.f fVar2 = this.f4098g.f4121d;
            if (fVar2 != null) {
                fVar = new v3.r(fVar2, fVar);
            }
        }
        if (fVar != null) {
            e4 e4Var = new e4(this.f4093a, n1Var, j1Var, eVar, this.f4097f, lVarArr);
            if (this.f4094b.incrementAndGet() > 0) {
                this.f4097f.d();
                return new k1(this.c, lVarArr);
            }
            try {
                fVar.a(new k(this, n1Var, eVar), this.f4098g.f4122e, e4Var);
            } catch (Throwable th) {
                e4Var.k(v3.y1.f3320j.g("Credentials should use fail() instead of throwing exceptions").f(th));
            }
            synchronized (e4Var.f3691h) {
                try {
                    i0 i0Var = e4Var.f3692i;
                    e1Var = i0Var;
                    if (i0Var == null) {
                        e1 e1Var2 = new e1();
                        e4Var.f3694k = e1Var2;
                        e4Var.f3692i = e1Var2;
                        e1Var = e1Var2;
                    }
                } finally {
                }
            }
            return e1Var;
        } else if (this.f4094b.get() >= 0) {
            return new k1(this.c, lVarArr);
        } else {
            return this.f4093a.g(n1Var, j1Var, eVar, lVarArr);
        }
    }

    @Override // x3.m1
    public final p0 h() {
        return this.f4093a;
    }
}
