package x3;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes.dex */
public final class y3 extends FilterInputStream {
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final f6 f4129d;

    /* renamed from: e  reason: collision with root package name */
    public long f4130e;

    /* renamed from: f  reason: collision with root package name */
    public long f4131f;

    /* renamed from: g  reason: collision with root package name */
    public long f4132g;

    public y3(InputStream inputStream, int i5, f6 f6Var) {
        super(inputStream);
        this.f4132g = -1L;
        this.c = i5;
        this.f4129d = f6Var;
    }

    public final void a() {
        long j5 = this.f4131f;
        long j6 = this.f4130e;
        if (j5 > j6) {
            long j7 = j5 - j6;
            for (m2.d0 d0Var : this.f4129d.f3715a) {
                d0Var.s(j7);
            }
            this.f4130e = this.f4131f;
        }
    }

    public final void b() {
        long j5 = this.f4131f;
        int i5 = this.c;
        if (j5 <= i5) {
            return;
        }
        v3.y1 y1Var = v3.y1.f3321k;
        throw new v3.a2(y1Var.g("Decompressed gRPC message exceeds maximum size " + i5));
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i5) {
        ((FilterInputStream) this).in.mark(i5);
        this.f4132g = this.f4131f;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        int read = ((FilterInputStream) this).in.read();
        if (read != -1) {
            this.f4131f++;
        }
        b();
        a();
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (!((FilterInputStream) this).in.markSupported()) {
            throw new IOException("Mark not supported");
        }
        if (this.f4132g == -1) {
            throw new IOException("Mark not set");
        }
        ((FilterInputStream) this).in.reset();
        this.f4131f = this.f4132g;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j5) {
        long skip = ((FilterInputStream) this).in.skip(j5);
        this.f4131f += skip;
        b();
        a();
        return skip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i5, int i6) {
        int read = ((FilterInputStream) this).in.read(bArr, i5, i6);
        if (read != -1) {
            this.f4131f += read;
        }
        b();
        a();
        return read;
    }
}
