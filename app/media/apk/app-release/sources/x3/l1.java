package x3;
/* loaded from: classes.dex */
public final class l1 implements l0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3833a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final Object f3834b;
    public final Object c;

    public l1(v3.j jVar, w3 w3Var) {
        this.f3834b = jVar;
        this.c = w3Var;
    }

    @Override // v3.m0
    public final v3.n0 b() {
        switch (this.f3833a) {
            case 0:
                throw new UnsupportedOperationException("Not a real transport");
            default:
                return ((l0) this.c).b();
        }
    }

    @Override // x3.l0
    public final i0 g(v3.n1 n1Var, v3.j1 j1Var, v3.e eVar, v3.l[] lVarArr) {
        int i5 = this.f3833a;
        Object obj = this.c;
        Object obj2 = this.f3834b;
        switch (i5) {
            case 0:
                return new k1((v3.y1) obj2, (j0) obj, lVarArr);
            default:
                v3.e eVar2 = v3.e.f3176k;
                m2.d0.j(eVar, "callOptions cannot be null");
                boolean z5 = false;
                v3.l a6 = ((v3.j) obj2).a(new v3.k(eVar, 0, false), j1Var);
                if (lVarArr[lVarArr.length - 1] == t1.f4040o) {
                    z5 = true;
                }
                m2.d0.n("lb tracer already assigned", z5);
                lVarArr[lVarArr.length - 1] = a6;
                return ((l0) obj).g(n1Var, j1Var, eVar, lVarArr);
        }
    }

    public l1(v3.y1 y1Var, j0 j0Var) {
        m2.d0.d("error must not be OK", !y1Var.e());
        this.f3834b = y1Var;
        this.c = j0Var;
    }
}
