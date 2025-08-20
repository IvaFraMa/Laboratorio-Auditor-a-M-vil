package x4;

import java.util.concurrent.CancellationException;
/* loaded from: classes.dex */
public abstract class b0 extends d5.h {

    /* renamed from: e  reason: collision with root package name */
    public int f4174e;

    public b0(int i5) {
        super(0L, d5.j.f1032g);
        this.f4174e = i5;
    }

    public abstract void b(Object obj, CancellationException cancellationException);

    public abstract i4.e c();

    public Throwable d(Object obj) {
        m mVar = obj instanceof m ? (m) obj : null;
        if (mVar != null) {
            return mVar.f4201a;
        }
        return null;
    }

    public Object g(Object obj) {
        return obj;
    }

    public final void h(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            h4.i.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        h4.i.d(th);
        z3.d.v(c().f(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        Object t5;
        Object obj = g4.i.f1357a;
        a.a aVar = this.f1025d;
        try {
            i4.e c = c();
            h4.i.e(c, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            c5.h hVar = (c5.h) c;
            i4.e eVar = hVar.f538g;
            Object obj2 = hVar.f540i;
            i4.j f6 = eVar.f();
            Object c6 = c5.b0.c(f6, obj2);
            if (c6 != c5.b0.f525a) {
                h4.i.A(eVar, f6);
            }
            i4.j f7 = eVar.f();
            Object i5 = i();
            Throwable d6 = d(i5);
            p0 p0Var = (d6 == null && h4.i.p(this.f4174e)) ? (p0) f7.p(t.f4215d) : null;
            if (p0Var == null || p0Var.b()) {
                t5 = d6 != null ? t0.a.t(d6) : g(i5);
            } else {
                CancellationException x5 = ((x0) p0Var).x();
                b(i5, x5);
                t5 = t0.a.t(x5);
            }
            eVar.j(t5);
            c5.b0.a(f6, c6);
            try {
                aVar.getClass();
            } catch (Throwable th) {
                obj = t0.a.t(th);
            }
            h(null, g4.e.a(obj));
        } catch (Throwable th2) {
            try {
                aVar.getClass();
            } catch (Throwable th3) {
                obj = t0.a.t(th3);
            }
            h(th2, g4.e.a(obj));
        }
    }
}
