package a4;

import e5.q;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class g implements q {
    public final e5.g c;

    /* renamed from: d  reason: collision with root package name */
    public int f187d;

    /* renamed from: e  reason: collision with root package name */
    public byte f188e;

    /* renamed from: f  reason: collision with root package name */
    public int f189f;

    /* renamed from: g  reason: collision with root package name */
    public int f190g;

    /* renamed from: h  reason: collision with root package name */
    public short f191h;

    public g(e5.k kVar) {
        this.c = kVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // e5.q
    public final long v(e5.e eVar, long j5) {
        int i5;
        int r5;
        do {
            int i6 = this.f190g;
            e5.g gVar = this.c;
            if (i6 == 0) {
                gVar.l(this.f191h);
                this.f191h = (short) 0;
                if ((this.f188e & 4) != 0) {
                    return -1L;
                }
                i5 = this.f189f;
                int a6 = k.a(gVar);
                this.f190g = a6;
                this.f187d = a6;
                byte M = (byte) (gVar.M() & 255);
                this.f188e = (byte) (gVar.M() & 255);
                Logger logger = k.f201a;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(h.a(true, this.f189f, this.f187d, M, this.f188e));
                }
                r5 = gVar.r() & Integer.MAX_VALUE;
                this.f189f = r5;
                if (M != 9) {
                    k.c("%s != TYPE_CONTINUATION", Byte.valueOf(M));
                    throw null;
                }
            } else {
                long v5 = gVar.v(eVar, Math.min(j5, i6));
                if (v5 == -1) {
                    return -1L;
                }
                this.f190g -= (int) v5;
                return v5;
            }
        } while (r5 == i5);
        k.c("TYPE_CONTINUATION streamId changed", new Object[0]);
        throw null;
    }
}
