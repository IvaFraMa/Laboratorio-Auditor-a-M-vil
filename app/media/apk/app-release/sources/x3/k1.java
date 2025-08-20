package x3;
/* loaded from: classes.dex */
public final class k1 extends f4 {

    /* renamed from: b  reason: collision with root package name */
    public boolean f3811b;
    public final v3.y1 c;

    /* renamed from: d  reason: collision with root package name */
    public final j0 f3812d;

    /* renamed from: e  reason: collision with root package name */
    public final v3.l[] f3813e;

    public k1(v3.y1 y1Var, j0 j0Var, v3.l[] lVarArr) {
        m2.d0.d("error must not be OK", !y1Var.e());
        this.c = y1Var;
        this.f3812d = j0Var;
        this.f3813e = lVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, v3.j1] */
    @Override // x3.f4, x3.i0
    public final void k(k0 k0Var) {
        m2.d0.n("already started", !this.f3811b);
        this.f3811b = true;
        v3.l[] lVarArr = this.f3813e;
        int length = lVarArr.length;
        int i5 = 0;
        while (true) {
            v3.y1 y1Var = this.c;
            if (i5 >= length) {
                k0Var.c(y1Var, this.f3812d, new Object());
                return;
            }
            lVarArr[i5].A(y1Var);
            i5++;
        }
    }

    @Override // x3.f4, x3.i0
    public final void n(w wVar) {
        wVar.c(this.c, "error");
        wVar.c(this.f3812d, "progress");
    }

    public k1(v3.y1 y1Var, v3.l[] lVarArr) {
        this(y1Var, j0.c, lVarArr);
    }
}
