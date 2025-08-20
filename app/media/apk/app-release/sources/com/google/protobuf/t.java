package com.google.protobuf;

import java.io.OutputStream;
/* loaded from: classes.dex */
public final class t extends u {

    /* renamed from: f  reason: collision with root package name */
    public final byte[] f786f;

    /* renamed from: g  reason: collision with root package name */
    public final int f787g;

    /* renamed from: h  reason: collision with root package name */
    public int f788h;

    /* renamed from: i  reason: collision with root package name */
    public final OutputStream f789i;

    public t(OutputStream outputStream, int i5) {
        if (i5 >= 0) {
            int max = Math.max(i5, 20);
            this.f786f = new byte[max];
            this.f787g = max;
            if (outputStream != null) {
                this.f789i = outputStream;
                return;
            }
            throw new NullPointerException("out");
        }
        throw new IllegalArgumentException("bufferSize must be >= 0");
    }

    @Override // com.google.protobuf.u
    public final void A0(int i5) {
        if (i5 >= 0) {
            H0(i5);
        } else {
            J0(i5);
        }
    }

    @Override // com.google.protobuf.u
    public final void B0(int i5, b bVar, v1 v1Var) {
        F0(i5, 2);
        H0(bVar.c(v1Var));
        v1Var.d(bVar, this.c);
    }

    @Override // com.google.protobuf.u
    public final void C0(b bVar) {
        H0(((g0) bVar).c(null));
        bVar.e(this);
    }

    @Override // com.google.protobuf.u
    public final void D0(String str, int i5) {
        F0(i5, 2);
        E0(str);
    }

    @Override // com.google.protobuf.u
    public final void E0(String str) {
        try {
            int length = str.length() * 3;
            int m02 = u.m0(length);
            int i5 = m02 + length;
            int i6 = this.f787g;
            if (i5 > i6) {
                byte[] bArr = new byte[length];
                int V = s2.f785a.V(str, bArr, 0, length);
                H0(V);
                R0(bArr, 0, V);
                return;
            }
            if (i5 > i6 - this.f788h) {
                P0();
            }
            int m03 = u.m0(str.length());
            int i7 = this.f788h;
            byte[] bArr2 = this.f786f;
            try {
                if (m03 == m02) {
                    int i8 = i7 + m03;
                    this.f788h = i8;
                    int V2 = s2.f785a.V(str, bArr2, i8, i6 - i8);
                    this.f788h = i7;
                    N0((V2 - i7) - m03);
                    this.f788h = V2;
                } else {
                    int c = s2.c(str);
                    N0(c);
                    this.f788h = s2.f785a.V(str, bArr2, this.f788h, c);
                }
            } catch (r2 e6) {
                this.f788h = i7;
                throw e6;
            } catch (ArrayIndexOutOfBoundsException e7) {
                throw new n2.b(e7);
            }
        } catch (r2 e8) {
            p0(str, e8);
        }
    }

    @Override // com.google.protobuf.u
    public final void F0(int i5, int i6) {
        H0((i5 << 3) | i6);
    }

    @Override // com.google.protobuf.u
    public final void G0(int i5, int i6) {
        Q0(20);
        M0(i5, 0);
        N0(i6);
    }

    @Override // com.google.protobuf.u
    public final void H0(int i5) {
        Q0(5);
        N0(i5);
    }

    @Override // com.google.protobuf.u
    public final void I0(long j5, int i5) {
        Q0(20);
        M0(i5, 0);
        O0(j5);
    }

    @Override // com.google.protobuf.u
    public final void J0(long j5) {
        Q0(10);
        O0(j5);
    }

    public final void K0(int i5) {
        int i6 = this.f788h;
        byte[] bArr = this.f786f;
        bArr[i6] = (byte) (i5 & 255);
        bArr[i6 + 1] = (byte) ((i5 >> 8) & 255);
        bArr[i6 + 2] = (byte) ((i5 >> 16) & 255);
        this.f788h = i6 + 4;
        bArr[i6 + 3] = (byte) ((i5 >> 24) & 255);
    }

    public final void L0(long j5) {
        int i5 = this.f788h;
        byte[] bArr = this.f786f;
        bArr[i5] = (byte) (j5 & 255);
        bArr[i5 + 1] = (byte) ((j5 >> 8) & 255);
        bArr[i5 + 2] = (byte) ((j5 >> 16) & 255);
        bArr[i5 + 3] = (byte) (255 & (j5 >> 24));
        bArr[i5 + 4] = (byte) (((int) (j5 >> 32)) & 255);
        bArr[i5 + 5] = (byte) (((int) (j5 >> 40)) & 255);
        bArr[i5 + 6] = (byte) (((int) (j5 >> 48)) & 255);
        this.f788h = i5 + 8;
        bArr[i5 + 7] = (byte) (((int) (j5 >> 56)) & 255);
    }

