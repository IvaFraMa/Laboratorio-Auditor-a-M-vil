package x3;
/* loaded from: classes.dex */
public final class z0 extends e1 {

    /* renamed from: j  reason: collision with root package name */
    public final q4 f4139j;

    /* renamed from: k  reason: collision with root package name */
    public final v3.x f4140k = v3.x.b();

    /* renamed from: l  reason: collision with root package name */
    public final v3.l[] f4141l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ a1 f4142m;

    public z0(a1 a1Var, q4 q4Var, v3.l[] lVarArr) {
        this.f4142m = a1Var;
        this.f4139j = q4Var;
        this.f4141l = lVarArr;
    }

    @Override // x3.e1, x3.i0
    public final void f(v3.y1 y1Var) {
        super.f(y1Var);
        synchronized (this.f4142m.f3570b) {
            try {
                a1 a1Var = this.f4142m;
                if (a1Var.f3574g != null) {
                    boolean remove = a1Var.f3576i.remove(this);
                    if (!this.f4142m.i() && remove) {
                        a1 a1Var2 = this.f4142m;
                        a1Var2.f3571d.b(a1Var2.f3573f);
                        a1 a1Var3 = this.f4142m;
                        if (a1Var3.f3577j != null) {
                            a1Var3.f3571d.b(a1Var3.f3574g);
                            this.f4142m.f3574g = null;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f4142m.f3571d.a();
    }

    @Override // x3.e1, x3.i0
    public final void n(w wVar) {
        if (Boolean.TRUE.equals(this.f4139j.f3984a.f3183h)) {
            wVar.b("wait_for_ready");
        }
        super.n(wVar);
    }

    @Override // x3.e1
    public final void s(v3.y1 y1Var) {
        for (v3.l lVar : this.f4141l) {
            lVar.A(y1Var);
        }
    }
}
