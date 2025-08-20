package x3;
/* loaded from: classes.dex */
public abstract class f implements j, x3 {

    /* renamed from: a  reason: collision with root package name */
    public t0 f3697a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f3698b = new Object();
    public final l6 c;

    /* renamed from: d  reason: collision with root package name */
    public final z3 f3699d;

    /* renamed from: e  reason: collision with root package name */
    public int f3700e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3701f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f3702g;

    public f(int i5, f6 f6Var, l6 l6Var) {
        m2.d0.j(l6Var, "transportTracer");
        this.c = l6Var;
        z3 z3Var = new z3(this, i5, f6Var, l6Var);
        this.f3699d = z3Var;
        this.f3697a = z3Var;
    }

    @Override // x3.x3
    public final void a(h6 h6Var) {
        ((b) this).f3612j.a(h6Var);
    }

    public final boolean e() {
        boolean z5;
        synchronized (this.f3698b) {
            try {
                z5 = this.f3701f && this.f3700e < 32768 && !this.f3702g;
            } finally {
            }
        }
        return z5;
    }

    public final void f() {
        boolean e6;
        synchronized (this.f3698b) {
            e6 = e();
        }
        if (e6) {
            ((b) this).f3612j.b();
        }
    }
}
