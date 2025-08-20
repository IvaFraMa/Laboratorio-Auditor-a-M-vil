package d2;

import v3.a1;
/* loaded from: classes.dex */
public final /* synthetic */ class t implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ u f983d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ a1 f984e;

    public /* synthetic */ t(u uVar, a1 a1Var, int i5) {
        this.c = i5;
        this.f983d = uVar;
        this.f984e = a1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.c;
        a1 a1Var = this.f984e;
        u uVar = this.f983d;
        switch (i5) {
            case 0:
                uVar.b(a1Var);
                return;
            case 1:
                uVar.getClass();
                z3.d.p(1, "GrpcCallProvider", "connectivityAttemptTimer elapsed. Resetting the channel.", new Object[0]);
                if (uVar.f987d != null) {
                    z3.d.m("GrpcCallProvider", "Clearing the connectivityAttemptTimer", new Object[0]);
                    uVar.f987d.g();
                    uVar.f987d = null;
                }
                uVar.f986b.a(new t(uVar, a1Var, 3));
                return;
            case 2:
                uVar.getClass();
                uVar.f986b.a(new t(uVar, a1Var, 4));
                return;
            case 3:
                uVar.getClass();
                a1Var.y();
                uVar.f985a = x4.x.b(e2.m.c, new s(0, uVar));
                return;
            default:
                uVar.b(a1Var);
                return;
        }
    }
}
