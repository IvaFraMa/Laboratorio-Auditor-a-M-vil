package x3;

import java.io.InputStream;
/* loaded from: classes.dex */
public final class u4 extends InputStream implements v3.q0 {
    public t4 c;

    @Override // java.io.InputStream
    public final int available() {
        return this.c.j();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.c.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i5) {
        this.c.k();
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.c.markSupported();
    }

    @Override // java.io.InputStream
    public final int read() {
        t4 t4Var = this.c;
        if (t4Var.j() == 0) {
            return -1;
        }
        return t4Var.A();
    }

    @Override // java.io.InputStream
    public final void reset() {
        this.c.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j5) {
        t4 t4Var = this.c;
        int min = (int) Math.min(t4Var.j(), j5);
        t4Var.f(min);
        return min;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i5, int i6) {
        t4 t4Var = this.c;
        if (t4Var.j() == 0) {
            return -1;
        }
        int min = Math.min(t4Var.j(), i6);
        t4Var.L(bArr, i5, min);
        return min;
    }
}
