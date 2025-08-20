package x3;
/* loaded from: classes.dex */
public final class b2 implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ l2 f3621d;

    public /* synthetic */ b2(l2 l2Var, int i5) {
        this.c = i5;
        this.f3621d = l2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.c;
        v3.t tVar = v3.t.c;
        switch (i5) {
            case 0:
                l2 l2Var = this.f3621d;
                l2Var.f3849q = null;
                l2Var.f3843j.h(2, "CONNECTING after backoff");
                l2.h(l2Var, tVar);
                l2.i(l2Var);
                return;
            case 1:
                if (this.f3621d.f3856x.f3279a == v3.t.f3272f) {
                    this.f3621d.f3843j.h(2, "CONNECTING as requested");
                    l2.h(this.f3621d, tVar);
                    l2.i(this.f3621d);
                    return;
                }
                return;
            default:
                l2 l2Var2 = this.f3621d;
                l2Var2.f3843j.h(2, "Terminated");
                m3 m3Var = (m3) l2Var2.f3838e.f4111b;
                m3Var.f3878m.A.remove(l2Var2);
                v3.m0 m0Var = (v3.m0) m3Var.f3878m.P.f3219b.remove(Long.valueOf(l2Var2.b().c));
                n3.B(m3Var.f3878m);
                return;
        }
    }
}
