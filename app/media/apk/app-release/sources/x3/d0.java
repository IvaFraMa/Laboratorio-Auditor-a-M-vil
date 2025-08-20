package x3;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class d0 extends s0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f3647e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f3648f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ Object f3649g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(g0 g0Var) {
        super(0, g0Var.c.f3734f);
        u1.z0 z0Var = f4.a.f1273b;
        this.f3647e = 1;
        this.f3649g = g0Var;
        this.f3648f = z0Var;
    }

    @Override // x3.s0
    public final void b() {
        List<Runnable> list;
        switch (this.f3647e) {
            case 1:
                Object obj = this.f3649g;
                f4.b.d();
                try {
                    f4.c cVar = ((g0) obj).c.f3731b;
                    f4.b.a();
                    f4.b.b();
                    if (((g0) obj).f3718b == null) {
                        ((g0) obj).f3717a.m();
                    }
                    f4.b.f1274a.getClass();
                    return;
                } catch (Throwable th) {
                    try {
                        f4.b.f1274a.getClass();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            default:
                w0 w0Var = (w0) this.f3648f;
                w0Var.getClass();
                List arrayList = new ArrayList();
                while (true) {
                    synchronized (w0Var) {
                        try {
                            if (w0Var.f4085f.isEmpty()) {
                                w0Var.f4085f = null;
                                w0Var.f4084e = true;
                                return;
                            }
                            list = w0Var.f4085f;
                            w0Var.f4085f = arrayList;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    for (Runnable runnable : list) {
                        runnable.run();
                    }
                    list.clear();
                    arrayList = list;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(x0 x0Var, w0 w0Var) {
        super(0, x0Var.c);
        this.f3647e = 2;
        this.f3649g = x0Var;
        this.f3648f = w0Var;
    }
}
