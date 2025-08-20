package x3;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class e1 implements i0 {

    /* renamed from: a  reason: collision with root package name */
    public volatile boolean f3673a;

    /* renamed from: b  reason: collision with root package name */
    public k0 f3674b;
    public i0 c;

    /* renamed from: d  reason: collision with root package name */
    public v3.y1 f3675d;

    /* renamed from: f  reason: collision with root package name */
    public d1 f3677f;

    /* renamed from: g  reason: collision with root package name */
    public long f3678g;

    /* renamed from: h  reason: collision with root package name */
    public long f3679h;

    /* renamed from: e  reason: collision with root package name */
    public List f3676e = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public ArrayList f3680i = new ArrayList();

    @Override // x3.g6
    public final void a(int i5) {
        m2.d0.n("May only be called after start", this.f3674b != null);
        if (this.f3673a) {
            this.c.a(i5);
        } else {
            p(new b1(this, i5, 0));
        }
    }

    @Override // x3.i0
    public final void b(int i5) {
        m2.d0.n("May only be called before start", this.f3674b == null);
        this.f3680i.add(new b1(this, i5, 2));
    }

    @Override // x3.g6
    public final void c(v3.o oVar) {
        m2.d0.n("May only be called before start", this.f3674b == null);
        m2.d0.j(oVar, "compressor");
        this.f3680i.add(new y1(this, 9, oVar));
    }

    @Override // x3.i0
    public final void d(int i5) {
        m2.d0.n("May only be called before start", this.f3674b == null);
        this.f3680i.add(new b1(this, i5, 1));
    }

    @Override // x3.g6
    public final boolean e() {
        if (this.f3673a) {
            return this.c.e();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, v3.j1] */
    @Override // x3.i0
    public void f(v3.y1 y1Var) {
        boolean z5;
        boolean z6 = false;
        boolean z7 = true;
        if (this.f3674b != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        m2.d0.n("May only be called after start", z5);
        m2.d0.j(y1Var, "reason");
        synchronized (this) {
            try {
                i0 i0Var = this.c;
                if (i0Var == null) {
                    f4 f4Var = f4.f3711a;
                    if (i0Var != null) {
                        z7 = false;
                    }
                    m2.d0.m(i0Var, "realStream already set to %s", z7);
                    this.c = f4Var;
                    this.f3679h = System.nanoTime();
                    this.f3675d = y1Var;
                } else {
                    z6 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z6) {
            p(new y1(this, 14, y1Var));
            return;
        }
        q();
        s(y1Var);
        this.f3674b.c(y1Var, j0.c, new Object());
    }

    @Override // x3.g6
    public final void flush() {
        m2.d0.n("May only be called after start", this.f3674b != null);
        if (this.f3673a) {
            this.c.flush();
        } else {
            p(new c1(this, 2));
        }
    }

    @Override // x3.g6
    public final void g(InputStream inputStream) {
        m2.d0.n("May only be called after start", this.f3674b != null);
        m2.d0.j(inputStream, "message");
        if (this.f3673a) {
            this.c.g(inputStream);
        } else {
            p(new y1(this, 13, inputStream));
        }
    }

    @Override // x3.i0
    public final void h(String str) {
        m2.d0.n("May only be called before start", this.f3674b == null);
        m2.d0.j(str, "authority");
        this.f3680i.add(new y1(this, 12, str));
    }

    @Override // x3.i0
    public final void i(v3.a0 a0Var) {
        m2.d0.n("May only be called before start", this.f3674b == null);
        m2.d0.j(a0Var, "decompressorRegistry");
        this.f3680i.add(new y1(this, 10, a0Var));
    }

    @Override // x3.i0
    public final void j(v3.y yVar) {
        m2.d0.n("May only be called before start", this.f3674b == null);
        this.f3680i.add(new y1(this, 11, yVar));
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, v3.j1] */
    @Override // x3.i0
    public final void k(k0 k0Var) {
        v3.y1 y1Var;
        boolean z5;
        d1 d1Var;
        m2.d0.n("already started", this.f3674b == null);
        synchronized (this) {
            try {
                y1Var = this.f3675d;
                z5 = this.f3673a;
                d1Var = k0Var;
                if (!z5) {
                    d1 d1Var2 = new d1(k0Var);
                    this.f3677f = d1Var2;
                    d1Var = d1Var2;
                }
                this.f3674b = d1Var;
                this.f3678g = System.nanoTime();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (y1Var != null) {
            d1Var.c(y1Var, j0.c, new Object());
        } else if (z5) {
            r(d1Var);
        }
    }

    @Override // x3.g6
    public final void l() {
        m2.d0.n("May only be called before start", this.f3674b == null);
        this.f3680i.add(new c1(this, 0));
    }

    @Override // x3.i0
    public final void m() {
        m2.d0.n("May only be called after start", this.f3674b != null);
        p(new c1(this, 3));
    }

    @Override // x3.i0
    public void n(w wVar) {
        synchronized (this) {
            try {
                if (this.f3674b == null) {
                    return;
                }
                if (this.c != null) {
                    wVar.c(Long.valueOf(this.f3679h - this.f3678g), "buffered_nanos");
                    this.c.n(wVar);
                } else {
                    wVar.c(Long.valueOf(System.nanoTime() - this.f3678g), "buffered_nanos");
                    wVar.b("waiting_for_connection");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // x3.i0
    public final void o(boolean z5) {
        m2.d0.n("May only be called before start", this.f3674b == null);
        this.f3680i.add(new l(this, z5, 1));
    }

    public final void p(Runnable runnable) {
        m2.d0.n("May only be called after start", this.f3674b != null);
        synchronized (this) {
            try {
                if (this.f3673a) {
                    runnable.run();
                } else {
                    this.f3676e.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
        if (r0.hasNext() == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002e, code lost:
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q() {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5:
            monitor-enter(r3)
            java.util.List r1 = r3.f3676e     // Catch: java.lang.Throwable -> L1d
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L1d
            if (r1 == 0) goto L1f
            r0 = 0
            r3.f3676e = r0     // Catch: java.lang.Throwable -> L1d
            r0 = 1
            r3.f3673a = r0     // Catch: java.lang.Throwable -> L1d
            x3.d1 r0 = r3.f3677f     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L1c
            r0.f()
        L1c:
            return
        L1d:
            r0 = move-exception
            goto L3d
        L1f:
            java.util.List r1 = r3.f3676e     // Catch: java.lang.Throwable -> L1d
            r3.f3676e = r0     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            java.util.Iterator r0 = r1.iterator()
        L28:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L38
            java.lang.Object r2 = r0.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L28
        L38:
            r1.clear()
            r0 = r1
            goto L5
        L3d:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.e1.q():void");
    }

    public final void r(k0 k0Var) {
        Iterator it = this.f3680i.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f3680i = null;
        this.c.k(k0Var);
    }

    public void s(v3.y1 y1Var) {
    }

    public final c1 t(i0 i0Var) {
        boolean z5;
        synchronized (this) {
            try {
                if (this.c != null) {
                    return null;
                }
                m2.d0.j(i0Var, "stream");
                i0 i0Var2 = this.c;
                if (i0Var2 == null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                m2.d0.m(i0Var2, "realStream already set to %s", z5);
                this.c = i0Var;
                this.f3679h = System.nanoTime();
                k0 k0Var = this.f3674b;
                if (k0Var == null) {
                    this.f3676e = null;
                    this.f3673a = true;
                }
                if (k0Var == null) {
                    return null;
                }
                r(k0Var);
                return new c1(this, 1);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
