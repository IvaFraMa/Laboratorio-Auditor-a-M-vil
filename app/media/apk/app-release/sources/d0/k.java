package d0;

import android.content.Context;
import java.math.BigInteger;
import java.util.concurrent.locks.ReentrantLock;
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ k f848a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final g4.f f849b;
    public static final b c;

    /* JADX WARN: Type inference failed for: r0v0, types: [d0.k, java.lang.Object] */
    static {
        q4.n.a(l.class).b();
        f849b = new g4.f(j.f847d);
        c = b.f833a;
    }

    public static c0.a a(Context context) {
        h4.i.g(context, "context");
        e0.a aVar = (e0.a) f849b.a();
        if (aVar == null) {
            g0.o oVar = g0.o.c;
            if (g0.o.c == null) {
                ReentrantLock reentrantLock = g0.o.f1335d;
                reentrantLock.lock();
                try {
                    if (g0.o.c == null) {
                        g0.l lVar = null;
                        try {
                            a0.j c6 = g0.j.c();
                            if (c6 != null) {
                                a0.j jVar = a0.j.f18h;
                                h4.i.g(jVar, "other");
                                Object a6 = c6.f22g.a();
                                h4.i.f(a6, "<get-bigInteger>(...)");
                                Object a7 = jVar.f22g.a();
                                h4.i.f(a7, "<get-bigInteger>(...)");
                                if (((BigInteger) a6).compareTo((BigInteger) a7) >= 0) {
                                    g0.l lVar2 = new g0.l(context);
                                    if (lVar2.i()) {
                                        lVar = lVar2;
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        g0.o.c = new g0.o(lVar);
                    }
                } finally {
                    reentrantLock.unlock();
                }
            }
            aVar = g0.o.c;
            h4.i.d(aVar);
        }
        s sVar = s.f862b;
        c0.a aVar2 = new c0.a(aVar);
        c.getClass();
        return aVar2;
    }
}
