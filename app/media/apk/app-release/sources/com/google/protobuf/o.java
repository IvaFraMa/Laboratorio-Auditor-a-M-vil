package com.google.protobuf;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class o extends r {

    /* renamed from: e  reason: collision with root package name */
    public final byte[] f717e;

    /* renamed from: f  reason: collision with root package name */
    public int f718f;

    /* renamed from: g  reason: collision with root package name */
    public int f719g;

    /* renamed from: h  reason: collision with root package name */
    public int f720h;

    /* renamed from: i  reason: collision with root package name */
    public final int f721i;

    /* renamed from: j  reason: collision with root package name */
    public int f722j;

    /* renamed from: k  reason: collision with root package name */
    public int f723k = Integer.MAX_VALUE;

    public o(byte[] bArr, int i5, int i6, boolean z5) {
        this.f717e = bArr;
        this.f718f = i6 + i5;
        this.f720h = i5;
        this.f721i = i5;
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
                            I(4);
                            return true;
                        }
                        throw q0.d();
                    }
                    B();
                    a(((i5 >>> 3) << 3) | 4);
                    return true;
                }
                i6 = E();
            } else {
                i6 = 8;
            }
            I(i6);
            return true;
        }
        int i9 = this.f718f - this.f720h;
        byte[] bArr = this.f717e;
        if (i9 >= 10) {
            while (i8 < 10) {
                int i10 = this.f720h;
                this.f720h = i10 + 1;
                if (bArr[i10] < 0) {
                    i8++;
                }
            }
            throw q0.e();
        }
        while (i8 < 10) {
            int i11 = this.f720h;
            if (i11 != this.f718f) {
                this.f720h = i11 + 1;
                if (bArr[i11] < 0) {
                    i8++;
                }
            } else {
                throw q0.h();
            }
        }
        throw q0.e();
        return true;
    }

    public final int C() {
        int i5 = this.f720h;
        if (this.f718f - i5 >= 4) {
            this.f720h = i5 + 4;
            byte[] bArr = this.f717e;
            return ((bArr[i5 + 3] & 255) << 24) | (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16);
        }
        throw q0.h();
    }

    public final long D() {
        int i5 = this.f720h;
        if (this.f718f - i5 >= 8) {
            this.f720h = i5 + 8;
            byte[] bArr = this.f717e;
            return ((bArr[i5 + 7] & 255) << 56) | (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16) | ((bArr[i5 + 3] & 255) << 24) | ((bArr[i5 + 4] & 255) << 32) | ((bArr[i5 + 5] & 255) << 40) | ((bArr[i5 + 6] & 255) << 48);
        }
        throw q0.h();
    }

    public final int E() {
        int i5;
        int i6 = this.f720h;
        int i7 = this.f718f;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f717e;
            byte b6 = bArr[i6];
            if (b6 >= 0) {
                this.f720h = i8;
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
                this.f720h = i9;
                return i5;
            }
        }
        return (int) G();
    }

    public final long F() {
        long j5;
        long j6;
        long j7;
        long j8;
        int i5 = this.f720h;
        int i6 = this.f718f;
        if (i6 != i5) {
            int i7 = i5 + 1;
            byte[] bArr = this.f717e;
            byte b6 = bArr[i5];
            if (b6 >= 0) {
                this.f720h = i7;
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
                this.f720h = i8;
                return j5;
            }
        }
        return G();
    }

    public final long G() {
        long j5 = 0;
        for (int i5 = 0; i5 < 64; i5 += 7) {
            int i6 = this.f720h;
            if (i6 != this.f718f) {
                this.f720h = i6 + 1;
                byte b6 = this.f717e[i6];
                j5 |= (b6 & Byte.MAX_VALUE) << i5;
                if ((b6 & 128) == 0) {
                    return j5;
                }
            } else {
                throw q0.h();
            }
        }
        throw q0.e();
    }

    public final void H() {
        int i5 = this.f718f + this.f719g;
        this.f718f = i5;
        int i6 = i5 - this.f721i;
        int i7 = this.f723k;
        if (i6 <= i7) {
            this.f719g = 0;
            return;
        }
        int i8 = i6 - i7;
        this.f719g = i8;
        this.f718f = i5 - i8;
    }

    public final void I(int i5) {
        if (i5 >= 0) {
            int i6 = this.f718f;
            int i7 = this.f720h;
            if (i5 <= i6 - i7) {
                this.f720h = i7 + i5;
                return;
            }
        }
        if (i5 >= 0) {
            throw q0.h();
        }
        throw q0.f();
    }

    @Override // com.google.protobuf.r
    public final void a(int i5) {
        if (this.f722j != i5) {
            throw q0.a();
        }
    }

    @Override // com.google.protobuf.r
    public final int d() {
        return this.f720h - this.f721i;
    }

    @Override // com.google.protobuf.r
    public final boolean e() {
        return this.f720h == this.f718f;
    }

    @Override // com.google.protobuf.r
    public final void g(int i5) {
        this.f723k = i5;
        H();
    }

    @Override // com.google.protobuf.r
    public final int h(int i5) {
        if (i5 >= 0) {
            int d6 = d() + i5;
            if (d6 >= 0) {
                int i6 = this.f723k;
                if (d6 <= i6) {
                    this.f723k = d6;
                    H();
                    return i6;
                }
                throw q0.h();
            }
            throw q0.g();
        }
        throw q0.f();
    }

    @Override // com.google.protobuf.r
    public final boolean i() {
        return F() != 0;
    }

    @Override // com.google.protobuf.r
    public final m j() {
        byte[] bArr;
        int E = E();
        byte[] bArr2 = this.f717e;
        if (E > 0) {
            int i5 = this.f718f;
            int i6 = this.f720h;
            if (E <= i5 - i6) {
                m k5 = n.k(bArr2, i6, E);
                this.f720h += E;
                return k5;
            }
        }
        if (E == 0) {
            return n.f712d;
        }
        if (E > 0) {
            int i7 = this.f718f;
            int i8 = this.f720h;
            if (E <= i7 - i8) {
                int i9 = E + i8;
                this.f720h = i9;
                bArr = Arrays.copyOfRange(bArr2, i8, i9);
                m mVar = n.f712d;
                return new m(bArr);
            }
        }
        if (E <= 0) {
            if (E == 0) {
                bArr = o0.f725b;
                m mVar2 = n.f712d;
                return new m(bArr);
            }
            throw q0.f();
        }
        throw q0.h();
    }

    @Override // com.google.protobuf.r
    public final double k() {
        return Double.longBitsToDouble(D());
    }

    @Override // com.google.protobuf.r
    public final int l() {
        return E();
    }

    @Override // com.google.protobuf.r
    public final int m() {
        return C();
    }

    @Override // com.google.protobuf.r
    public final long n() {
        return D();
    }

    @Override // com.google.protobuf.r
    public final float o() {
        return Float.intBitsToFloat(C());
    }

    @Override // com.google.protobuf.r
    public final int p() {
        return E();
    }

    @Override // com.google.protobuf.r
    public final long q() {
        return F();
    }

    @Override // com.google.protobuf.r
    public final int r() {
        return C();
    }

    @Override // com.google.protobuf.r
    public final long s() {
        return D();
    }

    @Override // com.google.protobuf.r
    public final int t() {
        return r.b(E());
    }

    @Override // com.google.protobuf.r
    public final long u() {
        return r.c(F());
    }

    @Override // com.google.protobuf.r
    public final String v() {
        int E = E();
        if (E > 0) {
            int i5 = this.f718f;
            int i6 = this.f720h;
            if (E <= i5 - i6) {
                String str = new String(this.f717e, i6, E, o0.f724a);
                this.f720h += E;
                return str;
            }
        }
        if (E == 0) {
            return "";
        }
        if (E < 0) {
            throw q0.f();
        }
        throw q0.h();
    }

    @Override // com.google.protobuf.r
    public final String w() {
        int E = E();
        if (E > 0) {
            int i5 = this.f718f;
            int i6 = this.f720h;
            if (E <= i5 - i6) {
                String T = s2.f785a.T(this.f717e, i6, E);
                this.f720h += E;
                return T;
            }
        }
        if (E == 0) {
            return "";
        }
        if (E <= 0) {
            throw q0.f();
        }
        throw q0.h();
    }

    @Override // com.google.protobuf.r
    public final int x() {
        if (e()) {
            this.f722j = 0;
            return 0;
        }
        int E = E();
        this.f722j = E;
        if ((E >>> 3) != 0) {
            return E;
        }
        throw q0.b();
    }

    @Override // com.google.protobuf.r
    public final int y() {
        return E();
    }

    @Override // com.google.protobuf.r
    public final long z() {
        return F();
    }
}
