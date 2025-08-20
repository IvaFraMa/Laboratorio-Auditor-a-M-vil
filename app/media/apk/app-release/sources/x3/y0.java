package x3;
/* loaded from: classes.dex */
public final class y0 implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ v3 f4123d;

    public /* synthetic */ y0(c3 c3Var, int i5) {
        this.c = i5;
        this.f4123d = c3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.c;
        v3 v3Var = this.f4123d;
        switch (i5) {
            case 0:
                v3Var.e(true);
                return;
            case 1:
                v3Var.e(false);
                return;
            default:
                v3Var.a();
                return;
        }
    }
}
