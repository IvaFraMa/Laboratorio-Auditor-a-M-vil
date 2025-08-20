package e5;

import java.io.EOFException;
import java.nio.ByteBuffer;
/* loaded from: classes.dex */
public final class k implements g {
    public final q c;

    /* renamed from: d  reason: collision with root package name */
    public final e f1204d = new Object();

    /* renamed from: e  reason: collision with root package name */
    public boolean f1205e;

    /* JADX WARN: Type inference failed for: r1v1, types: [e5.e, java.lang.Object] */
    public k(q qVar) {
        this.c = qVar;
    }

    @Override // e5.g
    public final void D(long j5) {
        e eVar;
        if (j5 >= 0) {
            if (!this.f1205e) {
                do {
                    eVar = this.f1204d;
                    if (eVar.f1197d >= j5) {
                        return;
                    }
                } while (this.c.v(eVar, 8192L) != -1);
                throw new EOFException();
            }
            throw new IllegalStateException("closed".toString());
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j5).toString());
    }

    @Override // e5.g
    public final e F() {
        return this.f1204d;
    }

    @Override // e5.g
    public final byte M() {
        D(1L);
        return this.f1204d.M();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (!this.f1205e) {
            this.f1205e = true;
            this.c.close();
            e eVar = this.f1204d;
            eVar.l(eVar.f1197d);
        }
    }

    @Override // e5.g
    public final h i(long j5) {
        D(j5);
        return this.f1204d.i(j5);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f1205e;
    }

    @Override // e5.g
    public final void l(long j5) {
        if (!this.f1205e) {
            while (j5 > 0) {
                e eVar = this.f1204d;
                if (eVar.f1197d == 0 && this.c.v(eVar, 8192L) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j5, eVar.f1197d);
                eVar.l(min);
                j5 -= min;
            }
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // e5.g
    public final short n() {
        D(2L);
        return this.f1204d.n();
    }

    @Override // e5.g
    public final int r() {
        D(4L);
        return this.f1204d.r();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        h4.i.g(byteBuffer, "sink");
        e eVar = this.f1204d;
        if (eVar.f1197d == 0 && this.c.v(eVar, 8192L) == -1) {
            return -1;
        }
        return eVar.read(byteBuffer);
    }

    public final String toString() {
        return "buffer(" + this.c + ')';
    }

    @Override // e5.q
    public final long v(e eVar, long j5) {
        h4.i.g(eVar, "sink");
        if (j5 >= 0) {
            if (!this.f1205e) {
                e eVar2 = this.f1204d;
                if (eVar2.f1197d == 0 && this.c.v(eVar2, 8192L) == -1) {
                    return -1L;
                }
                return eVar2.v(eVar, Math.min(j5, eVar2.f1197d));
            }
            throw new IllegalStateException("closed".toString());
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j5).toString());
    }
}
