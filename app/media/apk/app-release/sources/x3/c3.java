package x3;
/* loaded from: classes.dex */
public final class c3 implements v3 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n3 f3641a;

    public c3(n3 n3Var) {
        this.f3641a = n3Var;
    }

    @Override // x3.v3
    public final void a() {
        n3 n3Var = this.f3641a;
        m2.d0.n("Channel must have been shut down", n3Var.G.get());
        n3Var.I = true;
        n3Var.H(false);
        n3.A(n3Var);
        n3.B(n3Var);
    }

    @Override // x3.v3
    public final void b(v3.y1 y1Var) {
        m2.d0.n("Channel must have been shut down", this.f3641a.G.get());
    }

    @Override // x3.v3
    public final void c() {
    }

    @Override // x3.v3
    public final v3.c d(v3.c cVar) {
        return cVar;
    }

    @Override // x3.v3
    public final void e(boolean z5) {
        n3 n3Var = this.f3641a;
        n3Var.Z.i(n3Var.E, z5);
    }
}
