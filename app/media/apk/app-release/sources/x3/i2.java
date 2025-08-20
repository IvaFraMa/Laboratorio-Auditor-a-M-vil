package x3;
/* loaded from: classes.dex */
public final class i2 implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ j2 f3778d;

    public /* synthetic */ i2(j2 j2Var, int i5) {
        this.c = i5;
        this.f3778d = j2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        switch (this.c) {
            case 0:
                j2 j2Var = this.f3778d;
                l2 l2Var = j2Var.c;
                l2Var.f3848o = null;
                if (l2Var.f3857y != null) {
                    if (l2Var.f3855w == null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    m2.d0.n("Unexpected non-null activeTransport", z5);
                    j2 j2Var2 = this.f3778d;
                    j2Var2.f3796a.a(j2Var2.c.f3857y);
                    return;
                }
                p0 p0Var = l2Var.f3854v;
                p0 p0Var2 = j2Var.f3796a;
                if (p0Var == p0Var2) {
                    l2Var.f3855w = p0Var2;
                    l2 l2Var2 = this.f3778d.c;
                    l2Var2.f3854v = null;
                    l2.h(l2Var2, v3.t.f3270d);
                    return;
                }
                return;
            default:
                j2 j2Var3 = this.f3778d;
                j2Var3.c.f3852t.remove(j2Var3.f3796a);
                if (this.f3778d.c.f3856x.f3279a == v3.t.f3273g && this.f3778d.c.f3852t.isEmpty()) {
                    l2 l2Var3 = this.f3778d.c;
                    l2Var3.getClass();
                    l2Var3.f3845l.execute(new b2(l2Var3, 2));
                    return;
                }
                return;
        }
    }
}
