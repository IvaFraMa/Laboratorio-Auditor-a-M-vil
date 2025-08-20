package com.google.protobuf;
/* loaded from: classes.dex */
public final class s extends u {

    /* renamed from: f  reason: collision with root package name */
    public final byte[] f768f;

    /* renamed from: g  reason: collision with root package name */
    public final int f769g;

    /* renamed from: h  reason: collision with root package name */
    public int f770h;

    public s(byte[] bArr, int i5, int i6) {
        if (bArr != null) {
            int i7 = i5 + i6;
            if ((i5 | i6 | (bArr.length - i7)) >= 0) {
                this.f768f = bArr;
                this.f770h = i5;
                this.f769g = i7;
                return;
            }
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i5), Integer.valueOf(i6)));
        }
        throw new NullPointerException("buffer");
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
        int V;
        int i5 = this.f770h;
        try {
            int m02 = u.m0(str.length() * 3);
            int m03 = u.m0(str.length());
            byte[] bArr = this.f768f;
            if (m03 == m02) {
                int i6 = i5 + m03;
                this.f770h = i6;
                V = s2.f785a.V(str, bArr, i6, K0());
                this.f770h = i5;
                H0((V - i5) - m03);
            } else {
                H0(s2.c(str));
                V = s2.f785a.V(str, bArr, this.f770h, K0());
            }
            this.f770h = V;
        } catch (r2 e6) {
            this.f770h = i5;
            p0(str, e6);
        } catch (IndexOutOfBoundsException e7) {
            throw new n2.b(e7);
        }
    }

    @Override // com.google.protobuf.u
    public final void F0(int i5, int i6) {
        H0((i5 << 3) | i6);
    }

    @Override // com.google.protobuf.u
    public final void G0(int i5, int i6) {
        F0(i5, 0);
        H0(i6);
    }

    @Override // com.google.protobuf.u
    public final void H0(int i5) {
        while (true) {
            int i6 = i5 & (-128);
            byte[] bArr = this.f768f;
            if (i6 == 0) {
                int i7 = this.f770h;
                this.f770h = i7 + 1;
                bArr[i7] = (byte) i5;
                return;
            }
            try {
                int i8 = this.f770h;
                this.f770h = i8 + 1;
                bArr[i8] = (byte) ((i5 & 127) | 128);
                i5 >>>= 7;
            } catch (IndexOutOfBoundsException e6) {
                throw new n2.b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f770h), Integer.valueOf(this.f769g), 1), e6);
            }
            throw new n2.b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f770h), Integer.valueOf(this.f769g), 1), e6);
        }
    }

    @Override // com.google.protobuf.u
    public final void I0(long j5, int i5) {
        F0(i5, 0);
        J0(j5);
    }

    @Override // com.google.protobuf.u
    public final void J0(long j5) {
        boolean z5 = u.f793e;
        byte[] bArr = this.f768f;
        if (z5 && K0() >= 10) {
            while ((j5 & (-128)) != 0) {
                int i5 = this.f770h;
                this.f770h = i5 + 1;
                p2.l(bArr, i5, (byte) ((((int) j5) & 127) | 128));
                j5 >>>= 7;
            }
            int i6 = this.f770h;
            this.f770h = i6 + 1;
            p2.l(bArr, i6, (byte) j5);
            return;
        }
        while ((j5 & (-128)) != 0) {
            try {
                int i7 = this.f770h;
                this.f770h = i7 + 1;
                bArr[i7] = (byte) ((((int) j5) & 127) | 128);
                j5 >>>= 7;
            } catch (IndexOutOfBoundsException e6) {
                throw new n2.b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f770h), Integer.valueOf(this.f769g), 1), e6);
            }
        }
        int i8 = this.f770h;
        this.f770h = i8 + 1;
        bArr[i8] = (byte) j5;
    }

    public final int K0() {
        return this.f769g - this.f770h;
    }

    public final void L0(byte[] bArr, int i5, int i6) {
        try {
            System.arraycopy(bArr, i5, this.f768f, this.f770h, i6);
            this.f770h += i6;
        } catch (IndexOutOfBoundsException e6) {
            throw new n2.b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f770h), Integer.valueOf(this.f769g), Integer.valueOf(i6)), e6);
        }
    }

    @Override // com.google.protobuf.a2
    public final void S(byte[] bArr, int i5, int i6) {
        L0(bArr, i5, i6);
    }

    @Override // com.google.protobuf.u
    public final void q0(byte b6) {
        try {
            byte[] bArr = this.f768f;
            int i5 = this.f770h;
            this.f770h = i5 + 1;
            bArr[i5] = b6;
        } catch (IndexOutOfBoundsException e6) {
            throw new n2.b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f770h), Integer.valueOf(this.f769g), 1), e6);
        }
    }

    @Override // com.google.protobuf.u
    public final void r0(int i5, boolean z5) {
        F0(i5, 0);
        q0(z5 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.protobuf.u
    public final void s0(byte[] bArr, int i5) {
        H0(i5);
        L0(bArr, 0, i5);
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
        F0(i5, 5);
        w0(i6);
    }

    @Override // com.google.protobuf.u
    public final void w0(int i5) {
        try {
            byte[] bArr = this.f768f;
            int i6 = this.f770h;
            bArr[i6] = (byte) (i5 & 255);
            bArr[i6 + 1] = (byte) ((i5 >> 8) & 255);
            bArr[i6 + 2] = (byte) ((i5 >> 16) & 255);
            this.f770h = i6 + 4;
            bArr[i6 + 3] = (byte) ((i5 >> 24) & 255);
        } catch (IndexOutOfBoundsException e6) {
            throw new n2.b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f770h), Integer.valueOf(this.f769g), 1), e6);
        }
    }

    @Override // com.google.protobuf.u
    public final void x0(long j5, int i5) {
        F0(i5, 1);
        y0(j5);
    }

    @Override // com.google.protobuf.u
    public final void y0(long j5) {
        try {
            byte[] bArr = this.f768f;
            int i5 = this.f770h;
            bArr[i5] = (byte) (((int) j5) & 255);
            bArr[i5 + 1] = (byte) (((int) (j5 >> 8)) & 255);
            bArr[i5 + 2] = (byte) (((int) (j5 >> 16)) & 255);
            bArr[i5 + 3] = (byte) (((int) (j5 >> 24)) & 255);
            bArr[i5 + 4] = (byte) (((int) (j5 >> 32)) & 255);
            bArr[i5 + 5] = (byte) (((int) (j5 >> 40)) & 255);
            bArr[i5 + 6] = (byte) (((int) (j5 >> 48)) & 255);
            this.f770h = i5 + 8;
            bArr[i5 + 7] = (byte) (((int) (j5 >> 56)) & 255);
        } catch (IndexOutOfBoundsException e6) {
            throw new n2.b(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f770h), Integer.valueOf(this.f769g), 1), e6);
        }
    }

    @Override // com.google.protobuf.u
    public final void z0(int i5, int i6) {
        F0(i5, 0);
        A0(i6);
    }
}
