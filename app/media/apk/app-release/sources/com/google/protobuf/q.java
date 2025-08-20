package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class q extends r {

    /* renamed from: e  reason: collision with root package name */
    public final InputStream f744e;

    /* renamed from: f  reason: collision with root package name */
    public final byte[] f745f;

    /* renamed from: g  reason: collision with root package name */
    public int f746g;

    /* renamed from: h  reason: collision with root package name */
    public int f747h;

    /* renamed from: i  reason: collision with root package name */
    public int f748i;

    /* renamed from: j  reason: collision with root package name */
    public int f749j;

    /* renamed from: k  reason: collision with root package name */
    public int f750k;

    /* renamed from: l  reason: collision with root package name */
    public int f751l = Integer.MAX_VALUE;

    public q(InputStream inputStream) {
        Charset charset = o0.f724a;
        this.f744e = inputStream;
        this.f745f = new byte[4096];
        this.f746g = 0;
        this.f748i = 0;
        this.f750k = 0;
    }

    @Override // com.google.protobuf.r
    public final boolean A(int i5) {
        int i6;
        int i7 = i5 & 7;
        int i8 = 0;
        if (i7 != 0) {
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            return false;
                        }
                        if (i7 == 5) {
                            M(4);
                            return true;
                        }
                        throw q0.d();
                    }
                    B();
                    a(((i5 >>> 3) << 3) | 4);
                    return true;
                }
                i6 = H();
            } else {
                i6 = 8;
            }
            M(i6);
            return true;
        }
        int i9 = this.f746g - this.f748i;
        byte[] bArr = this.f745f;
        if (i9 >= 10) {
            while (i8 < 10) {
                int i10 = this.f748i;
                this.f748i = i10 + 1;
                if (bArr[i10] < 0) {
                    i8++;
                }
            }
            throw q0.e();
        }
        while (i8 < 10) {
            if (this.f748i == this.f746g) {
                L(1);
            }
            int i11 = this.f748i;
            this.f748i = i11 + 1;
            if (bArr[i11] < 0) {
                i8++;
            }
        }
        throw q0.e();
        return true;
    }

    public final byte[] C(int i5) {
        byte[] D = D(i5);
        if (D != null) {
            return D;
        }
        int i6 = this.f748i;
        int i7 = this.f746g;
        int i8 = i7 - i6;
        this.f750k += i7;
        this.f748i = 0;
        this.f746g = 0;
        ArrayList E = E(i5 - i8);
        byte[] bArr = new byte[i5];
        System.arraycopy(this.f745f, i6, bArr, 0, i8);
        Iterator it = E.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            System.arraycopy(bArr2, 0, bArr, i8, bArr2.length);
            i8 += bArr2.length;
        }
        return bArr;
    }

    public final byte[] D(int i5) {
        if (i5 == 0) {
            return o0.f725b;
        }
        if (i5 >= 0) {
            int i6 = this.f750k;
            int i7 = this.f748i;
            int i8 = i6 + i7 + i5;
            if (i8 - this.c <= 0) {
                int i9 = this.f751l;
                if (i8 <= i9) {
                    int i10 = this.f746g - i7;
                    int i11 = i5 - i10;
                    InputStream inputStream = this.f744e;
                    if (i11 >= 4096) {
                        try {
                            if (i11 > inputStream.available()) {
                                return null;
                            }
                        } catch (q0 e6) {
                            e6.c = true;
                            throw e6;
                        }
                    }
                    byte[] bArr = new byte[i5];
                    System.arraycopy(this.f745f, this.f748i, bArr, 0, i10);
                    this.f750k += this.f746g;
                    this.f748i = 0;
                    this.f746g = 0;
                    while (i10 < i5) {
                        try {
                            int read = inputStream.read(bArr, i10, i5 - i10);
                            if (read != -1) {
                                this.f750k += read;
                                i10 += read;
                            } else {
                                throw q0.h();
                            }
                        } catch (q0 e7) {
                            e7.c = true;
                            throw e7;
                        }
                    }
                    return bArr;
                }
                M((i9 - i6) - i7);
                throw q0.h();
            }
            throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        throw q0.f();
    }

    public final ArrayList E(int i5) {
        ArrayList arrayList = new ArrayList();
        while (i5 > 0) {
            int min = Math.min(i5, 4096);
            byte[] bArr = new byte[min];
            int i6 = 0;
            while (i6 < min) {
                int read = this.f744e.read(bArr, i6, min - i6);
                if (read == -1) {
                    throw q0.h();
                }
                this.f750k += read;
                i6 += read;
            }
            i5 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int F() {
        int i5 = this.f748i;
        if (this.f746g - i5 < 4) {
            L(4);
            i5 = this.f748i;
        }
        this.f748i = i5 + 4;
        byte[] bArr = this.f745f;
        return ((bArr[i5 + 3] & 255) << 24) | (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16);
    }

    public final long G() {
        int i5 = this.f748i;
        if (this.f746g - i5 < 8) {
            L(8);
            i5 = this.f748i;
        }
        this.f748i = i5 + 8;
        byte[] bArr = this.f745f;
        return ((bArr[i5 + 7] & 255) << 56) | (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16) | ((bArr[i5 + 3] & 255) << 24) | ((bArr[i5 + 4] & 255) << 32) | ((bArr[i5 + 5] & 255) << 40) | ((bArr[i5 + 6] & 255) << 48);
    }

    public final int H() {
        int i5;
        int i6 = this.f748i;
        int i7 = this.f746g;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f745f;
            byte b6 = bArr[i6];
            if (b6 >= 0) {
                this.f748i = i8;
                return b6;
            } else if (i7 - i8 >= 9) {
                int i9 = i6 + 2;
                int i10 = (bArr[i8] << 7) ^ b6;
                if (i10 < 0) {
                    i5 = i10 ^ (-128);
                } else {
                    int i11 = i6 + 3;
                    int i12 = (bArr[i9] << 14) ^ i10;
                    if (i12 >= 0) {
                        i5 = i12 ^ 16256;
                    } else {
                        int i13 = i6 + 4;
                        int i14 = i12 ^ (bArr[i11] << 21);
                        if (i14 < 0) {
                            i5 = (-2080896) ^ i14;
                        } else {
                            i11 = i6 + 5;
                            byte b7 = bArr[i13];
                            int i15 = (i14 ^ (b7 << 28)) ^ 266354560;
                            if (b7 < 0) {
                                i13 = i6 + 6;
                                if (bArr[i11] < 0) {
                                    i11 = i6 + 7;
                                    if (bArr[i13] < 0) {
                                        i13 = i6 + 8;
                                        if (bArr[i11] < 0) {
                                            i11 = i6 + 9;
                                            if (bArr[i13] < 0) {
                                                int i16 = i6 + 10;
                                                if (bArr[i11] >= 0) {
                                                    i9 = i16;
                                                    i5 = i15;
                                                }
                                            }
                                        }
                                    }
                                }
                                i5 = i15;
                            }
                            i5 = i15;
                        }
                        i9 = i13;
                    }
                    i9 = i11;
                }
                this.f748i = i9;
                return i5;
            }
        }
        return (int) J();
    }

    public final long I() {
        long j5;
        long j6;
        long j7;
        long j8;
        int i5 = this.f748i;
        int i6 = this.f746g;
        if (i6 != i5) {
            int i7 = i5 + 1;
            byte[] bArr = this.f745f;
            byte b6 = bArr[i5];
            if (b6 >= 0) {
                this.f748i = i7;
                return b6;
            } else if (i6 - i7 >= 9) {
                int i8 = i5 + 2;
                int i9 = (bArr[i7] << 7) ^ b6;
                if (i9 < 0) {
                    j5 = i9 ^ (-128);
                } else {
                    int i10 = i5 + 3;
                    int i11 = (bArr[i8] << 14) ^ i9;
                    if (i11 >= 0) {
                        j5 = i11 ^ 16256;
                        i8 = i10;
                    } else {
                        int i12 = i5 + 4;
                        int i13 = i11 ^ (bArr[i10] << 21);
                        if (i13 < 0) {
                            j8 = (-2080896) ^ i13;
                        } else {
                            long j9 = i13;
                            i8 = i5 + 5;
                            long j10 = j9 ^ (bArr[i12] << 28);
                            if (j10 >= 0) {
                                j7 = 266354560;
                            } else {
                                i12 = i5 + 6;
                                long j11 = j10 ^ (bArr[i8] << 35);
                                if (j11 < 0) {
                                    j6 = -34093383808L;
                                } else {
                                    i8 = i5 + 7;
                                    j10 = j11 ^ (bArr[i12] << 42);
                                    if (j10 >= 0) {
                                        j7 = 4363953127296L;
                                    } else {
                                        i12 = i5 + 8;
                                        j11 = j10 ^ (bArr[i8] << 49);
                                        if (j11 < 0) {
                                            j6 = -558586000294016L;
                                        } else {
                                            i8 = i5 + 9;
                                            long j12 = (j11 ^ (bArr[i12] << 56)) ^ 71499008037633920L;
                                            if (j12 < 0) {
                                                int i14 = i5 + 10;
                                                if (bArr[i8] >= 0) {
                                                    i8 = i14;
                                                }
                                            }
                                            j5 = j12;
                                        }
                                    }
                                }
                                j8 = j6 ^ j11;
                            }
                            j5 = j7 ^ j10;
                        }
                        i8 = i12;
                        j5 = j8;
                    }
                }
                this.f748i = i8;
                return j5;
            }
        }
        return J();
    }

    public final long J() {
        long j5 = 0;
        for (int i5 = 0; i5 < 64; i5 += 7) {
            if (this.f748i == this.f746g) {
                L(1);
            }
            int i6 = this.f748i;
            this.f748i = i6 + 1;
            byte b6 = this.f745f[i6];
            j5 |= (b6 & Byte.MAX_VALUE) << i5;
            if ((b6 & 128) == 0) {
                return j5;
            }
        }
        throw q0.e();
    }

    public final void K() {
        int i5 = this.f746g + this.f747h;
        this.f746g = i5;
        int i6 = this.f750k + i5;
        int i7 = this.f751l;
        if (i6 <= i7) {
            this.f747h = 0;
            return;
        }
        int i8 = i6 - i7;
        this.f747h = i8;
        this.f746g = i5 - i8;
    }

    public final void L(int i5) {
        if (!N(i5)) {
            if (i5 > (this.c - this.f750k) - this.f748i) {
                throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
            }
            throw q0.h();
        }
    }

    public final void M(int i5) {
        int i6 = this.f746g;
        int i7 = this.f748i;
        if (i5 <= i6 - i7 && i5 >= 0) {
            this.f748i = i7 + i5;
            return;
        }
        InputStream inputStream = this.f744e;
        if (i5 >= 0) {
            int i8 = this.f750k;
            int i9 = i8 + i7;
            int i10 = i9 + i5;
            int i11 = this.f751l;
            if (i10 <= i11) {
                this.f750k = i9;
                int i12 = i6 - i7;
                this.f746g = 0;
                this.f748i = 0;
                while (i12 < i5) {
                    long j5 = i5 - i12;
                    try {
                        try {
                            long skip = inputStream.skip(j5);
                            int i13 = (skip > 0L ? 1 : (skip == 0L ? 0 : -1));
                            if (i13 >= 0 && skip <= j5) {
                                if (i13 == 0) {
                                    break;
                                }
                                i12 += (int) skip;
                            } else {
                                throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                            }
                        } catch (q0 e6) {
                            e6.c = true;
                            throw e6;
                        }
                    } catch (Throwable th) {
                        this.f750k += i12;
                        K();
                        throw th;
                    }
                }
                this.f750k += i12;
                K();
                if (i12 < i5) {
                    int i14 = this.f746g;
                    int i15 = i14 - this.f748i;
                    this.f748i = i14;
                    while (true) {
                        L(1);
                        int i16 = i5 - i15;
                        int i17 = this.f746g;
                        if (i16 > i17) {
                            i15 += i17;
                            this.f748i = i17;
                        } else {
                            this.f748i = i16;
                            return;
                        }
                    }
                }
            } else {
                M((i11 - i8) - i7);
                throw q0.h();
            }
        } else {
            throw q0.f();
        }
    }

    public final boolean N(int i5) {
        InputStream inputStream;
        int i6 = this.f748i;
        int i7 = i6 + i5;
        int i8 = this.f746g;
        if (i7 > i8) {
            int i9 = this.c;
            int i10 = this.f750k;
            if (i5 > (i9 - i10) - i6 || i10 + i6 + i5 > this.f751l) {
                return false;
            }
            byte[] bArr = this.f745f;
            if (i6 > 0) {
                if (i8 > i6) {
                    System.arraycopy(bArr, i6, bArr, 0, i8 - i6);
                }
                this.f750k += i6;
                this.f746g -= i6;
                this.f748i = 0;
            }
            int i11 = this.f746g;
            int min = Math.min(bArr.length - i11, (this.c - this.f750k) - i11);
            try {
                int read = this.f744e.read(bArr, i11, min);
                if (read != 0 && read >= -1 && read <= bArr.length) {
                    if (read <= 0) {
                        return false;
                    }
                    this.f746g += read;
                    K();
                    if (this.f746g >= i5) {
                        return true;
                    }
                    return N(i5);
                }
                throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
            } catch (q0 e6) {
                e6.c = true;
                throw e6;
            }
        }
        throw new IllegalStateException("refillBuffer() called when " + i5 + " bytes were already available in buffer");
    }

    @Override // com.google.protobuf.r
    public final void a(int i5) {
        if (this.f749j != i5) {
            throw q0.a();
        }
    }

    @Override // com.google.protobuf.r
    public final int d() {
        return this.f750k + this.f748i;
    }

    @Override // com.google.protobuf.r
    public final boolean e() {
        return this.f748i == this.f746g && !N(1);
    }

    @Override // com.google.protobuf.r
    public final void g(int i5) {
        this.f751l = i5;
        K();
    }

    @Override // com.google.protobuf.r
    public final int h(int i5) {
        if (i5 >= 0) {
            int i6 = this.f750k + this.f748i + i5;
            int i7 = this.f751l;
            if (i6 <= i7) {
                this.f751l = i6;
                K();
                return i7;
            }
            throw q0.h();
        }
        throw q0.f();
    }

    @Override // com.google.protobuf.r
    public final boolean i() {
        return I() != 0;
    }

    @Override // com.google.protobuf.r
    public final m j() {
        int H = H();
        int i5 = this.f746g;
        int i6 = this.f748i;
        int i7 = i5 - i6;
        byte[] bArr = this.f745f;
        if (H <= i7 && H > 0) {
            m k5 = n.k(bArr, i6, H);
            this.f748i += H;
            return k5;
        } else if (H == 0) {
            return n.f712d;
        } else {
            if (H >= 0) {
                byte[] D = D(H);
                if (D != null) {
                    return n.k(D, 0, D.length);
                }
                int i8 = this.f748i;
                int i9 = this.f746g;
                int i10 = i9 - i8;
                this.f750k += i9;
                this.f748i = 0;
                this.f746g = 0;
                ArrayList E = E(H - i10);
                byte[] bArr2 = new byte[H];
                System.arraycopy(bArr, i8, bArr2, 0, i10);
                Iterator it = E.iterator();
                while (it.hasNext()) {
                    byte[] bArr3 = (byte[]) it.next();
                    System.arraycopy(bArr3, 0, bArr2, i10, bArr3.length);
                    i10 += bArr3.length;
                }
                m mVar = n.f712d;
                return new m(bArr2);
            }
            throw q0.f();
        }
    }

    @Override // com.google.protobuf.r
    public final double k() {
        return Double.longBitsToDouble(G());
    }

    @Override // com.google.protobuf.r
    public final int l() {
        return H();
    }

    @Override // com.google.protobuf.r
    public final int m() {
        return F();
    }

    @Override // com.google.protobuf.r
    public final long n() {
        return G();
    }

    @Override // com.google.protobuf.r
    public final float o() {
        return Float.intBitsToFloat(F());
    }

    @Override // com.google.protobuf.r
    public final int p() {
        return H();
    }

    @Override // com.google.protobuf.r
    public final long q() {
        return I();
    }

    @Override // com.google.protobuf.r
    public final int r() {
        return F();
    }

    @Override // com.google.protobuf.r
    public final long s() {
        return G();
    }

    @Override // com.google.protobuf.r
    public final int t() {
        return r.b(H());
    }

    @Override // com.google.protobuf.r
    public final long u() {
        return r.c(I());
    }

    @Override // com.google.protobuf.r
    public final String v() {
        String str;
        int H = H();
        byte[] bArr = this.f745f;
        if (H > 0) {
            int i5 = this.f746g;
            int i6 = this.f748i;
            if (H <= i5 - i6) {
                str = new String(bArr, i6, H, o0.f724a);
                this.f748i += H;
                return str;
            }
        }
        if (H == 0) {
            return "";
        }
        if (H >= 0) {
            if (H <= this.f746g) {
                L(H);
                str = new String(bArr, this.f748i, H, o0.f724a);
                this.f748i += H;
                return str;
            }
            return new String(C(H), o0.f724a);
        }
        throw q0.f();
    }

    @Override // com.google.protobuf.r
    public final String w() {
        int H = H();
        int i5 = this.f748i;
        int i6 = this.f746g;
        int i7 = i6 - i5;
        byte[] bArr = this.f745f;
        if (H <= i7 && H > 0) {
            this.f748i = i5 + H;
        } else if (H == 0) {
            return "";
        } else {
            if (H >= 0) {
                i5 = 0;
                if (H <= i6) {
                    L(H);
                    this.f748i = H;
                } else {
                    bArr = C(H);
                }
            } else {
                throw q0.f();
            }
        }
        return s2.f785a.T(bArr, i5, H);
    }

    @Override // com.google.protobuf.r
    public final int x() {
        if (e()) {
            this.f749j = 0;
            return 0;
        }
        int H = H();
        this.f749j = H;
        if ((H >>> 3) != 0) {
            return H;
        }
        throw q0.b();
    }

    @Override // com.google.protobuf.r
    public final int y() {
        return H();
    }

    @Override // com.google.protobuf.r
    public final long z() {
        return I();
    }
}
