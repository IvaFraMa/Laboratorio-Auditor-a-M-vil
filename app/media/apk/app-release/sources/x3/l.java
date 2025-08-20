package x3;
/* loaded from: classes.dex */
public final class l implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f3831d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f3832e;

    public /* synthetic */ l(Object obj, boolean z5, int i5) {
        this.c = i5;
        this.f3832e = obj;
        this.f3831d = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.c;
        Object obj = this.f3832e;
        boolean z5 = this.f3831d;
        switch (i5) {
            case 0:
                ((m) obj).f3865b.c(z5);
                return;
            case 1:
                ((e1) obj).c.o(z5);
                return;
            default:
                if (z5) {
                    h1 h1Var = (h1) ((y1) obj).f4125e;
                    h1Var.f3763o = true;
                    if (h1Var.f3760l > 0) {
                        g1.i iVar = h1Var.f3762n;
                        iVar.f1349a = false;
                        iVar.b();
                    }
                }
                ((h1) ((y1) obj).f4125e).f3767t = false;
                return;
        }
    }
}
