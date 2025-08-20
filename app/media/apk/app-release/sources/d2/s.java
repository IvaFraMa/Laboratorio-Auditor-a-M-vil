package d2;

import android.content.Context;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import v3.a1;
import v3.b1;
import v3.c1;
import v3.d1;
import v3.x0;
/* loaded from: classes.dex */
public final /* synthetic */ class s implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f981a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f982b;

    public /* synthetic */ s(int i5, Object obj) {
        this.f981a = i5;
        this.f982b = obj;
    }

    private final w3.a a() {
        d1 d1Var;
        u uVar = (u) this.f982b;
        Context context = uVar.f988e;
        x1.i iVar = uVar.f989f;
        try {
            c1.a.a(context);
        } catch (IllegalStateException | l0.f | l0.g e6) {
            z3.d.p(2, "GrpcCallProvider", "Failed to update ssl context: %s", e6);
        }
        String str = (String) iVar.f3435e;
        Logger logger = d1.c;
        synchronized (d1.class) {
            try {
                if (d1.f3171d == null) {
                    List<c1> N = z3.d.N(c1.class, d1.b(), c1.class.getClassLoader(), new x0());
                    d1.f3171d = new d1();
                    for (c1 c1Var : N) {
                        Logger logger2 = d1.c;
                        logger2.fine("Service loader found " + c1Var);
                        d1.f3171d.a(c1Var);
                    }
                    d1.f3171d.d();
                }
                d1Var = d1.f3171d;
            } catch (Throwable th) {
                throw th;
            }
        }
        c1 c = d1Var.c();
        if (c != null) {
            b1 a6 = c.a(str);
            if (!iVar.f3433b) {
                a6.c();
            }
            a6.b(TimeUnit.SECONDS);
            w3.b bVar = new w3.b(a6);
            bVar.f3382b = context;
            a1 a7 = bVar.a();
            uVar.f986b.a(new t(uVar, a7, 0));
            v3.e c6 = v3.e.f3176k.c(d4.b.f1001a, d4.a.c);
            v3.f fVar = uVar.f990g;
            v3.d b6 = v3.e.b(c6);
            b6.f3164d = fVar;
            v3.e eVar = new v3.e(b6);
            e2.e eVar2 = uVar.f986b.f1075a;
            v3.d b7 = v3.e.b(eVar);
            b7.f3163b = eVar2;
            uVar.c = new v3.e(b7);
            z3.d.p(1, "GrpcCallProvider", "Channel successfully reset.", new Object[0]);
            return (w3.a) a7;
        }
        throw new RuntimeException("No functional channel service provider found. Try adding a dependency on the grpc-okhttp, grpc-netty, or grpc-netty-shaded artifact");
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f981a) {
            case 0:
                return a();
            default:
                f2.a aVar = (f2.a) this.f982b;
                synchronized (aVar) {
                    ((f2.e) aVar.f1255a.get()).i(System.currentTimeMillis(), ((j2.b) aVar.c.get()).a());
                }
                return null;
        }
    }
}
