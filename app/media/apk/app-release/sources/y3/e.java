package y3;

import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import m2.d0;
import o3.e0;
import s3.h1;
/* loaded from: classes.dex */
public final class e implements a4.b {

    /* renamed from: f  reason: collision with root package name */
    public static final Logger f4281f = Logger.getLogger(o.class.getName());
    public final d c;

    /* renamed from: d  reason: collision with root package name */
    public final a4.b f4282d;

    /* renamed from: e  reason: collision with root package name */
    public final h1 f4283e = new h1(Level.FINE);

    public e(d dVar, b bVar) {
        d0.j(dVar, "transportExceptionHandler");
        this.c = dVar;
        this.f4282d = bVar;
    }

    @Override // a4.b
    public final void C(o.d dVar) {
        this.f4283e.i(2, dVar);
        try {
            this.f4282d.C(dVar);
        } catch (IOException e6) {
            ((o) this.c).r(e6);
        }
    }

    @Override // a4.b
    public final void H() {
        try {
            this.f4282d.H();
        } catch (IOException e6) {
            ((o) this.c).r(e6);
        }
    }

    @Override // a4.b
    public final void I(boolean z5, int i5, e5.e eVar, int i6) {
        h1 h1Var = this.f4283e;
        eVar.getClass();
        h1Var.e(2, i5, eVar, i6, z5);
        try {
            this.f4282d.I(z5, i5, eVar, i6);
        } catch (IOException e6) {
            ((o) this.c).r(e6);
        }
    }

    @Override // a4.b
    public final void J(a4.a aVar, byte[] bArr) {
        a4.b bVar = this.f4282d;
        this.f4283e.f(2, 0, aVar, e5.h.f(bArr));
        try {
            bVar.J(aVar, bArr);
            bVar.flush();
        } catch (IOException e6) {
            ((o) this.c).r(e6);
        }
    }

    @Override // a4.b
    public final void N(long j5, int i5) {
        this.f4283e.j(2, i5, j5);
        try {
            this.f4282d.N(j5, i5);
        } catch (IOException e6) {
            ((o) this.c).r(e6);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Level level;
        try {
            this.f4282d.close();
        } catch (IOException e6) {
            if (e6.getClass().equals(IOException.class)) {
                level = Level.FINE;
            } else {
                level = Level.INFO;
            }
            f4281f.log(level, "Failed closing connection", (Throwable) e6);
        }
    }

    @Override // a4.b
    public final void e(boolean z5, int i5, List list) {
        try {
            this.f4282d.e(z5, i5, list);
        } catch (IOException e6) {
            ((o) this.c).r(e6);
        }
    }

    @Override // a4.b
    public final void flush() {
        try {
            this.f4282d.flush();
        } catch (IOException e6) {
            ((o) this.c).r(e6);
        }
    }

    @Override // a4.b
    public final void g(o.d dVar) {
        h1 h1Var = this.f4283e;
        if (h1Var.c()) {
            ((Logger) h1Var.f2722b).log((Level) h1Var.c, e0.t(2).concat(" SETTINGS: ack=true"));
        }
        try {
            this.f4282d.g(dVar);
        } catch (IOException e6) {
            ((o) this.c).r(e6);
        }
    }

    @Override // a4.b
    public final void x(int i5, int i6, boolean z5) {
        h1 h1Var = this.f4283e;
        if (z5) {
            long j5 = (4294967295L & i6) | (i5 << 32);
            if (h1Var.c()) {
                ((Logger) h1Var.f2722b).log((Level) h1Var.c, e0.t(2) + " PING: ack=true bytes=" + j5);
            }
        } else {
            h1Var.g(2, (4294967295L & i6) | (i5 << 32));
        }
        try {
            this.f4282d.x(i5, i6, z5);
        } catch (IOException e6) {
            ((o) this.c).r(e6);
        }
    }

    @Override // a4.b
    public final void y(int i5, a4.a aVar) {
        this.f4283e.h(2, i5, aVar);
        try {
            this.f4282d.y(i5, aVar);
        } catch (IOException e6) {
            ((o) this.c).r(e6);
        }
    }

    @Override // a4.b
    public final int z() {
        return this.f4282d.z();
    }
}
