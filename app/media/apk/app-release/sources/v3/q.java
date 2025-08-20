package v3;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class q extends g0 {

    /* renamed from: a  reason: collision with root package name */
    public final x3.k f3251a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f3252b;
    public final g0 c;

    /* renamed from: d  reason: collision with root package name */
    public final x f3253d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ r f3254e;

    public q(r rVar, x3.k kVar, Executor executor, g0 g0Var, x xVar) {
        this.f3254e = rVar;
        this.f3251a = kVar;
        this.f3252b = executor;
        this.c = g0Var;
        m2.d0.j(xVar, "context");
        this.f3253d = xVar;
    }

    @Override // v3.g0
    public final void h(j1 j1Var) {
        x xVar = this.f3253d;
        x a6 = xVar.a();
        try {
            this.f3254e.f3256e.a(this.f3251a, this.f3252b, new p(this.c, j1Var));
        } finally {
            xVar.c(a6);
        }
    }

    @Override // v3.g0
    public final void k(y1 y1Var) {
        this.c.k(y1Var);
    }
}
