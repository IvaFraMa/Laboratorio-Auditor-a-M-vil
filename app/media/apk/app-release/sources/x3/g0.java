package x3;
/* loaded from: classes.dex */
public final class g0 implements k0 {

    /* renamed from: a  reason: collision with root package name */
    public final v3.f f3717a;

    /* renamed from: b  reason: collision with root package name */
    public v3.y1 f3718b;
    public final /* synthetic */ h0 c;

    public g0(h0 h0Var, v3.f fVar) {
        this.c = h0Var;
        m2.d0.j(fVar, "observer");
        this.f3717a = fVar;
    }

    @Override // x3.i6
    public final void a(h6 h6Var) {
        h0 h0Var = this.c;
        f4.b.d();
        try {
            f4.c cVar = h0Var.f3731b;
            f4.b.a();
            f4.b.c();
            h0Var.c.execute(new e0(this, h6Var));
            f4.b.f1274a.getClass();
        } catch (Throwable th) {
            try {
                f4.b.f1274a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // x3.i6
    public final void b() {
        h0 h0Var = this.c;
        v3.m1 m1Var = h0Var.f3730a.f3233a;
        m1Var.getClass();
        if (m1Var != v3.m1.c && m1Var != v3.m1.f3226d) {
            f4.b.d();
            try {
                f4.b.a();
                f4.b.c();
                h0Var.c.execute(new d0(this));
                f4.b.f1274a.getClass();
            } catch (Throwable th) {
                try {
                    f4.b.f1274a.getClass();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // x3.k0
    public final void c(v3.y1 y1Var, j0 j0Var, v3.j1 j1Var) {
        f4.b.d();
        try {
            f4.c cVar = this.c.f3731b;
            f4.b.a();
            e(y1Var, j1Var);
            f4.b.f1274a.getClass();
        } catch (Throwable th) {
            try {
                f4.b.f1274a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // x3.k0
    public final void d(v3.j1 j1Var) {
        h0 h0Var = this.c;
        f4.b.d();
        try {
            f4.c cVar = h0Var.f3731b;
            f4.b.a();
            f4.b.c();
            h0Var.c.execute(new e0(this, j1Var));
            f4.b.f1274a.getClass();
        } catch (Throwable th) {
            try {
                f4.b.f1274a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(v3.y1 y1Var, v3.j1 j1Var) {
        h0 h0Var = this.c;
        v3.y yVar = h0Var.f3737i.f3177a;
        h0Var.f3734f.getClass();
        if (yVar == null) {
            yVar = null;
        }
        v3.j1 j1Var2 = j1Var;
        j1Var2 = j1Var;
        if (y1Var.f3326a == v3.v1.f3283f && yVar != null) {
            j1Var2 = j1Var;
            if (yVar.b()) {
                w wVar = new w();
                h0Var.f3738j.n(wVar);
                v3.y1 y1Var2 = v3.y1.f3318h;
                y1Var = y1Var2.a("ClientCall was cancelled at or after deadline. " + wVar);
                j1Var2 = new Object();
            }
        }
        f4.b.c();
        h0Var.c.execute(new f0(this, y1Var, j1Var2));
    }
}
