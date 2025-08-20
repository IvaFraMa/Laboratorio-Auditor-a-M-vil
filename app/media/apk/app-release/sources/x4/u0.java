package x4;
/* loaded from: classes.dex */
public final class u0 extends t0 {

    /* renamed from: g  reason: collision with root package name */
    public final x0 f4217g;

    /* renamed from: h  reason: collision with root package name */
    public final v0 f4218h;

    /* renamed from: i  reason: collision with root package name */
    public final j f4219i;

    /* renamed from: j  reason: collision with root package name */
    public final Object f4220j;

    public u0(x0 x0Var, v0 v0Var, j jVar, Object obj) {
        this.f4217g = x0Var;
        this.f4218h = v0Var;
        this.f4219i = jVar;
        this.f4220j = obj;
    }

    @Override // p4.l
    public final /* bridge */ /* synthetic */ Object h(Object obj) {
        o((Throwable) obj);
        return g4.i.f1357a;
    }

    @Override // x4.t0
    public final void o(Throwable th) {
        x0 x0Var = this.f4217g;
        x0Var.getClass();
        j H = x0.H(this.f4219i);
        v0 v0Var = this.f4218h;
        Object obj = this.f4220j;
        if (H != null) {
            while (z3.d.H(H.f4194g, false, new u0(x0Var, v0Var, H, obj), 1) == b1.c) {
                H = x0.H(H);
                if (H == null) {
                    x0Var.m(x0Var.w(v0Var, obj));
                }
            }
            return;
        }
        x0Var.m(x0Var.w(v0Var, obj));
    }
}
