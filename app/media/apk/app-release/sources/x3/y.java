package x3;

import java.net.SocketAddress;
import java.util.Collection;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
/* loaded from: classes.dex */
public final class y implements n0 {
    public final n0 c;

    /* renamed from: d  reason: collision with root package name */
    public final v3.f f4121d = null;

    /* renamed from: e  reason: collision with root package name */
    public final Executor f4122e;

    public y(y3.h hVar, d3 d3Var) {
        this.c = hVar;
        this.f4122e = d3Var;
    }

    @Override // x3.n0
    public final Collection K() {
        return this.c.K();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.c.close();
    }

    @Override // x3.n0
    public final ScheduledExecutorService m() {
        return this.c.m();
    }

    @Override // x3.n0
    public final p0 w(SocketAddress socketAddress, m0 m0Var, k2 k2Var) {
        return new x(this, this.c.w(socketAddress, m0Var, k2Var), m0Var.f3866a);
    }
}
