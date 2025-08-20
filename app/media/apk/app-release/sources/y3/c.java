package y3;

import java.io.IOException;
import java.net.Socket;
import m2.d0;
import x3.x5;
/* loaded from: classes.dex */
public final class c implements e5.o {

    /* renamed from: e  reason: collision with root package name */
    public final x5 f4270e;

    /* renamed from: f  reason: collision with root package name */
    public final d f4271f;

    /* renamed from: g  reason: collision with root package name */
    public final int f4272g;

    /* renamed from: k  reason: collision with root package name */
    public e5.o f4276k;

    /* renamed from: l  reason: collision with root package name */
    public Socket f4277l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f4278m;

    /* renamed from: n  reason: collision with root package name */
    public int f4279n;

    /* renamed from: o  reason: collision with root package name */
    public int f4280o;
    public final Object c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public final e5.e f4269d = new Object();

    /* renamed from: h  reason: collision with root package name */
    public boolean f4273h = false;

    /* renamed from: i  reason: collision with root package name */
    public boolean f4274i = false;

    /* renamed from: j  reason: collision with root package name */
    public boolean f4275j = false;

    /* JADX WARN: Type inference failed for: r0v1, types: [e5.e, java.lang.Object] */
    public c(x5 x5Var, d dVar) {
        d0.j(x5Var, "executor");
        this.f4270e = x5Var;
        d0.j(dVar, "exceptionHandler");
        this.f4271f = dVar;
        this.f4272g = 10000;
    }

    public final void a(e5.b bVar, Socket socket) {
        d0.n("AsyncSink's becomeConnected should only be called once.", this.f4276k == null);
        this.f4276k = bVar;
        this.f4277l = socket;
    }

    @Override // e5.o, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f4275j) {
            return;
        }
        this.f4275j = true;
        this.f4270e.execute(new q.i(8, this));
    }

    @Override // e5.o, java.io.Flushable
    public final void flush() {
        if (!this.f4275j) {
            f4.b.d();
            try {
                synchronized (this.c) {
                    if (this.f4274i) {
                        f4.b.f1274a.getClass();
                        return;
                    }
                    this.f4274i = true;
                    this.f4270e.execute(new a(this, 1));
                    f4.b.f1274a.getClass();
                    return;
                }
            } catch (Throwable th) {
                try {
                    f4.b.f1274a.getClass();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        throw new IOException("closed");
    }

    @Override // e5.o
    public final void s(e5.e eVar, long j5) {
        d0.j(eVar, "source");
        if (!this.f4275j) {
            f4.b.d();
            try {
                synchronized (this.c) {
                    this.f4269d.s(eVar, j5);
                    int i5 = this.f4280o + this.f4279n;
                    this.f4280o = i5;
                    this.f4279n = 0;
                    boolean z5 = true;
                    if (!this.f4278m && i5 > this.f4272g) {
                        this.f4278m = true;
                    } else {
                        if (!this.f4273h && !this.f4274i && this.f4269d.a() > 0) {
                            this.f4273h = true;
                            z5 = false;
                        }
                        f4.b.f1274a.getClass();
                        return;
                    }
                    if (z5) {
                        try {
                            this.f4277l.close();
                        } catch (IOException e6) {
                            ((o) this.f4271f).r(e6);
                        }
                        f4.b.f1274a.getClass();
                        return;
                    }
                    this.f4270e.execute(new a(this, 0));
                    f4.b.f1274a.getClass();
                    return;
                }
            } catch (Throwable th) {
                try {
                    f4.b.f1274a.getClass();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        throw new IOException("closed");
    }
}
