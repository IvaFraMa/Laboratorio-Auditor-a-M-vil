package j0;

import a2.l;
import android.content.Context;
import java.util.Collection;
import java.util.HashSet;
import java.util.concurrent.Future;
import q.w;
import v3.y1;
import x3.a3;
import x3.m5;
import x3.n3;
/* loaded from: classes.dex */
public final class b implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f1817d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f1818e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f1819f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ Object f1820g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ Object f1821h;

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, Future future, Future future2, int i5) {
        this.c = i5;
        this.f1821h = obj;
        this.f1817d = obj2;
        this.f1818e = obj3;
        this.f1819f = future;
        this.f1820g = future2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y1 y1Var = null;
        switch (this.c) {
            case 0:
                Object obj = this.f1820g;
                try {
                    ((d) this.f1821h).b((Context) this.f1817d, (String) this.f1818e, (String) this.f1819f);
                    l.u(obj);
                    throw null;
                } catch (a unused) {
                    l.u(obj);
                    throw null;
                } catch (UnsatisfiedLinkError unused2) {
                    l.u(obj);
                    throw null;
                }
            default:
                for (m5 m5Var : (Collection) this.f1817d) {
                    if (m5Var != ((m5) this.f1818e)) {
                        m5Var.f3880a.f(a3.G);
                    }
                }
                Future future = (Future) this.f1819f;
                if (future != null) {
                    future.cancel(false);
                }
                Future future2 = (Future) this.f1820g;
                if (future2 != null) {
                    future2.cancel(false);
                }
                a3 a3Var = (a3) this.f1821h;
                w wVar = ((n3) a3Var.D.f3989b).F;
                synchronized (wVar.f2501a) {
                    try {
                        ((Collection) wVar.f2502b).remove(a3Var);
                        if (((Collection) wVar.f2502b).isEmpty()) {
                            y1Var = (y1) wVar.c;
                            wVar.f2502b = new HashSet();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (y1Var != null) {
                    ((n3) wVar.f2503d).E.a(y1Var);
                    return;
                }
                return;
        }
    }
}
