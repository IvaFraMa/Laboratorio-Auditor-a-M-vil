package x1;
/* loaded from: classes.dex */
public final /* synthetic */ class x implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ a0 f3558d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ u1.r f3559e;

    public /* synthetic */ x(a0 a0Var, e eVar, int i5) {
        this.c = i5;
        this.f3558d = a0Var;
        this.f3559e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.c;
        u1.r rVar = this.f3559e;
        a0 a0Var = this.f3558d;
        switch (i5) {
            case 0:
                a0Var.f3394j.c.add(rVar);
                rVar.a(null, null);
                return;
            default:
                a0Var.f3394j.c.remove(rVar);
                return;
        }
    }
}
