package x3;
/* loaded from: classes.dex */
public final class e2 implements k0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k0 f3681a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f2 f3682b;

    public e2(f2 f2Var, k0 k0Var) {
        this.f3682b = f2Var;
        this.f3681a = k0Var;
    }

    @Override // x3.i6
    public final void a(h6 h6Var) {
        this.f3681a.a(h6Var);
    }

    @Override // x3.i6
    public final void b() {
        this.f3681a.b();
    }

    @Override // x3.k0
    public final void c(v3.y1 y1Var, j0 j0Var, v3.j1 j1Var) {
        u2 u2Var;
        z zVar = this.f3682b.f3708b.f3720b;
        if (y1Var.e()) {
            u2Var = zVar.c;
        } else {
            u2Var = zVar.f4138d;
        }
        u2Var.a();
        this.f3681a.c(y1Var, j0Var, j1Var);
    }

    @Override // x3.k0
    public final void d(v3.j1 j1Var) {
        this.f3681a.d(j1Var);
    }

    /* renamed from: e */
    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.b(this.f3681a, "delegate");
        return C.toString();
    }
}
