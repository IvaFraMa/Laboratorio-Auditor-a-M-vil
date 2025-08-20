package x3;
/* loaded from: classes.dex */
public final class f0 extends s0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ v3.y1 f3703e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ v3.j1 f3704f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ g0 f3705g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(g0 g0Var, v3.y1 y1Var, v3.j1 j1Var) {
        super(0, g0Var.c.f3734f);
        this.f3705g = g0Var;
        this.f3703e = y1Var;
        this.f3704f = j1Var;
    }

    @Override // x3.s0
    public final void b() {
        f4.b.d();
        try {
            f4.c cVar = this.f3705g.c.f3731b;
            f4.b.a();
            f4.a aVar = f4.b.f1274a;
            aVar.getClass();
            c();
            aVar.getClass();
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
    public final void c() {
        u2 u2Var;
        v3.y1 y1Var = this.f3703e;
        v3.j1 j1Var = this.f3704f;
        v3.y1 y1Var2 = this.f3705g.f3718b;
        v3.j1 j1Var2 = j1Var;
        if (y1Var2 != null) {
            y1Var = y1Var2;
            j1Var2 = new Object();
        }
        this.f3705g.c.f3739k = true;
        try {
            g0 g0Var = this.f3705g;
            h0 h0Var = g0Var.c;
            v3.f fVar = g0Var.f3717a;
            h0Var.getClass();
            fVar.j(j1Var2, y1Var);
        } finally {
            this.f3705g.c.g();
            z zVar = this.f3705g.c.f3733e;
            if (y1Var.e()) {
                u2Var = zVar.c;
            } else {
                u2Var = zVar.f4138d;
            }
            u2Var.a();
        }
    }
}
