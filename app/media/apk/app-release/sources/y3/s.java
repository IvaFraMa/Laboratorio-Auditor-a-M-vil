package y3;

import java.io.EOFException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import x3.t4;
/* loaded from: classes.dex */
public final class s extends x3.d {
    public final e5.e c;

    public s(e5.e eVar) {
        this.c = eVar;
    }

    @Override // x3.t4
    public final int A() {
        try {
            return this.c.M() & 255;
        } catch (EOFException e6) {
            throw new IndexOutOfBoundsException(e6.getMessage());
        }
    }

    @Override // x3.t4
    public final void E(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // x3.t4
    public final void L(byte[] bArr, int i5, int i6) {
        while (i6 > 0) {
            int d6 = this.c.d(bArr, i5, i6);
            if (d6 == -1) {
                throw new IndexOutOfBoundsException("EOF trying to read " + i6 + " bytes");
            }
            i6 -= d6;
            i5 += d6;
        }
    }

    @Override // x3.d, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        e5.e eVar = this.c;
        eVar.l(eVar.f1197d);
    }

    @Override // x3.t4
    public final void f(int i5) {
        try {
            this.c.l(i5);
        } catch (EOFException e6) {
            throw new IndexOutOfBoundsException(e6.getMessage());
        }
    }

    @Override // x3.t4
    public final void h(OutputStream outputStream, int i5) {
        long j5 = i5;
        e5.e eVar = this.c;
        eVar.getClass();
        h4.i.g(outputStream, "out");
        h4.i.h(eVar.f1197d, 0L, j5);
        e5.l lVar = eVar.c;
        while (j5 > 0) {
            h4.i.d(lVar);
            int min = (int) Math.min(j5, lVar.c - lVar.f1207b);
            outputStream.write(lVar.f1206a, lVar.f1207b, min);
            int i6 = lVar.f1207b + min;
            lVar.f1207b = i6;
            long j6 = min;
            eVar.f1197d -= j6;
            j5 -= j6;
            if (i6 == lVar.c) {
                e5.l a6 = lVar.a();
                eVar.c = a6;
                e5.m.a(lVar);
                lVar = a6;
            }
        }
    }

    @Override // x3.t4
    public final int j() {
        return (int) this.c.f1197d;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [e5.e, java.lang.Object] */
    @Override // x3.t4
    public final t4 u(int i5) {
        ?? obj = new Object();
        obj.s(this.c, i5);
        return new s(obj);
    }
}
