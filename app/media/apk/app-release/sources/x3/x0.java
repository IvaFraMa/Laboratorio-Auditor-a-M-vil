package x3;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public abstract class x0 extends v3.g {

    /* renamed from: j  reason: collision with root package name */
    public static final v3.h f4099j;

    /* renamed from: a  reason: collision with root package name */
    public final ScheduledFuture f4100a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f4101b;
    public final v3.x c;

    /* renamed from: d  reason: collision with root package name */
    public volatile boolean f4102d;

    /* renamed from: e  reason: collision with root package name */
    public v3.f f4103e;

    /* renamed from: f  reason: collision with root package name */
    public v3.g f4104f;

    /* renamed from: g  reason: collision with root package name */
    public v3.y1 f4105g;

    /* renamed from: h  reason: collision with root package name */
    public List f4106h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public w0 f4107i;

    /* JADX WARN: Type inference failed for: r0v2, types: [v3.h, java.lang.Object] */
    static {
        Logger.getLogger(x0.class.getName());
        f4099j = new Object();
    }

    public x0(Executor executor, l3 l3Var, v3.y yVar) {
        String str;
        ScheduledFuture<?> schedule;
        m2.d0.j(executor, "callExecutor");
        this.f4101b = executor;
        m2.d0.j(l3Var, "scheduler");
        v3.x b6 = v3.x.b();
        this.c = b6;
        b6.getClass();
        if (yVar == null) {
            schedule = null;
        } else {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long c = yVar.c(timeUnit);
            long abs = Math.abs(c);
            TimeUnit timeUnit2 = TimeUnit.SECONDS;
            long nanos = abs / timeUnit2.toNanos(1L);
            long abs2 = Math.abs(c) % timeUnit2.toNanos(1L);
            StringBuilder sb = new StringBuilder();
            if (c < 0) {
                str = "ClientCall started after CallOptions deadline was exceeded. Deadline has been exceeded for ";
            } else {
                str = "Deadline CallOptions will be exceeded in ";
            }
            sb.append(str);
            sb.append(nanos);
            sb.append(String.format(Locale.US, ".%09d", Long.valueOf(abs2)));
            sb.append("s. ");
            schedule = l3Var.c.schedule(new y1(this, 3, sb), c, timeUnit);
        }
        this.f4100a = schedule;
    }

    @Override // v3.g
    public final void a(String str, Throwable th) {
        v3.y1 y1Var = v3.y1.f3316f;
        if (str == null) {
            str = "Call cancelled without message";
        }
        v3.y1 g5 = y1Var.g(str);
        if (th != null) {
            g5 = g5.f(th);
        }
        f(g5, false);
    }

    @Override // v3.g
    public final void b() {
        g(new v0(0, this));
    }

    @Override // v3.g
    public final void c(int i5) {
        if (this.f4102d) {
            this.f4104f.c(i5);
        } else {
            g(new n0.o(i5, 4, this));
        }
    }

    @Override // v3.g
    public final void d(Object obj) {
        if (this.f4102d) {
            this.f4104f.d(obj);
        } else {
            g(new y1(this, 5, obj));
        }
    }

    @Override // v3.g
    public final void e(v3.f fVar, v3.j1 j1Var) {
        v3.y1 y1Var;
        boolean z5;
        m2.d0.n("already started", this.f4103e == null);
        synchronized (this) {
            try {
                m2.d0.j(fVar, "listener");
                this.f4103e = fVar;
                y1Var = this.f4105g;
                z5 = this.f4102d;
                if (!z5) {
                    w0 w0Var = new w0(fVar);
                    this.f4107i = w0Var;
                    fVar = w0Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (y1Var != null) {
            this.f4101b.execute(new e0(this, fVar, y1Var));
        } else if (z5) {
            this.f4104f.e(fVar, j1Var);
        } else {
            g(new n0.e0(this, fVar, j1Var, 3));
        }
    }

    public final void f(v3.y1 y1Var, boolean z5) {
        v3.f fVar;
        synchronized (this) {
            try {
                v3.g gVar = this.f4104f;
                boolean z6 = true;
                if (gVar == null) {
                    v3.h hVar = f4099j;
                    if (gVar != null) {
                        z6 = false;
                    }
                    m2.d0.m(gVar, "realCall already set to %s", z6);
                    ScheduledFuture scheduledFuture = this.f4100a;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f4104f = hVar;
                    fVar = this.f4103e;
                    this.f4105g = y1Var;
                    z6 = false;
                } else if (z5) {
                    return;
                } else {
                    fVar = null;
                }
                if (z6) {
                    g(new y1(this, 4, y1Var));
                } else {
                    if (fVar != null) {
                        this.f4101b.execute(new e0(this, fVar, y1Var));
                    }
                    h();
                }
                j3 j3Var = (j3) this;
                j3Var.f3802o.f3817d.f3908m.execute(new v0(6, j3Var));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.f4102d) {
                    runnable.run();
                } else {
                    this.f4106h.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
        if (r0.hasNext() == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h() {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5:
            monitor-enter(r3)
            java.util.List r1 = r3.f4106h     // Catch: java.lang.Throwable -> L24
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L26
            r0 = 0
            r3.f4106h = r0     // Catch: java.lang.Throwable -> L24
            r0 = 1
            r3.f4102d = r0     // Catch: java.lang.Throwable -> L24
            x3.w0 r0 = r3.f4107i     // Catch: java.lang.Throwable -> L24
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto L23
            java.util.concurrent.Executor r1 = r3.f4101b
            x3.d0 r2 = new x3.d0
            r2.<init>(r3, r0)
            r1.execute(r2)
        L23:
            return
        L24:
            r0 = move-exception
            goto L44
        L26:
            java.util.List r1 = r3.f4106h     // Catch: java.lang.Throwable -> L24
            r3.f4106h = r0     // Catch: java.lang.Throwable -> L24
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            java.util.Iterator r0 = r1.iterator()
        L2f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3f
            java.lang.Object r2 = r0.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L2f
        L3f:
            r1.clear()
            r0 = r1
            goto L5
        L44:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.x0.h():void");
    }

    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.b(this.f4104f, "realCall");
        return C.toString();
    }
}
