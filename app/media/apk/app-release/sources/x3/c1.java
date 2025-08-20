package x3;
/* loaded from: classes.dex */
public final class c1 implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ e1 f3638d;

    public /* synthetic */ c1(e1 e1Var, int i5) {
        this.c = i5;
        this.f3638d = e1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.c;
        e1 e1Var = this.f3638d;
        switch (i5) {
            case 0:
                e1Var.c.l();
                return;
            case 1:
                e1Var.q();
                return;
            case 2:
                e1Var.c.flush();
                return;
            default:
                e1Var.c.m();
                return;
        }
    }
}