    public final void M0(int i5, int i6) {
        N0((i5 << 3) | i6);
    }

    public final void N0(int i5) {
        boolean z5 = u.f793e;
        byte[] bArr = this.f786f;
        if (z5) {
            while ((i5 & (-128)) != 0) {
                int i6 = this.f788h;
                this.f788h = i6 + 1;
                p2.l(bArr, i6, (byte) ((i5 & 127) | 128));
                i5 >>>= 7;
            }
            int i7 = this.f788h;
            this.f788h = i7 + 1;
            p2.l(bArr, i7, (byte) i5);
            return;
        }
        while ((i5 & (-128)) != 0) {
            int i8 = this.f788h;
            this.f788h = i8 + 1;
            bArr[i8] = (byte) ((i5 & 127) | 128);
            i5 >>>= 7;
        }
        int i9 = this.f788h;
        this.f788h = i9 + 1;
        bArr[i9] = (byte) i5;
    }

    public final void O0(long j5) {
        boolean z5 = u.f793e;
        byte[] bArr = this.f786f;
        if (z5) {
            while ((j5 & (-128)) != 0) {
                int i5 = this.f788h;
                this.f788h = i5 + 1;
                p2.l(bArr, i5, (byte) ((((int) j5) & 127) | 128));
                j5 >>>= 7;
            }
            int i6 = this.f788h;
            this.f788h = i6 + 1;
            p2.l(bArr, i6, (byte) j5);
            return;
        }
        while ((j5 & (-128)) != 0) {
            int i7 = this.f788h;
            this.f788h = i7 + 1;
            bArr[i7] = (byte) ((((int) j5) & 127) | 128);
            j5 >>>= 7;
        }
        int i8 = this.f788h;
        this.f788h = i8 + 1;
        bArr[i8] = (byte) j5;
    }

    public final void P0() {
        this.f789i.write(this.f786f, 0, this.f788h);
        this.f788h = 0;
    }

    public final void Q0(int i5) {
        if (this.f787g - this.f788h < i5) {
            P0();
        }
    }

    public final void R0(byte[] bArr, int i5, int i6) {
        int i7 = this.f788h;
        int i8 = this.f787g;
        int i9 = i8 - i7;
        byte[] bArr2 = this.f786f;
        if (i9 >= i6) {
            System.arraycopy(bArr, i5, bArr2, i7, i6);
            this.f788h += i6;
            return;
        }
        System.arraycopy(bArr, i5, bArr2, i7, i9);
        int i10 = i5 + i9;
        int i11 = i6 - i9;
        this.f788h = i8;
        P0();
        if (i11 > i8) {
            this.f789i.write(bArr, i10, i11);
            return;
        }
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        this.f788h = i11;
    }

    @Override // com.google.protobuf.a2
    public final void S(byte[] bArr, int i5, int i6) {
        R0(bArr, i5, i6);
    }

    @Override // com.google.protobuf.u
    public final void q0(byte b6) {
        if (this.f788h == this.f787g) {
            P0();
        }
        int i5 = this.f788h;
        this.f788h = i5 + 1;
        this.f786f[i5] = b6;
    }

    @Override // com.google.protobuf.u
    public final void r0(int i5, boolean z5) {
        Q0(11);
        M0(i5, 0);
        byte b6 = z5 ? (byte) 1 : (byte) 0;
        int i6 = this.f788h;
        this.f788h = i6 + 1;
        this.f786f[i6] = b6;
    }

    @Override // com.google.protobuf.u
    public final void s0(byte[] bArr, int i5) {
        H0(i5);
        R0(bArr, 0, i5);
    }

    @Override // com.google.protobuf.u
    public final void t0(int i5, n nVar) {
        F0(i5, 2);
        u0(nVar);
    }

    @Override // com.google.protobuf.u
    public final void u0(n nVar) {
        H0(nVar.size());
        nVar.w(this);
    }

    @Override // com.google.protobuf.u
    public final void v0(int i5, int i6) {
        Q0(14);
        M0(i5, 5);
        K0(i6);
    }

    @Override // com.google.protobuf.u
    public final void w0(int i5) {
        Q0(4);
        K0(i5);
    }

    @Override // com.google.protobuf.u
    public final void x0(long j5, int i5) {
        Q0(18);
        M0(i5, 1);
        L0(j5);
    }

    @Override // com.google.protobuf.u
    public final void y0(long j5) {
        Q0(8);
        L0(j5);
    }

    @Override // com.google.protobuf.u
    public final void z0(int i5, int i6) {
        Q0(20);
        M0(i5, 0);
        if (i6 >= 0) {
            N0(i6);
        } else {
            O0(i6);
        }
    }
}
