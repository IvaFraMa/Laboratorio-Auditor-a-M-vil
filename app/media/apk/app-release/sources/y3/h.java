package y3;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import m2.d0;
import x3.c6;
import x3.d6;
import x3.k2;
import x3.m0;
import x3.n0;
import x3.p0;
import x3.r4;
/* loaded from: classes.dex */
public final class h implements n0 {
    public final d6 c;

    /* renamed from: d  reason: collision with root package name */
    public final Executor f4290d;

    /* renamed from: e  reason: collision with root package name */
    public final d6 f4291e;

    /* renamed from: f  reason: collision with root package name */
    public final ScheduledExecutorService f4292f;

    /* renamed from: g  reason: collision with root package name */
    public final r4 f4293g;

    /* renamed from: i  reason: collision with root package name */
    public final SSLSocketFactory f4295i;

    /* renamed from: k  reason: collision with root package name */
    public final z3.b f4297k;

    /* renamed from: l  reason: collision with root package name */
    public final int f4298l;

    /* renamed from: m  reason: collision with root package name */
    public final boolean f4299m;

    /* renamed from: n  reason: collision with root package name */
    public final x3.p f4300n;

    /* renamed from: o  reason: collision with root package name */
    public final long f4301o;
    public final int p;

    /* renamed from: r  reason: collision with root package name */
    public final int f4303r;

    /* renamed from: t  reason: collision with root package name */
    public boolean f4305t;

    /* renamed from: h  reason: collision with root package name */
    public final SocketFactory f4294h = null;

    /* renamed from: j  reason: collision with root package name */
    public final HostnameVerifier f4296j = null;

    /* renamed from: q  reason: collision with root package name */
    public final boolean f4302q = false;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f4304s = false;

    public h(d6 d6Var, d6 d6Var2, SSLSocketFactory sSLSocketFactory, z3.b bVar, int i5, boolean z5, long j5, long j6, int i6, int i7, r4 r4Var) {
        this.c = d6Var;
        this.f4290d = (Executor) c6.a(d6Var.f3667a);
        this.f4291e = d6Var2;
        this.f4292f = (ScheduledExecutorService) c6.a(d6Var2.f3667a);
        this.f4295i = sSLSocketFactory;
        this.f4297k = bVar;
        this.f4298l = i5;
        this.f4299m = z5;
        this.f4300n = new x3.p(j5);
        this.f4301o = j6;
        this.p = i6;
        this.f4303r = i7;
        d0.j(r4Var, "transportTracerFactory");
        this.f4293g = r4Var;
    }

    @Override // x3.n0
    public final Collection K() {
        return Collections.singleton(InetSocketAddress.class);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f4305t) {
            return;
        }
        this.f4305t = true;
        c6.b(this.c.f3667a, this.f4290d);
        c6.b(this.f4291e.f3667a, this.f4292f);
    }

    @Override // x3.n0
    public final ScheduledExecutorService m() {
        return this.f4292f;
    }

    @Override // x3.n0
    public final p0 w(SocketAddress socketAddress, m0 m0Var, k2 k2Var) {
        if (!this.f4305t) {
            x3.p pVar = this.f4300n;
            long j5 = pVar.f3947b.get();
            o oVar = new o(this, (InetSocketAddress) socketAddress, m0Var.f3866a, m0Var.c, m0Var.f3867b, m0Var.f3868d, new q.o(this, 12, new x3.o(pVar, j5)));
            if (this.f4299m) {
                oVar.H = true;
                oVar.I = j5;
                oVar.J = this.f4301o;
                oVar.K = this.f4302q;
            }
            return oVar;
        }
        throw new IllegalStateException("The transport factory is closed.");
    }
}
