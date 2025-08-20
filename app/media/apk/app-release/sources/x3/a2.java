package x3;
/* loaded from: classes.dex */
public final class a2 extends q.e {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f3580b;
    public final /* synthetic */ v3.m0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a2(v3.m0 m0Var, int i5) {
        super(2);
        this.f3580b = i5;
        this.c = m0Var;
    }

    @Override // q.e
    public final void f() {
        int i5 = this.f3580b;
        v3.m0 m0Var = this.c;
        switch (i5) {
            case 0:
                l2 l2Var = (l2) m0Var;
                ((m3) l2Var.f3838e.f4111b).f3878m.Z.i(l2Var, true);
                return;
            case 1:
                ((n3) m0Var).D();
                return;
            default:
                ((y3.o) m0Var).f4341h.e(true);
                return;
        }
    }

    @Override // q.e
    public final void g() {
        int i5 = this.f3580b;
        v3.m0 m0Var = this.c;
        switch (i5) {
            case 0:
                l2 l2Var = (l2) m0Var;
                ((m3) l2Var.f3838e.f4111b).f3878m.Z.i(l2Var, false);
                return;
            case 1:
                n3 n3Var = (n3) m0Var;
                if (!n3Var.G.get()) {
                    n3Var.F();
                    return;
                }
                return;
            default:
                ((y3.o) m0Var).f4341h.e(false);
                return;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a2(n3 n3Var) {
        this(n3Var, 1);
        this.f3580b = 1;
    }
}
