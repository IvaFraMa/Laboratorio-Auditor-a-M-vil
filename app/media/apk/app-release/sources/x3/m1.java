package x3;
/* loaded from: classes.dex */
public abstract class m1 implements p0 {
    @Override // x3.w3
    public void a(v3.y1 y1Var) {
        h().a(y1Var);
    }

    @Override // v3.m0
    public final v3.n0 b() {
        return h().b();
    }

    @Override // x3.w3
    public void c(v3.y1 y1Var) {
        h().c(y1Var);
    }

    @Override // x3.w3
    public final Runnable d(v3 v3Var) {
        return h().d(v3Var);
    }

    @Override // x3.l0
    public final void e(q2 q2Var) {
        h().e(q2Var);
    }

    @Override // x3.p0
    public final v3.c f() {
        return h().f();
    }

    public abstract p0 h();

    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.b(h(), "delegate");
        return C.toString();
    }
}
