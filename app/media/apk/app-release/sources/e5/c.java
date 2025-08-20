package e5;

import java.io.IOException;
import java.io.InputStream;
import m2.d0;
/* loaded from: classes.dex */
public final class c implements q {
    public final /* synthetic */ int c = 0;

    /* renamed from: d  reason: collision with root package name */
    public final Object f1189d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f1190e;

    public c(p pVar, c cVar) {
        this.f1189d = pVar;
        this.f1190e = cVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i5 = this.c;
        Object obj = this.f1189d;
        switch (i5) {
            case 0:
                d dVar = (d) obj;
                q qVar = (q) this.f1190e;
                dVar.getClass();
                try {
                    qVar.close();
                    if (!dVar.F()) {
                        return;
                    }
                    throw dVar.G(null);
                } catch (IOException e6) {
                    if (!dVar.F()) {
                        throw e6;
                    }
                    throw dVar.G(e6);
                } finally {
                    dVar.F();
                }
            default:
                ((InputStream) obj).close();
                return;
        }
    }

    public final String toString() {
        switch (this.c) {
            case 0:
                return "AsyncTimeout.source(" + ((q) this.f1190e) + ')';
            default:
                return "source(" + ((InputStream) this.f1189d) + ')';
        }
    }

    @Override // e5.q
    public final long v(e eVar, long j5) {
        int i5 = this.c;
        Object obj = this.f1189d;
        Object obj2 = this.f1190e;
        switch (i5) {
            case 0:
                h4.i.g(eVar, "sink");
                d dVar = (d) obj;
                q qVar = (q) obj2;
                dVar.getClass();
                try {
                    long v5 = qVar.v(eVar, j5);
                    if (!dVar.F()) {
                        return v5;
                    }
                    throw dVar.G(null);
                } catch (IOException e6) {
                    if (!dVar.F()) {
                        throw e6;
                    }
                    throw dVar.G(e6);
                } finally {
                    dVar.F();
                }
            default:
                h4.i.g(eVar, "sink");
                int i6 = (j5 > 0L ? 1 : (j5 == 0L ? 0 : -1));
                if (i6 == 0) {
                    return 0L;
                }
                if (i6 >= 0) {
                    try {
                        ((d0) obj2).B();
                        l P = eVar.P(1);
                        int read = ((InputStream) obj).read(P.f1206a, P.c, (int) Math.min(j5, 8192 - P.c));
                        if (read == -1) {
                            if (P.f1207b == P.c) {
                                eVar.c = P.a();
                                m.a(P);
                            }
                            return -1L;
                        }
                        P.c += read;
                        long j6 = read;
                        eVar.f1197d += j6;
                        return j6;
                    } catch (AssertionError e7) {
                        if (t0.a.E(e7)) {
                            throw new IOException(e7);
                        }
                        throw e7;
                    }
                }
                throw new IllegalArgumentException(("byteCount < 0: " + j5).toString());
        }
    }

    public c(InputStream inputStream, p pVar) {
        this.f1189d = inputStream;
        this.f1190e = pVar;
    }
}
