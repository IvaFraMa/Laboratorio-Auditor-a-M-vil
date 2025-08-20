package x3;
/* loaded from: classes.dex */
public final class b1 implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f3619d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ e1 f3620e;

    public /* synthetic */ b1(e1 e1Var, int i5, int i6) {
        this.c = i6;
        this.f3620e = e1Var;
        this.f3619d = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.c;
        int i6 = this.f3619d;
        e1 e1Var = this.f3620e;
        switch (i5) {
            case 0:
                e1Var.c.a(i6);
                return;
            case 1:
                e1Var.c.d(i6);
                return;
            default:
                e1Var.c.b(i6);
                return;
        }
    }
}
