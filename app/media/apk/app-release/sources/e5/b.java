package e5;

import java.io.IOException;
import java.io.OutputStream;
import m2.d0;
/* loaded from: classes.dex */
public final class b implements o {
    public final /* synthetic */ int c = 0;

    /* renamed from: d  reason: collision with root package name */
    public final Object f1187d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f1188e;

    public b(p pVar, b bVar) {
        this.f1187d = pVar;
        this.f1188e = bVar;
    }

    @Override // e5.o, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i5 = this.c;
        Object obj = this.f1187d;
        switch (i5) {
            case 0:
                d dVar = (d) obj;
                o oVar = (o) this.f1188e;
                dVar.getClass();
                try {
                    oVar.close();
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
                ((OutputStream) obj).close();
                return;
        }
    }

    @Override // e5.o, java.io.Flushable
    public final void flush() {
        int i5 = this.c;
        Object obj = this.f1187d;
        switch (i5) {
            case 0:
                d dVar = (d) obj;
                o oVar = (o) this.f1188e;
                dVar.getClass();
                try {
                    oVar.flush();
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
                ((OutputStream) obj).flush();
                return;
        }
    }

    @Override // e5.o
    public final void s(e eVar, long j5) {
        int i5 = this.c;
        Object obj = this.f1187d;
        Object obj2 = this.f1188e;
        switch (i5) {
            case 0:
                h4.i.g(eVar, "source");
                h4.i.h(eVar.f1197d, 0L, j5);
                while (j5 > 0) {
                    l lVar = eVar.c;
                    h4.i.d(lVar);
                    long j6 = 0;
                    while (true) {
                        if (j6 < 65536) {
                            j6 += lVar.c - lVar.f1207b;
                            if (j6 >= j5) {
                                j6 = j5;
                            } else {
                                lVar = lVar.f1210f;
                                h4.i.d(lVar);
                            }
                        }
                    }
                    d dVar = (d) obj;
                    o oVar = (o) obj2;
                    dVar.getClass();
                    try {
                        oVar.s(eVar, j6);
                        if (!dVar.F()) {
                            j5 -= j6;
                        } else {
                            throw dVar.G(null);
                        }
                    } catch (IOException e6) {
                        if (!dVar.F()) {
                            throw e6;
                        }
                        throw dVar.G(e6);
                    } finally {
                        dVar.F();
                    }
                }
                return;
            default:
                h4.i.g(eVar, "source");
                h4.i.h(eVar.f1197d, 0L, j5);
                while (j5 > 0) {
                    ((d0) obj2).B();
                    l lVar2 = eVar.c;
                    h4.i.d(lVar2);
                    int min = (int) Math.min(j5, lVar2.c - lVar2.f1207b);
                    ((OutputStream) obj).write(lVar2.f1206a, lVar2.f1207b, min);
                    int i6 = lVar2.f1207b + min;
                    lVar2.f1207b = i6;
                    long j7 = min;
                    j5 -= j7;
                    eVar.f1197d -= j7;
                    if (i6 == lVar2.c) {
                        eVar.c = lVar2.a();
                        m.a(lVar2);
                    }
                }
                return;
        }
    }

    public final String toString() {
        switch (this.c) {
            case 0:
                return "AsyncTimeout.sink(" + ((o) this.f1188e) + ')';
            default:
                return "sink(" + ((OutputStream) this.f1187d) + ')';
        }
    }

    public b(OutputStream outputStream, p pVar) {
        this.f1187d = outputStream;
        this.f1188e = pVar;
    }
}
