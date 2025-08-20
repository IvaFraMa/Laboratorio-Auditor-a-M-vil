package x3;
/* loaded from: classes.dex */
public final class j5 implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ m5 f3806d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ l5 f3807e;

    public /* synthetic */ j5(l5 l5Var, m5 m5Var, int i5) {
        this.c = i5;
        this.f3807e = l5Var;
        this.f3806d = m5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.c;
        l5 l5Var = this.f3807e;
        switch (i5) {
            case 0:
                l5Var.f3861b.f3582b.execute(new v0(11, this));
                return;
            default:
                a3 a3Var = l5Var.f3861b;
                v3.e1 e1Var = a3.E;
                a3Var.t(this.f3806d);
                return;
        }
    }
}
