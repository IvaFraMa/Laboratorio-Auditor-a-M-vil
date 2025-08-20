package a4;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import o3.e0;
import s3.h1;
import v3.v1;
import v3.y1;
import x3.j0;
import x3.s1;
import x3.z1;
import y3.n;
import y3.o;
/* loaded from: classes.dex */
public final class i implements Closeable {
    public final e5.g c;

    /* renamed from: d  reason: collision with root package name */
    public final g f194d;

    /* renamed from: e  reason: collision with root package name */
    public final d f195e;

    public i(e5.k kVar) {
        this.c = kVar;
        g gVar = new g(kVar);
        this.f194d = gVar;
        this.f195e = new d(gVar);
    }

    public final void B(n nVar, int i5, byte b6, int i6) {
        short s5 = 0;
        if (i6 != 0) {
            if ((b6 & 8) != 0) {
                s5 = (short) (this.c.M() & 255);
            }
            int r5 = this.c.r() & Integer.MAX_VALUE;
            ArrayList d6 = d(k.b(i5 - 4, b6, s5), s5, b6, i6);
            h1 h1Var = nVar.c;
            if (h1Var.c()) {
                ((Logger) h1Var.f2722b).log((Level) h1Var.c, e0.t(1) + " PUSH_PROMISE: streamId=" + i6 + " promisedStreamId=" + r5 + " headers=" + d6);
            }
            synchronized (nVar.f4334f.f4344k) {
                nVar.f4334f.f4342i.y(i6, a.PROTOCOL_ERROR);
            }
            return;
        }
        k.c("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        throw null;
    }

    public final void O(n nVar, int i5, int i6) {
        a aVar;
        j0 j0Var;
        boolean z5 = true;
        if (i5 == 4) {
            if (i6 != 0) {
                int r5 = this.c.r();
                a[] values = a.values();
                int length = values.length;
                int i7 = 0;
                while (true) {
                    if (i7 < length) {
                        aVar = values[i7];
                        if (aVar.c == r5) {
                            break;
                        }
                        i7++;
                    } else {
                        aVar = null;
                        break;
                    }
                }
                if (aVar != null) {
                    nVar.c.h(1, i6, aVar);
                    y1 a6 = o.y(aVar).a("Rst Stream");
                    v1 v1Var = a6.f3326a;
                    if (v1Var != v1.f3283f && v1Var != v1.f3286i) {
                        z5 = false;
                    }
                    synchronized (nVar.f4334f.f4344k) {
                        try {
                            y3.l lVar = (y3.l) nVar.f4334f.f4347n.get(Integer.valueOf(i6));
                            if (lVar != null) {
                                f4.c cVar = lVar.f4329n.J;
                                f4.b.f1274a.getClass();
                                o oVar = nVar.f4334f;
                                if (aVar == a.REFUSED_STREAM) {
                                    j0Var = j0.f3788d;
                                } else {
                                    j0Var = j0.c;
                                }
                                oVar.k(i6, a6, j0Var, z5, null, null);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
                k.c("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(r5));
                throw null;
            }
            k.c("TYPE_RST_STREAM streamId == 0", new Object[0]);
            throw null;
        }
        k.c("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i5));
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void P(n nVar, int i5, byte b6, int i6) {
        boolean z5;
        int i7;
        int r5;
        if (i6 == 0) {
            if ((b6 & 1) != 0) {
                if (i5 == 0) {
                    nVar.getClass();
                    return;
                } else {
                    k.c("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                    throw null;
                }
            } else if (i5 % 6 == 0) {
                o.d dVar = new o.d();
                int i8 = 0;
                while (true) {
                    short s5 = 4;
                    if (i8 < i5) {
                        short n5 = this.c.n();
                        r5 = this.c.r();
                        switch (n5) {
                            case 1:
                            case 6:
                                s5 = n5;
                                break;
                            case 2:
                                if (r5 != 0 && r5 != 1) {
                                    k.c("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                                    throw null;
                                }
                                s5 = n5;
                                break;
                            case 3:
                                break;
                            case 4:
                                if (r5 >= 0) {
                                    s5 = 7;
                                    break;
                                } else {
                                    k.c("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                    throw null;
                                }
                            case 5:
                                if (r5 < 16384 || r5 > 16777215) {
                                }
                                s5 = n5;
                                break;
                            default:
                                i8 += 6;
                        }
                        dVar.y(s5, r5);
                        i8 += 6;
                    } else {
                        nVar.c.i(1, dVar);
                        synchronized (nVar.f4334f.f4344k) {
                            try {
                                if (dVar.b(4)) {
                                    nVar.f4334f.D = ((int[]) dVar.f2165d)[4];
                                }
                                if (dVar.b(7)) {
                                    z5 = nVar.f4334f.f4343j.b(((int[]) dVar.f2165d)[7]);
                                } else {
                                    z5 = false;
                                }
                                if (nVar.f4333e) {
                                    o oVar = nVar.f4334f;
                                    oVar.f4353u = oVar.f4341h.d(oVar.f4353u);
                                    nVar.f4334f.f4341h.c();
                                    nVar.f4333e = false;
                                }
                                nVar.f4334f.f4342i.g(dVar);
                                if (z5) {
                                    nVar.f4334f.f4343j.d();
                                }
                                nVar.f4334f.v();
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        int i9 = dVar.f2163a;
                        if ((i9 & 2) != 0) {
                            Object obj = dVar.f2165d;
                            if (((int[]) obj)[1] >= 0) {
                                d dVar2 = this.f195e;
                                if ((i9 & 2) != 0) {
                                    i7 = ((int[]) obj)[1];
                                } else {
                                    i7 = -1;
                                }
                                dVar2.c = i7;
                                dVar2.f176d = i7;
                                int i10 = dVar2.f180h;
                                if (i7 < i10) {
                                    if (i7 == 0) {
                                        Arrays.fill(dVar2.f177e, (Object) null);
                                        dVar2.f178f = dVar2.f177e.length - 1;
                                        dVar2.f179g = 0;
                                        dVar2.f180h = 0;
                                        return;
                                    }
                                    dVar2.a(i10 - i7);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                k.c("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(r5));
                throw null;
            } else {
                k.c("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i5));
                throw null;
            }
        }
        k.c("TYPE_SETTINGS streamId != 0", new Object[0]);
        throw null;
    }

    public final boolean a(n nVar) {
        a aVar;
        s1 s1Var;
        y1 y1Var;
        boolean z5 = false;
        try {
            this.c.D(9L);
            int a6 = k.a(this.c);
            if (a6 >= 0 && a6 <= 16384) {
                byte M = (byte) (this.c.M() & 255);
                byte M2 = (byte) (this.c.M() & 255);
                int r5 = this.c.r() & Integer.MAX_VALUE;
                Logger logger = k.f201a;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(h.a(true, r5, a6, M, M2));
                }
                switch (M) {
                    case 0:
                        b(nVar, a6, M2, r5);
                        break;
                    case 1:
                        p(nVar, a6, M2, r5);
                        break;
                    case 2:
                        if (a6 == 5) {
                            if (r5 != 0) {
                                e5.g gVar = this.c;
                                gVar.r();
                                gVar.M();
                                nVar.getClass();
                                break;
                            } else {
                                k.c("TYPE_PRIORITY streamId == 0", new Object[0]);
                                throw null;
                            }
                        } else {
                            k.c("TYPE_PRIORITY length: %d != 5", Integer.valueOf(a6));
                            throw null;
                        }
                    case 3:
                        O(nVar, a6, r5);
                        break;
                    case 4:
                        P(nVar, a6, M2, r5);
                        break;
                    case 5:
                        B(nVar, a6, M2, r5);
                        break;
                    case 6:
                        q(nVar, a6, M2, r5);
                        break;
                    case 7:
                        if (a6 >= 8) {
                            if (r5 == 0) {
                                e5.g gVar2 = this.c;
                                int r6 = gVar2.r();
                                int r7 = gVar2.r();
                                int i5 = a6 - 8;
                                a[] values = a.values();
                                int length = values.length;
                                int i6 = 0;
                                while (true) {
                                    if (i6 < length) {
                                        aVar = values[i6];
                                        if (aVar.c != r7) {
                                            i6++;
                                        }
                                    } else {
                                        aVar = null;
                                    }
                                }
                                if (aVar != null) {
                                    e5.h hVar = e5.h.f1198f;
                                    if (i5 > 0) {
                                        hVar = gVar2.i(i5);
                                    }
                                    nVar.c.f(1, r6, aVar, hVar);
                                    a aVar2 = a.ENHANCE_YOUR_CALM;
                                    o oVar = nVar.f4334f;
                                    if (aVar == aVar2) {
                                        String k5 = hVar.k();
                                        o.T.log(Level.WARNING, String.format("%s: Received GOAWAY with ENHANCE_YOUR_CALM. Debug data: %s", nVar, k5));
                                        if ("too_many_pings".equals(k5)) {
                                            oVar.L.run();
                                        }
                                    }
                                    long j5 = aVar.c;
                                    s1[] s1VarArr = s1.f3999f;
                                    if (j5 < s1VarArr.length && j5 >= 0) {
                                        s1Var = s1VarArr[(int) j5];
                                    } else {
                                        s1Var = null;
                                    }
                                    if (s1Var == null) {
                                        y1Var = y1.c(s1.f3998e.f4001d.f3326a.c).g("Unrecognized HTTP/2 error code: " + j5);
                                    } else {
                                        y1Var = s1Var.f4001d;
                                    }
                                    y1 a7 = y1Var.a("Received Goaway");
                                    if (hVar.b() > 0) {
                                        a7 = a7.a(hVar.k());
                                    }
                                    Map map = o.S;
                                    oVar.u(r6, null, a7);
                                    break;
                                } else {
                                    k.c("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(r7));
                                    throw null;
                                }
                            } else {
                                k.c("TYPE_GOAWAY streamId != 0", new Object[0]);
                                throw null;
                            }
                        } else {
                            k.c("TYPE_GOAWAY length < 8: %s", Integer.valueOf(a6));
                            throw null;
                        }
                        break;
                    case 8:
                        if (a6 == 4) {
                            long r8 = this.c.r() & 2147483647L;
                            int i7 = (r8 > 0L ? 1 : (r8 == 0L ? 0 : -1));
                            if (i7 != 0) {
                                nVar.c.j(1, r5, r8);
                                if (i7 == 0) {
                                    if (r5 == 0) {
                                        o.h(nVar.f4334f, "Received 0 flow control window increment.");
                                        break;
                                    } else {
                                        nVar.f4334f.k(r5, y1.f3323m.g("Received 0 flow control window increment."), j0.c, false, a.PROTOCOL_ERROR, null);
                                        break;
                                    }
                                } else {
                                    synchronized (nVar.f4334f.f4344k) {
                                        try {
                                            if (r5 == 0) {
                                                nVar.f4334f.f4343j.c(null, (int) r8);
                                                break;
                                            } else {
                                                y3.l lVar = (y3.l) nVar.f4334f.f4347n.get(Integer.valueOf(r5));
                                                if (lVar != null) {
                                                    nVar.f4334f.f4343j.c(lVar.f4329n.p(), (int) r8);
                                                } else if (!nVar.f4334f.p(r5)) {
                                                    z5 = true;
                                                }
                                                if (z5) {
                                                    o.h(nVar.f4334f, "Received window_update for unknown stream: " + r5);
                                                    break;
                                                }
                                            }
                                        } finally {
                                        }
                                    }
                                }
                            } else {
                                k.c("windowSizeIncrement was 0", new Object[0]);
                                throw null;
                            }
                        } else {
                            k.c("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(a6));
                            throw null;
                        }
                        break;
                    default:
                        this.c.l(a6);
                        break;
                }
                return true;
            }
            k.c("FRAME_SIZE_ERROR: %s", Integer.valueOf(a6));
            throw null;
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [e5.e, java.lang.Object] */
    public final void b(n nVar, int i5, byte b6, int i6) {
        boolean z5;
        short s5;
        o oVar;
        if ((b6 & 1) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if ((b6 & 32) == 0) {
            if ((b6 & 8) != 0) {
                s5 = (short) (this.c.M() & 255);
            } else {
                s5 = 0;
            }
            int b7 = k.b(i5, b6, s5);
            e5.g gVar = this.c;
            nVar.c.e(1, i6, gVar.F(), b7, z5);
            y3.l o5 = nVar.f4334f.o(i6);
            if (o5 == null) {
                if (nVar.f4334f.p(i6)) {
                    synchronized (nVar.f4334f.f4344k) {
                        nVar.f4334f.f4342i.y(i6, a.STREAM_CLOSED);
                    }
                    gVar.l(b7);
                } else {
                    o.h(nVar.f4334f, "Received data for unknown stream: " + i6);
                    this.c.l(s5);
                    return;
                }
            } else {
                long j5 = b7;
                gVar.D(j5);
                ?? obj = new Object();
                obj.s(gVar.F(), j5);
                f4.c cVar = o5.f4329n.J;
                f4.b.f1274a.getClass();
                synchronized (nVar.f4334f.f4344k) {
                    o5.f4329n.r(i5 - b7, obj, z5);
                }
            }
            o oVar2 = nVar.f4334f;
            int i7 = oVar2.f4351s + i5;
            oVar2.f4351s = i7;
            if (i7 >= oVar2.f4339f * 0.5f) {
                synchronized (oVar2.f4344k) {
                    nVar.f4334f.f4342i.N(oVar.f4351s, 0);
                }
                nVar.f4334f.f4351s = 0;
            }
            this.c.l(s5);
            return;
        }
        k.c("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.c.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ff, code lost:
        throw new java.io.IOException("Invalid dynamic table size update " + r6.f176d);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList d(int r6, short r7, byte r8, int r9) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a4.i.d(int, short, byte, int):java.util.ArrayList");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, v3.j1] */
    public final void p(n nVar, int i5, byte b6, int i6) {
        boolean z5;
        short s5;
        String str;
        y1 y1Var = null;
        boolean z6 = false;
        if (i6 != 0) {
            if ((b6 & 1) != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((b6 & 8) != 0) {
                s5 = (short) (this.c.M() & 255);
            } else {
                s5 = 0;
            }
            if ((b6 & 32) != 0) {
                e5.g gVar = this.c;
                gVar.r();
                gVar.M();
                nVar.getClass();
                i5 -= 5;
            }
            ArrayList d6 = d(k.b(i5, b6, s5), s5, b6, i6);
            h1 h1Var = nVar.c;
            if (h1Var.c()) {
                ((Logger) h1Var.f2722b).log((Level) h1Var.c, e0.t(1) + " HEADERS: streamId=" + i6 + " headers=" + d6 + " endStream=" + z5);
            }
            if (nVar.f4334f.M != Integer.MAX_VALUE) {
                long j5 = 0;
                for (int i7 = 0; i7 < d6.size(); i7++) {
                    c cVar = (c) d6.get(i7);
                    j5 += cVar.f173b.b() + cVar.f172a.b() + 32;
                }
                int min = (int) Math.min(j5, 2147483647L);
                int i8 = nVar.f4334f.M;
                if (min > i8) {
                    y1 y1Var2 = y1.f3321k;
                    Locale locale = Locale.US;
                    Object[] objArr = new Object[3];
                    if (z5) {
                        str = "trailer";
                    } else {
                        str = "header";
                    }
                    objArr[0] = str;
                    objArr[1] = Integer.valueOf(i8);
                    objArr[2] = Integer.valueOf(min);
                    y1Var = y1Var2.g(String.format(locale, "Response %s metadata larger than %d: %d", objArr));
                }
            }
            synchronized (nVar.f4334f.f4344k) {
                try {
                    y3.l lVar = (y3.l) nVar.f4334f.f4347n.get(Integer.valueOf(i6));
                    if (lVar == null) {
                        if (nVar.f4334f.p(i6)) {
                            nVar.f4334f.f4342i.y(i6, a.STREAM_CLOSED);
                        } else {
                            z6 = true;
                        }
                    } else if (y1Var == null) {
                        f4.c cVar2 = lVar.f4329n.J;
                        f4.b.f1274a.getClass();
                        lVar.f4329n.s(d6, z5);
                    } else {
                        if (!z5) {
                            nVar.f4334f.f4342i.y(i6, a.CANCEL);
                        }
                        lVar.f4329n.i(new Object(), y1Var, false);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z6) {
                o.h(nVar.f4334f, "Received header for unknown stream: " + i6);
                return;
            }
            return;
        }
        k.c("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        throw null;
    }

    public final void q(n nVar, int i5, byte b6, int i6) {
        boolean z5;
        z1 z1Var = null;
        if (i5 == 8) {
            if (i6 == 0) {
                int r5 = this.c.r();
                int r6 = this.c.r();
                if ((b6 & 1) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                long j5 = (r5 << 32) | (r6 & 4294967295L);
                nVar.c.g(1, j5);
                if (!z5) {
                    synchronized (nVar.f4334f.f4344k) {
                        nVar.f4334f.f4342i.x(r5, r6, true);
                    }
                    return;
                }
                synchronized (nVar.f4334f.f4344k) {
                    try {
                        o oVar = nVar.f4334f;
                        z1 z1Var2 = oVar.f4356x;
                        if (z1Var2 != null) {
                            long j6 = z1Var2.f4144a;
                            if (j6 == j5) {
                                oVar.f4356x = null;
                                z1Var = z1Var2;
                            } else {
                                o.T.log(Level.WARNING, String.format(Locale.US, "Received unexpected ping ack. Expecting %d, got %d", Long.valueOf(j6), Long.valueOf(j5)));
                            }
                        } else {
                            o.T.warning("Received unexpected ping ack. No ping outstanding");
                        }
                    } finally {
                    }
                }
                if (z1Var != null) {
                    z1Var.b();
                    return;
                }
                return;
            }
            k.c("TYPE_PING streamId != 0", new Object[0]);
            throw null;
        }
        k.c("TYPE_PING length != 8: %s", Integer.valueOf(i5));
        throw null;
    }
}
