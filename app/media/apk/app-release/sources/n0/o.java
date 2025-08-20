package n0;

import x3.x0;
import x3.z3;
/* loaded from: classes.dex */
public final class o implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2079d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f2080e;

    public /* synthetic */ o(int i5, int i6, Object obj) {
        this.c = i6;
        this.f2080e = obj;
        this.f2079d = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.c;
        int i6 = this.f2079d;
        Object obj = this.f2080e;
        switch (i5) {
            case 0:
                ((q) obj).i(i6);
                return;
            case 1:
                try {
                    Thread.sleep((long) ((Math.random() * 500.0d) + 500.0d));
                } catch (InterruptedException unused) {
                }
                ((p2.d) obj).j(i6);
                return;
            case 2:
                x3.k kVar = (x3.k) obj;
                if (!((z3) kVar.f3810e).O()) {
                    try {
                        ((z3) ((x3.k) obj).f3810e).a(i6);
                        return;
                    } catch (Throwable th) {
                        ((x3.m) kVar.f3809d).b(th);
                        ((z3) kVar.f3810e).close();
                        return;
                    }
                }
                return;
            case 3:
                ((x3.m) obj).f3865b.d(i6);
                return;
            default:
                ((x0) obj).f4104f.c(i6);
                return;
        }
    }
}
