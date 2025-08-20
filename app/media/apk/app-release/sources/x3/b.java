package x3;
/* loaded from: classes.dex */
public abstract class b extends f {

    /* renamed from: h  reason: collision with root package name */
    public final f6 f3610h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f3611i;

    /* renamed from: j  reason: collision with root package name */
    public k0 f3612j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f3613k;

    /* renamed from: l  reason: collision with root package name */
    public v3.a0 f3614l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f3615m;

    /* renamed from: n  reason: collision with root package name */
    public a f3616n;

    /* renamed from: o  reason: collision with root package name */
    public volatile boolean f3617o;
    public boolean p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f3618q;

    public b(int i5, f6 f6Var, l6 l6Var) {
        super(i5, f6Var, l6Var);
        this.f3614l = v3.a0.f3147d;
        this.f3615m = false;
        this.f3610h = f6Var;
    }

    public final void g(v3.y1 y1Var, j0 j0Var, v3.j1 j1Var) {
        if (!this.f3611i) {
            this.f3611i = true;
            f6 f6Var = this.f3610h;
            if (f6Var.f3716b.compareAndSet(false, true)) {
                for (m2.d0 d0Var : f6Var.f3715a) {
                    d0Var.A(y1Var);
                }
            }
            if (this.c != null) {
                y1Var.e();
            }
            this.f3612j.c(y1Var, j0Var, j1Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(v3.j1 r9) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.b.h(v3.j1):void");
    }

    public final void i(v3.j1 j1Var, v3.y1 y1Var, boolean z5) {
        j(y1Var, j0.c, z5, j1Var);
    }

    public final void j(v3.y1 y1Var, j0 j0Var, boolean z5, v3.j1 j1Var) {
        m2.d0.j(y1Var, "status");
        if (this.p && !z5) {
            return;
        }
        this.p = true;
        this.f3618q = y1Var.e();
        synchronized (this.f3698b) {
            this.f3702g = true;
        }
        if (this.f3615m) {
            this.f3616n = null;
            g(y1Var, j0Var, j1Var);
            return;
        }
        this.f3616n = new a(this, y1Var, j0Var, j1Var, 0);
        t0 t0Var = this.f3697a;
        if (z5) {
            t0Var.close();
        } else {
            t0Var.q();
        }
    }
}
