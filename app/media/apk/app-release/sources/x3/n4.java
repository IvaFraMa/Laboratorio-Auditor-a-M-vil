package x3;
/* loaded from: classes.dex */
public final class n4 extends v3.u0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3921a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Object f3922b;

    public n4(v3.s0 s0Var) {
        m2.d0.j(s0Var, "result");
        this.f3922b = s0Var;
    }

    @Override // v3.u0
    public final v3.s0 a(q4 q4Var) {
        int i5 = this.f3921a;
        Object obj = this.f3922b;
        switch (i5) {
            case 0:
                return (v3.s0) obj;
            default:
                return v3.s0.a((v3.y1) obj);
        }
    }

    public final String toString() {
        switch (this.f3921a) {
            case 0:
                g1.f fVar = new g1.f(n4.class.getSimpleName());
                fVar.b((v3.s0) this.f3922b, "result");
                return fVar.toString();
            default:
                return super.toString();
        }
    }

    public n4(v3.y1 y1Var) {
        this.f3922b = y1Var;
    }
}
