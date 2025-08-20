package x3;
/* loaded from: classes.dex */
public final class k5 implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ l5 f3828d;

    public /* synthetic */ k5(l5 l5Var, int i5) {
        this.c = i5;
        this.f3828d = l5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.c;
        l5 l5Var = this.f3828d;
        switch (i5) {
            case 0:
                a3 a3Var = l5Var.f3861b;
                a3Var.f3604z = true;
                k0 k0Var = a3Var.f3599u;
                k kVar = a3Var.f3597s;
                k0Var.c((v3.y1) kVar.c, (j0) kVar.f3809d, (v3.j1) kVar.f3810e);
                return;
            default:
                a3 a3Var2 = l5Var.f3861b;
                if (!a3Var2.f3604z) {
                    a3Var2.f3599u.b();
                    return;
                }
                return;
        }
    }
}
