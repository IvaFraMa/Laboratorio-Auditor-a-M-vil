package f1;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import o0.h0;
/* loaded from: classes.dex */
public final class p extends h {

    /* renamed from: a  reason: collision with root package name */
    public final Object f1250a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final h0 f1251b = new h0();
    public boolean c;

    /* renamed from: d  reason: collision with root package name */
    public volatile boolean f1252d;

    /* renamed from: e  reason: collision with root package name */
    public Object f1253e;

    /* renamed from: f  reason: collision with root package name */
    public Exception f1254f;

    @Override // f1.h
    public final p a(o oVar, c cVar) {
        this.f1251b.R(new m(oVar, cVar));
        s();
        return this;
    }

    @Override // f1.h
    public final p b(d dVar) {
        this.f1251b.R(new m(j.f1235a, dVar));
        s();
        return this;
    }

    @Override // f1.h
    public final p c(Executor executor, d dVar) {
        this.f1251b.R(new m(executor, dVar));
        s();
        return this;
    }

    @Override // f1.h
    public final p d(Executor executor, e eVar) {
        this.f1251b.R(new m(executor, eVar));
        s();
        return this;
    }

    @Override // f1.h
    public final p e(Executor executor, f fVar) {
        this.f1251b.R(new m(executor, fVar));
        s();
        return this;
    }

    @Override // f1.h
    public final h f(Executor executor, a aVar) {
        p pVar = new p();
        this.f1251b.R(new l(executor, aVar, pVar, 0));
        s();
        return pVar;
    }

    @Override // f1.h
    public final p g(p1.a aVar) {
        return (p) f(j.f1235a, aVar);
    }

    @Override // f1.h
    public final h h(Executor executor, a aVar) {
        p pVar = new p();
        this.f1251b.R(new l(executor, aVar, pVar, 1));
        s();
        return pVar;
    }

    @Override // f1.h
    public final Exception i() {
        Exception exc;
        synchronized (this.f1250a) {
            exc = this.f1254f;
        }
        return exc;
    }

    @Override // f1.h
    public final Object j() {
        Object obj;
        synchronized (this.f1250a) {
            try {
                t0.a.l("Task is not yet complete", this.c);
                if (!this.f1252d) {
                    Exception exc = this.f1254f;
                    if (exc == null) {
                        obj = this.f1253e;
                    } else {
                        throw new RuntimeException(exc);
                    }
                } else {
                    throw new CancellationException("Task is already canceled.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // f1.h
    public final boolean k() {
        return this.f1252d;
    }

    @Override // f1.h
    public final boolean l() {
        boolean z5;
        synchronized (this.f1250a) {
            z5 = this.c;
        }
        return z5;
    }

    @Override // f1.h
    public final boolean m() {
        boolean z5;
        synchronized (this.f1250a) {
            try {
                z5 = false;
                if (this.c && !this.f1252d && this.f1254f == null) {
                    z5 = true;
                }
            } finally {
            }
        }
        return z5;
    }

    public final p n(e eVar) {
        d(j.f1235a, eVar);
        return this;
    }

    public final void o(Exception exc) {
        if (exc != null) {
            synchronized (this.f1250a) {
                r();
                this.c = true;
                this.f1254f = exc;
            }
            this.f1251b.S(this);
            return;
        }
        throw new NullPointerException("Exception must not be null");
    }

    public final void p(Object obj) {
        synchronized (this.f1250a) {
            r();
            this.c = true;
            this.f1253e = obj;
        }
        this.f1251b.S(this);
    }

    public final void q() {
        synchronized (this.f1250a) {
            try {
                if (this.c) {
                    return;
                }
                this.c = true;
                this.f1252d = true;
                this.f1251b.S(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r() {
        String str;
        if (this.c) {
            int i5 = b.c;
            if (l()) {
                Exception i6 = i();
                if (i6 == null) {
                    if (!m()) {
                        if (k()) {
                            str = "cancellation";
                        } else {
                            str = "unknown issue";
                        }
                    } else {
                        str = "result ".concat(String.valueOf(j()));
                    }
                } else {
                    str = "failure";
                }
                throw new IllegalStateException("Complete with: ".concat(str), i6);
            }
            throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
    }

    public final void s() {
        synchronized (this.f1250a) {
            try {
                if (this.c) {
                    this.f1251b.S(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
