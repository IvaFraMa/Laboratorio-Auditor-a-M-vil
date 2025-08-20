package x3;
/* loaded from: classes.dex */
public abstract class o1 extends v3.f {

    /* renamed from: d  reason: collision with root package name */
    public final v3.f f3936d;

    public o1(v3.f fVar) {
        this.f3936d = fVar;
    }

    @Override // v3.f
    public String g() {
        return this.f3936d.g();
    }

    @Override // v3.f
    public final void n() {
        this.f3936d.n();
    }

    @Override // v3.f
    public void p() {
        this.f3936d.p();
    }

    @Override // v3.f
    public void q(v3.g0 g0Var) {
        this.f3936d.q(g0Var);
    }

    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.b(this.f3936d, "delegate");
        return C.toString();
    }
}
