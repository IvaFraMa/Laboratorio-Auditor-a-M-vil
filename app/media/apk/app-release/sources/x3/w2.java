package x3;
/* loaded from: classes.dex */
public final class w2 implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ n3 f4091d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w2(n3 n3Var) {
        this(n3Var, 5);
        this.c = 5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.c) {
            case 0:
                this.f4091d.C(true);
                return;
            case 1:
                n3 n3Var = this.f4091d;
                if (!n3Var.G.get() && n3Var.f3918x != null) {
                    n3Var.C(false);
                    n3.z(n3Var);
                    return;
                }
                return;
            case 2:
                this.f4091d.D();
                if (this.f4091d.f3919y != null) {
                    this.f4091d.f3919y.getClass();
                }
                e3 e3Var = this.f4091d.f3918x;
                if (e3Var != null) {
                    ((v3.w0) e3Var.f3683a.f2502b).e();
                    return;
                }
                return;
            case 3:
                n3 n3Var2 = this.f4091d;
                n3Var2.O.h(2, "Entering SHUTDOWN state");
                n3Var2.f3912r.b(v3.t.f3273g);
                return;
            case 4:
                n3 n3Var3 = this.f4091d;
                if (!n3Var3.H) {
                    n3Var3.H = true;
                    n3.A(n3Var3);
                    return;
                }
                return;
            default:
                n3 n3Var4 = this.f4091d;
                if (n3Var4.f3918x != null) {
                    n3.z(n3Var4);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ w2(n3 n3Var, int i5) {
        this.c = i5;
        this.f4091d = n3Var;
    }
}
