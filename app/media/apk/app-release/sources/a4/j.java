package a4;

import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class j implements b {
    public final e5.f c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f196d = true;

    /* renamed from: e  reason: collision with root package name */
    public final e5.e f197e;

    /* renamed from: f  reason: collision with root package name */
    public final e f198f;

    /* renamed from: g  reason: collision with root package name */
    public int f199g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f200h;

    /* JADX WARN: Type inference failed for: r2v2, types: [e5.e, java.lang.Object] */
    public j(e5.j jVar) {
        this.c = jVar;
        ?? obj = new Object();
        this.f197e = obj;
        this.f198f = new e(obj);
        this.f199g = 16384;
    }

    @Override // a4.b
    public final synchronized void C(o.d dVar) {
        int i5;
        try {
            if (!this.f200h) {
                a(0, Integer.bitCount(dVar.f2163a) * 6, (byte) 4, (byte) 0);
                for (int i6 = 0; i6 < 10; i6++) {
                    if (dVar.b(i6)) {
                        if (i6 == 4) {
                            i5 = 3;
                        } else if (i6 == 7) {
                            i5 = 4;
                        } else {
                            i5 = i6;
                        }
                        this.c.o(i5);
                        this.c.t(((int[]) dVar.f2165d)[i6]);
                    }
                }
                this.c.flush();
            } else {
                throw new IOException("closed");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // a4.b
    public final synchronized void H() {
        try {
            if (!this.f200h) {
                if (!this.f196d) {
                    return;
                }
                Logger logger = k.f201a;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(String.format(">> CONNECTION %s", k.f202b.c()));
                }
                this.c.c(k.f202b.j());
                this.c.flush();
                return;
            }
            throw new IOException("closed");
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // a4.b
    public final synchronized void I(boolean z5, int i5, e5.e eVar, int i6) {
        byte b6;
        if (!this.f200h) {
            if (z5) {
                b6 = (byte) 1;
            } else {
                b6 = 0;
            }
            a(i5, i6, (byte) 0, b6);
            if (i6 > 0) {
                this.c.s(eVar, i6);
            }
        } else {
            throw new IOException("closed");
        }
    }

    @Override // a4.b
    public final synchronized void J(a aVar, byte[] bArr) {
        try {
            if (!this.f200h) {
                if (aVar.c != -1) {
                    a(0, bArr.length + 8, (byte) 7, (byte) 0);
                    this.c.t(0);
                    this.c.t(aVar.c);
                    if (bArr.length > 0) {
                        this.c.c(bArr);
                    }
                    this.c.flush();
                } else {
                    throw new IllegalArgumentException(String.format(Locale.US, "errorCode.httpCode == -1", new Object[0]));
                }
            } else {
                throw new IOException("closed");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // a4.b
    public final synchronized void N(long j5, int i5) {
        if (!this.f200h) {
            if (j5 != 0 && j5 <= 2147483647L) {
                a(i5, 4, (byte) 8, (byte) 0);
                this.c.t((int) j5);
                this.c.flush();
            } else {
                throw new IllegalArgumentException(String.format(Locale.US, "windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j5)));
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final void a(int i5, int i6, byte b6, byte b7) {
        Logger logger = k.f201a;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(h.a(false, i5, i6, b6, b7));
        }
        int i7 = this.f199g;
        if (i6 <= i7) {
            if ((Integer.MIN_VALUE & i5) == 0) {
                e5.f fVar = this.c;
                fVar.G((i6 >>> 16) & 255);
                fVar.G((i6 >>> 8) & 255);
                fVar.G(i6 & 255);
                fVar.G(b6 & 255);
                fVar.G(b7 & 255);
                fVar.t(i5 & Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException(String.format(Locale.US, "reserved bit set: %s", Integer.valueOf(i5)));
        }
        throw new IllegalArgumentException(String.format(Locale.US, "FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i7), Integer.valueOf(i6)));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(int r18, java.util.List r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a4.j.b(int, java.util.List, boolean):void");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f200h = true;
        this.c.close();
    }

    @Override // a4.b
    public final synchronized void e(boolean z5, int i5, List list) {
        if (this.f200h) {
            throw new IOException("closed");
        }
        b(i5, list, z5);
    }

    @Override // a4.b
    public final synchronized void flush() {
        if (this.f200h) {
            throw new IOException("closed");
        }
        this.c.flush();
    }

    @Override // a4.b
    public final synchronized void g(o.d dVar) {
        if (!this.f200h) {
            int i5 = this.f199g;
            if ((dVar.f2163a & 32) != 0) {
                i5 = ((int[]) dVar.f2165d)[5];
            }
            this.f199g = i5;
            a(0, 0, (byte) 4, (byte) 1);
            this.c.flush();
        } else {
            throw new IOException("closed");
        }
    }

    @Override // a4.b
    public final synchronized void x(int i5, int i6, boolean z5) {
        if (this.f200h) {
            throw new IOException("closed");
        }
        a(0, 8, (byte) 6, z5 ? (byte) 1 : (byte) 0);
        this.c.t(i5);
        this.c.t(i6);
        this.c.flush();
    }

    @Override // a4.b
    public final synchronized void y(int i5, a aVar) {
        if (this.f200h) {
            throw new IOException("closed");
        }
        if (aVar.c == -1) {
            throw new IllegalArgumentException();
        }
        a(i5, 4, (byte) 3, (byte) 0);
        this.c.t(aVar.c);
        this.c.flush();
    }

    @Override // a4.b
    public final int z() {
        return this.f199g;
    }
}
