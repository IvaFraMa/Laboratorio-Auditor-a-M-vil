package x3;

import java.util.concurrent.ScheduledExecutorService;
/* loaded from: classes.dex */
public final class e3 extends v3.g0 {

    /* renamed from: a  reason: collision with root package name */
    public q.w f3683a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n3 f3684b;

    public e3(n3 n3Var) {
        this.f3684b = n3Var;
    }

    @Override // v3.g0
    public final v3.f j(v3.r0 r0Var) {
        n3 n3Var = this.f3684b;
        n3Var.f3908m.d();
        m2.d0.n("Channel is being terminated", !n3Var.I);
        return new m3(n3Var, r0Var);
    }

    @Override // v3.g0
    public final v3.f l() {
        return this.f3684b.O;
    }

    @Override // v3.g0
    public final ScheduledExecutorService m() {
        return this.f3684b.f3902g;
    }

    @Override // v3.g0
    public final v3.d2 n() {
        return this.f3684b.f3908m;
    }

    @Override // v3.g0
    public final void r() {
        n3 n3Var = this.f3684b;
        n3Var.f3908m.d();
        n3Var.f3908m.execute(new v0(5, this));
    }

    @Override // v3.g0
    public final void s(v3.t tVar, v3.u0 u0Var) {
        n3 n3Var = this.f3684b;
        n3Var.f3908m.d();
        m2.d0.j(tVar, "newState");
        m2.d0.j(u0Var, "newPicker");
        n3Var.f3908m.execute(new n0.e0(this, u0Var, tVar, 6));
    }
}
