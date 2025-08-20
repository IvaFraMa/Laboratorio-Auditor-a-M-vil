package e5;

import java.nio.ByteBuffer;
/* loaded from: classes.dex */
public final class j implements f {
    public final o c;

    /* renamed from: d  reason: collision with root package name */
    public final e f1202d = new Object();

    /* renamed from: e  reason: collision with root package name */
    public boolean f1203e;

    /* JADX WARN: Type inference failed for: r1v1, types: [e5.e, java.lang.Object] */
    public j(o oVar) {
        this.c = oVar;
    }

    @Override // e5.f
    public final f G(int i5) {
        if (!this.f1203e) {
            this.f1202d.R(i5);
            a();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    public final void a() {
        if (!(!this.f1203e)) {
            throw new IllegalStateException("closed".toString());
        }
        e eVar = this.f1202d;
        long a6 = eVar.a();
        if (a6 > 0) {
            this.c.s(eVar, a6);
        }
    }

    public final f b(String str) {
        h4.i.g(str, "string");
        if (!this.f1203e) {
            this.f1202d.V(str);
            a();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // e5.f
    public final f c(byte[] bArr) {
        h4.i.g(bArr, "source");
        if (!this.f1203e) {
            e eVar = this.f1202d;
            eVar.getClass();
            eVar.Q(bArr, 0, bArr.length);
            a();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // e5.o, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        o oVar = this.c;
        if (!this.f1203e) {
            try {
                e eVar = this.f1202d;
                long j5 = eVar.f1197d;
                if (j5 > 0) {
                    oVar.s(eVar, j5);
                }
                th = null;
            } catch (Throwable th) {
                th = th;
            }
            try {
                oVar.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                }
            }
            this.f1203e = true;
            if (th != null) {
                throw th;
            }
        }
    }

    @Override // e5.f, e5.o, java.io.Flushable
    public final void flush() {
        if (!this.f1203e) {
            e eVar = this.f1202d;
            long j5 = eVar.f1197d;
            o oVar = this.c;
            if (j5 > 0) {
                oVar.s(eVar, j5);
            }
            oVar.flush();
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f1203e;
    }

    @Override // e5.f
    public final f o(int i5) {
        if (!this.f1203e) {
            this.f1202d.T(i5);
            a();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // e5.o
    public final void s(e eVar, long j5) {
        h4.i.g(eVar, "source");
        if (!(!this.f1203e)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f1202d.s(eVar, j5);
        a();
    }

    @Override // e5.f
    public final f t(int i5) {
        if (!this.f1203e) {
            this.f1202d.S(i5);
            a();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    public final String toString() {
        return "buffer(" + this.c + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        h4.i.g(byteBuffer, "source");
        if (!this.f1203e) {
            int write = this.f1202d.write(byteBuffer);
            a();
            return write;
        }
        throw new IllegalStateException("closed".toString());
    }
}
