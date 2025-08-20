package x3;

import java.nio.charset.Charset;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class h0 extends v3.g {

    /* renamed from: t  reason: collision with root package name */
    public static final Logger f3727t = Logger.getLogger(h0.class.getName());

    /* renamed from: u  reason: collision with root package name */
    public static final byte[] f3728u = "gzip".getBytes(Charset.forName("US-ASCII"));

    /* renamed from: v  reason: collision with root package name */
    public static final double f3729v = TimeUnit.SECONDS.toNanos(1) * 1.0d;

    /* renamed from: a  reason: collision with root package name */
    public final v3.n1 f3730a;

    /* renamed from: b  reason: collision with root package name */
    public final f4.c f3731b;
    public final Executor c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f3732d;

    /* renamed from: e  reason: collision with root package name */
    public final z f3733e;

    /* renamed from: f  reason: collision with root package name */
    public final v3.x f3734f;

    /* renamed from: g  reason: collision with root package name */
    public volatile ScheduledFuture f3735g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f3736h;

    /* renamed from: i  reason: collision with root package name */
    public v3.e f3737i;

    /* renamed from: j  reason: collision with root package name */
    public i0 f3738j;

    /* renamed from: k  reason: collision with root package name */
    public volatile boolean f3739k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f3740l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f3741m;

    /* renamed from: n  reason: collision with root package name */
    public final r0 f3742n;
    public final ScheduledExecutorService p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f3744q;

    /* renamed from: o  reason: collision with root package name */
    public final w f3743o = new w(this);

    /* renamed from: r  reason: collision with root package name */
    public v3.a0 f3745r = v3.a0.f3147d;

    /* renamed from: s  reason: collision with root package name */
    public v3.s f3746s = v3.s.f3264b;

    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.concurrent.Executor, java.lang.Object] */
    public h0(v3.n1 n1Var, Executor executor, v3.e eVar, r0 r0Var, ScheduledExecutorService scheduledExecutorService, z zVar) {
        this.f3730a = n1Var;
        String str = n1Var.f3234b;
        System.identityHashCode(this);
        f4.a aVar = f4.b.f1274a;
        aVar.getClass();
        this.f3731b = f4.a.f1272a;
        boolean z5 = true;
        if (executor == k1.a.c) {
            this.c = new Object();
            this.f3732d = true;
        } else {
            this.c = new x5(executor);
            this.f3732d = false;
        }
        this.f3733e = zVar;
        this.f3734f = v3.x.b();
        v3.m1 m1Var = v3.m1.c;
        v3.m1 m1Var2 = n1Var.f3233a;
        if (m1Var2 != m1Var && m1Var2 != v3.m1.f3226d) {
            z5 = false;
        }
        this.f3736h = z5;
        this.f3737i = eVar;
        this.f3742n = r0Var;
        this.p = scheduledExecutorService;
        aVar.getClass();
    }

    @Override // v3.g
    public final void a(String str, Throwable th) {
        f4.b.d();
        try {
            f4.b.a();
            f(str, th);
            f4.b.f1274a.getClass();
        } catch (Throwable th2) {
            try {
                f4.b.f1274a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // v3.g
    public final void b() {
        boolean z5;
        f4.b.d();
        try {
            f4.b.a();
            if (this.f3738j != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            m2.d0.n("Not started", z5);
            m2.d0.n("call was cancelled", !this.f3740l);
            m2.d0.n("call already half-closed", !this.f3741m);
            this.f3741m = true;
            this.f3738j.m();
            f4.b.f1274a.getClass();
        } catch (Throwable th) {
            try {
                f4.b.f1274a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // v3.g
    public final void c(int i5) {
        boolean z5;
        f4.b.d();
        try {
            f4.b.a();
            boolean z6 = false;
            if (this.f3738j != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            m2.d0.n("Not started", z5);
            if (i5 >= 0) {
                z6 = true;
            }
            m2.d0.d("Number requested must be non-negative", z6);
            this.f3738j.a(i5);
            f4.b.f1274a.getClass();
        } catch (Throwable th) {
            try {
                f4.b.f1274a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // v3.g
    public final void d(Object obj) {
        f4.b.d();
        try {
            f4.b.a();
            h(obj);
            f4.b.f1274a.getClass();
        } catch (Throwable th) {
            try {
                f4.b.f1274a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // v3.g
    public final void e(v3.f fVar, v3.j1 j1Var) {
        f4.b.d();
        try {
            f4.b.a();
            i(fVar, j1Var);
            f4.b.f1274a.getClass();
        } catch (Throwable th) {
            try {
                f4.b.f1274a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void f(String str, Throwable th) {
        if (str == null && th == null) {
            th = new CancellationException("Cancelled without a message or cause");
            f3727t.log(Level.WARNING, "Cancelling without a message or cause is suboptimal", th);
        }
        if (this.f3740l) {
            return;
        }
        this.f3740l = true;
        try {
            if (this.f3738j != null) {
                v3.y1 y1Var = v3.y1.f3316f;
                if (str == null) {
                    str = "Call cancelled without message";
                }
                v3.y1 g5 = y1Var.g(str);
                if (th != null) {
                    g5 = g5.f(th);
                }
                this.f3738j.f(g5);
            }
            g();
        } catch (Throwable th2) {
            g();
            throw th2;
        }
    }

    public final void g() {
        this.f3734f.getClass();
        ScheduledFuture scheduledFuture = this.f3735g;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
    }

    public final void h(Object obj) {
        m2.d0.n("Not started", this.f3738j != null);
        m2.d0.n("call was cancelled", !this.f3740l);
        m2.d0.n("call was half-closed", !this.f3741m);
        try {
            i0 i0Var = this.f3738j;
            if (i0Var instanceof a3) {
                ((a3) i0Var).y(obj);
            } else {
                i0Var.g(this.f3730a.d(obj));
            }
            if (this.f3736h) {
                return;
            }
            this.f3738j.flush();
        } catch (Error e6) {
            this.f3738j.f(v3.y1.f3316f.g("Client sendMessage() failed with Error"));
            throw e6;
        } catch (RuntimeException e7) {
            this.f3738j.f(v3.y1.f3316f.f(e7).g("Failed to stream message"));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0062, code lost:
        if ((r12.f3312d - r8.f3312d) < 0) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, v3.j1] */
    /* JADX WARN: Type inference failed for: r2v14, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r8v9, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r9v6, types: [v3.o] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(v3.f r17, v3.j1 r18) {
        /*
            Method dump skipped, instructions count: 884
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.h0.i(v3.f, v3.j1):void");
    }

    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.b(this.f3730a, "method");
        return C.toString();
    }
}
