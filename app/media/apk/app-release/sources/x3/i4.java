package x3;
/* loaded from: classes.dex */
public final class i4 extends v3.u0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3779a;

    /* renamed from: b  reason: collision with root package name */
    public final v3.s0 f3780b;

    public i4(v3.s0 s0Var, int i5) {
        this.f3779a = i5;
        if (i5 != 1) {
            m2.d0.j(s0Var, "result");
            this.f3780b = s0Var;
            return;
        }
        m2.d0.j(s0Var, "result");
        this.f3780b = s0Var;
    }

    @Override // v3.u0
    public final v3.s0 a(q4 q4Var) {
        return this.f3780b;
    }

    public final String toString() {
        int i5 = this.f3779a;
        v3.s0 s0Var = this.f3780b;
        switch (i5) {
            case 0:
                g1.f fVar = new g1.f(i4.class.getSimpleName());
                fVar.b(s0Var, "result");
                return fVar.toString();
            default:
                return "FixedResultPicker(" + s0Var + ")";
        }
    }
}
