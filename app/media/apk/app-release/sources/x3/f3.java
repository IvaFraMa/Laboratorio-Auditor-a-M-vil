package x3;
/* loaded from: classes.dex */
public final class f3 extends v3.g0 {

    /* renamed from: a  reason: collision with root package name */
    public final e3 f3709a;

    /* renamed from: b  reason: collision with root package name */
    public final v3.f f3710b;
    public final /* synthetic */ n3 c;

    public f3(n3 n3Var, e3 e3Var, v3.f fVar) {
        this.c = n3Var;
        this.f3709a = e3Var;
        m2.d0.j(fVar, "resolver");
        this.f3710b = fVar;
    }

    @Override // v3.g0
    public final void p(v3.y1 y1Var) {
        m2.d0.d("the error status must not be OK", !y1Var.e());
        this.c.f3908m.execute(new y1(this, 20, y1Var));
    }

    @Override // v3.g0
    public final void q(v3.p1 p1Var) {
        this.c.f3908m.execute(new y1(this, 21, p1Var));
    }
}
