package x3;
/* loaded from: classes.dex */
public final class e4 extends v3.g0 {

    /* renamed from: a  reason: collision with root package name */
    public final l0 f3685a;

    /* renamed from: b  reason: collision with root package name */
    public final v3.n1 f3686b;
    public final v3.j1 c;

    /* renamed from: d  reason: collision with root package name */
    public final v3.e f3687d;

    /* renamed from: f  reason: collision with root package name */
    public final w f3689f;

    /* renamed from: g  reason: collision with root package name */
    public final v3.l[] f3690g;

    /* renamed from: i  reason: collision with root package name */
    public i0 f3692i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f3693j;

    /* renamed from: k  reason: collision with root package name */
    public e1 f3694k;

    /* renamed from: h  reason: collision with root package name */
    public final Object f3691h = new Object();

    /* renamed from: e  reason: collision with root package name */
    public final v3.x f3688e = v3.x.b();

    public e4(p0 p0Var, v3.n1 n1Var, v3.j1 j1Var, v3.e eVar, w wVar, v3.l[] lVarArr) {
        this.f3685a = p0Var;
        this.f3686b = n1Var;
        this.c = j1Var;
        this.f3687d = eVar;
        this.f3689f = wVar;
        this.f3690g = lVarArr;
    }

    @Override // v3.g0
    public final void h(v3.j1 j1Var) {
        m2.d0.n("apply() or fail() already called", !this.f3693j);
        v3.j1 j1Var2 = this.c;
        j1Var2.d(j1Var);
        v3.x xVar = this.f3688e;
        v3.x a6 = xVar.a();
        try {
            i0 g5 = this.f3685a.g(this.f3686b, j1Var2, this.f3687d, this.f3690g);
            xVar.c(a6);
            t(g5);
        } catch (Throwable th) {
            xVar.c(a6);
            throw th;
        }
    }

    @Override // v3.g0
    public final void k(v3.y1 y1Var) {
        m2.d0.d("Cannot fail with OK status", !y1Var.e());
        m2.d0.n("apply() or fail() already called", !this.f3693j);
        t(new k1(t1.h(y1Var), j0.c, this.f3690g));
    }

    public final void t(i0 i0Var) {
        boolean z5;
        m2.d0.n("already finalized", !this.f3693j);
        this.f3693j = true;
        synchronized (this.f3691h) {
            try {
                if (this.f3692i == null) {
                    this.f3692i = i0Var;
                    z5 = true;
                } else {
                    z5 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z5) {
            m2.d0.n("delayedStream is null", this.f3694k != null);
            c1 t5 = this.f3694k.t(i0Var);
            if (t5 != null) {
                t5.run();
            }
        }
        this.f3689f.d();
    }
}
