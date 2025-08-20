package x3;

import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
/* loaded from: classes.dex */
public final class v4 extends d {
    public int c;

    /* renamed from: d  reason: collision with root package name */
    public final int f4079d;

    /* renamed from: e  reason: collision with root package name */
    public final byte[] f4080e;

    /* renamed from: f  reason: collision with root package name */
    public int f4081f = -1;

    public v4(byte[] bArr, int i5, int i6) {
        m2.d0.d("offset must be >= 0", i5 >= 0);
        m2.d0.d("length must be >= 0", i6 >= 0);
        int i7 = i6 + i5;
        m2.d0.d("offset + length exceeds array boundary", i7 <= bArr.length);
        this.f4080e = bArr;
        this.c = i5;
        this.f4079d = i7;
    }

    @Override // x3.t4
    public final int A() {
        a(1);
        int i5 = this.c;
        this.c = i5 + 1;
        return this.f4080e[i5] & 255;
    }

    @Override // x3.t4
    public final void E(ByteBuffer byteBuffer) {
        m2.d0.j(byteBuffer, "dest");
        int remaining = byteBuffer.remaining();
        a(remaining);
        byteBuffer.put(this.f4080e, this.c, remaining);
        this.c += remaining;
    }

    @Override // x3.t4
    public final void L(byte[] bArr, int i5, int i6) {
        System.arraycopy(this.f4080e, this.c, bArr, i5, i6);
        this.c += i6;
    }

    @Override // x3.t4
    public final void f(int i5) {
        a(i5);
        this.c += i5;
    }

    @Override // x3.t4
    public final void h(OutputStream outputStream, int i5) {
        a(i5);
        outputStream.write(this.f4080e, this.c, i5);
        this.c += i5;
    }

    @Override // x3.t4
    public final int j() {
        return this.f4079d - this.c;
    }

    @Override // x3.d, x3.t4
    public final void k() {
        this.f4081f = this.c;
    }

    @Override // x3.d, x3.t4
    public final void reset() {
        int i5 = this.f4081f;
        if (i5 == -1) {
            throw new InvalidMarkException();
        }
        this.c = i5;
    }

    @Override // x3.t4
    public final t4 u(int i5) {
        a(i5);
        int i6 = this.c;
        this.c = i6 + i5;
        return new v4(this.f4080e, i6, i5);
    }
}
