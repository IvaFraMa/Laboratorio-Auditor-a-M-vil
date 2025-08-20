package com.google.protobuf;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class p extends r {

    /* renamed from: e  reason: collision with root package name */
    public final Iterator f727e;

    /* renamed from: f  reason: collision with root package name */
    public ByteBuffer f728f;

    /* renamed from: g  reason: collision with root package name */
    public int f729g;

    /* renamed from: h  reason: collision with root package name */
    public int f730h;

    /* renamed from: j  reason: collision with root package name */
    public int f732j;

    /* renamed from: l  reason: collision with root package name */
    public long f734l;

    /* renamed from: m  reason: collision with root package name */
    public long f735m;

    /* renamed from: n  reason: collision with root package name */
    public long f736n;

    /* renamed from: i  reason: collision with root package name */
    public int f731i = Integer.MAX_VALUE;

    /* renamed from: k  reason: collision with root package name */
    public int f733k = 0;

    public p(ArrayList arrayList, int i5) {
        this.f729g = i5;
        this.f727e = arrayList.iterator();
        if (i5 == 0) {
            this.f728f = o0.c;
            this.f734l = 0L;
            this.f735m = 0L;
            this.f736n = 0L;
            return;
        }
        M();
    }

    @Override // com.google.protobuf.r
    public final boolean A(int i5) {
        int i6;
        int i7 = i5 & 7;
        if (i7 != 0) {
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            return false;
                        }
                        if (i7 == 5) {
                            L(4);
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
            L(i6);
            return true;
        }
        for (int i8 = 0; i8 < 10; i8++) {
            if (D() >= 0) {
                return true;
            }
        }
        throw q0.e();
    }

    public final long C() {
        return this.f736n - this.f734l;
    }

    public final byte D() {
        if (C() == 0) {
            if (this.f727e.hasNext()) {
                M();
            } else {
                throw q0.h();
            }
        }
        long j5 = this.f734l;
        this.f734l = 1 + j5;
        return p2.c.e(j5);
    }

    public final void E(byte[] bArr, int i5) {
        if (i5 >= 0 && i5 <= K()) {
            int i6 = i5;
            while (i6 > 0) {
                if (C() == 0) {
                    if (this.f727e.hasNext()) {
                        M();
                    } else {
                        throw q0.h();
                    }
                }
                int min = Math.min(i6, (int) C());
                long j5 = min;
                p2.c.c(this.f734l, bArr, i5 - i6, j5);
                i6 -= min;
                this.f734l += j5;
            }
        } else if (i5 <= 0) {
            if (i5 == 0) {
                return;
            }
            throw q0.f();
        } else {
            throw q0.h();
        }
    }

    public final int F() {
        if (C() >= 4) {
            long j5 = this.f734l;
            this.f734l = 4 + j5;
            o2 o2Var = p2.c;
            return ((o2Var.e(j5 + 3) & 255) << 24) | (o2Var.e(j5) & 255) | ((o2Var.e(1 + j5) & 255) << 8) | ((o2Var.e(2 + j5) & 255) << 16);
        }
        return (D() & 255) | ((D() & 255) << 8) | ((D() & 255) << 16) | ((D() & 255) << 24);
    }

    public final long G() {
        if (C() >= 8) {
            long j5 = this.f734l;
            this.f734l = 8 + j5;
            o2 o2Var = p2.c;
            long e6 = (o2Var.e(j5 + 1) & 255) << 8;
            return ((o2Var.e(j5 + 7) & 255) << 56) | e6 | (o2Var.e(j5) & 255) | ((o2Var.e(2 + j5) & 255) << 16) | ((o2Var.e(3 + j5) & 255) << 24) | ((o2Var.e(4 + j5) & 255) << 32) | ((o2Var.e(5 + j5) & 255) << 40) | ((o2Var.e(6 + j5) & 255) << 48);
        }
        return (D() & 255) | ((D() & 255) << 8) | ((D() & 255) << 16) | ((D() & 255) << 24) | ((D() & 255) << 32) | ((D() & 255) << 40) | ((D() & 255) << 48) | ((D() & 255) << 56);
    }

    public final int H() {
        int i5;
        long j5 = this.f734l;
        if (this.f736n != j5) {
            long j6 = j5 + 1;
            o2 o2Var = p2.c;
            byte e6 = o2Var.e(j5);
            if (e6 >= 0) {
                this.f734l++;
                return e6;
            } else if (this.f736n - this.f734l >= 10) {
                long j7 = 2 + j5;
                int e7 = (o2Var.e(j6) << 7) ^ e6;
                if (e7 < 0) {
                    i5 = e7 ^ (-128);
                } else {
                    long j8 = 3 + j5;
                    int e8 = (o2Var.e(j7) << 14) ^ e7;
                    if (e8 >= 0) {
                        i5 = e8 ^ 16256;
                    } else {
                        long j9 = 4 + j5;
                        int e9 = e8 ^ (o2Var.e(j8) << 21);
                        if (e9 < 0) {
                            i5 = (-2080896) ^ e9;
                        } else {
                            j8 = 5 + j5;
                            byte e10 = o2Var.e(j9);
                            int i6 = (e9 ^ (e10 << 28)) ^ 266354560;
                            if (e10 < 0) {
                                j9 = 6 + j5;
                                if (o2Var.e(j8) < 0) {
                                    j8 = 7 + j5;
                                    if (o2Var.e(j9) < 0) {
                                        j9 = 8 + j5;
                                        if (o2Var.e(j8) < 0) {
                                            j8 = 9 + j5;
                                            if (o2Var.e(j9) < 0) {
                                                long j10 = j5 + 10;
                                                if (o2Var.e(j8) >= 0) {
                                                    i5 = i6;
                                                    j7 = j10;
                                                }
                                            }
                                        }
                                    }
                                }
                                i5 = i6;
                            }
                            i5 = i6;
                        }
                        j7 = j9;
                    }
                    j7 = j8;
                }
                this.f734l = j7;
                return i5;
            }
        }
        return (int) J();
    }

    public final long I() {
        long j5;
        long j6;
        long j7;
        long j8 = this.f734l;
        if (this.f736n != j8) {
            long j9 = j8 + 1;
            o2 o2Var = p2.c;
            byte e6 = o2Var.e(j8);
            if (e6 >= 0) {
                this.f734l++;
                return e6;
            } else if (this.f736n - this.f734l >= 10) {
                long j10 = 2 + j8;
                int e7 = (o2Var.e(j9) << 7) ^ e6;
                if (e7 < 0) {
                    j5 = e7 ^ (-128);
                } else {
                    long j11 = 3 + j8;
                    int e8 = (o2Var.e(j10) << 14) ^ e7;
                    if (e8 >= 0) {
                        j5 = e8 ^ 16256;
                    } else {
                        long j12 = 4 + j8;
                        int e9 = e8 ^ (o2Var.e(j11) << 21);
                        if (e9 < 0) {
                            j5 = (-2080896) ^ e9;
                            j10 = j12;
                        } else {
                            long j13 = 5 + j8;
                            long e10 = (o2Var.e(j12) << 28) ^ e9;
                            if (e10 >= 0) {
                                j7 = 266354560;
                            } else {
                                j11 = 6 + j8;
                                long e11 = e10 ^ (o2Var.e(j13) << 35);
                                if (e11 < 0) {
                                    j6 = -34093383808L;
                                } else {
                                    j13 = 7 + j8;
                                    e10 = e11 ^ (o2Var.e(j11) << 42);
                                    if (e10 >= 0) {
                                        j7 = 4363953127296L;
                                    } else {
                                        j11 = 8 + j8;
                                        e11 = e10 ^ (o2Var.e(j13) << 49);
                                        if (e11 < 0) {
                                            j6 = -558586000294016L;
                                        } else {
                                            j13 = 9 + j8;
                                            long e12 = (e11 ^ (o2Var.e(j11) << 56)) ^ 71499008037633920L;
                                            if (e12 < 0) {
                                                long j14 = j8 + 10;
                                                if (o2Var.e(j13) >= 0) {
                                                    j5 = e12;
                                                    j10 = j14;
                                                }
                                            } else {
                                                j5 = e12;
                                                j10 = j13;
                                            }
                                        }
                                    }
                                }
                                j5 = j6 ^ e11;
                            }
                            j5 = j7 ^ e10;
                            j10 = j13;
                        }
                    }
                    j10 = j11;
                }
                this.f734l = j10;
                return j5;
            }
        }
        return J();
    }

    public final long J() {
        long j5 = 0;
        for (int i5 = 0; i5 < 64; i5 += 7) {
            byte D = D();
            j5 |= (D & Byte.MAX_VALUE) << i5;
            if ((D & 128) == 0) {
                return j5;
            }
        }
        throw q0.e();
    }

    public final int K() {
        return (int) (((this.f729g - this.f733k) - this.f734l) + this.f735m);
    }

    public final void L(int i5) {
        if (i5 >= 0 && i5 <= ((this.f729g - this.f733k) - this.f734l) + this.f735m) {
            while (i5 > 0) {
                if (C() == 0) {
                    if (this.f727e.hasNext()) {
                        M();
                    } else {
                        throw q0.h();
                    }
                }
                int min = Math.min(i5, (int) C());
                i5 -= min;
                this.f734l += min;
            }
        } else if (i5 < 0) {
            throw q0.f();
        } else {
            throw q0.h();
        }
    }

    public final void M() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f727e.next();
        this.f728f = byteBuffer;
        this.f733k += (int) (this.f734l - this.f735m);
        long position = byteBuffer.position();
        this.f734l = position;
        this.f735m = position;
        this.f736n = this.f728f.limit();
        long j5 = p2.c.j(p2.f742g, this.f728f);
        this.f734l += j5;
        this.f735m += j5;
        this.f736n += j5;
    }

    @Override // com.google.protobuf.r
    public final void a(int i5) {
        if (this.f732j != i5) {
            throw q0.a();
        }
    }

    @Override // com.google.protobuf.r
    public final int d() {
        return (int) ((this.f733k + this.f734l) - this.f735m);
    }

    @Override // com.google.protobuf.r
    public final boolean e() {
        return (((long) this.f733k) + this.f734l) - this.f735m == ((long) this.f729g);
    }

    @Override // com.google.protobuf.r
    public final void g(int i5) {
        this.f731i = i5;
        int i6 = this.f729g + this.f730h;
        this.f729g = i6;
        if (i6 <= i5) {
            this.f730h = 0;
            return;
        }
        int i7 = i6 - i5;
        this.f730h = i7;
        this.f729g = i6 - i7;
    }

    @Override // com.google.protobuf.r
    public final int h(int i5) {
        if (i5 >= 0) {
            int d6 = d() + i5;
            int i6 = this.f731i;
            if (d6 <= i6) {
                this.f731i = d6;
                int i7 = this.f729g + this.f730h;
                this.f729g = i7;
                if (i7 > d6) {
                    int i8 = i7 - d6;
                    this.f730h = i8;
                    this.f729g = i7 - i8;
                } else {
                    this.f730h = 0;
                }
                return i6;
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
        if (H > 0) {
            long j5 = H;
            long j6 = this.f736n;
            long j7 = this.f734l;
            if (j5 <= j6 - j7) {
                byte[] bArr = new byte[H];
                p2.c.c(j7, bArr, 0L, j5);
                this.f734l += j5;
                m mVar = n.f712d;
                return new m(bArr);
            }
        }
        if (H > 0 && H <= K()) {
            byte[] bArr2 = new byte[H];
            E(bArr2, H);
            m mVar2 = n.f712d;
            return new m(bArr2);
        } else if (H == 0) {
            return n.f712d;
        } else {
            if (H < 0) {
                throw q0.f();
            }
            throw q0.h();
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
        int H = H();
        if (H > 0) {
            long j5 = H;
            long j6 = this.f736n;
            long j7 = this.f734l;
            if (j5 <= j6 - j7) {
                byte[] bArr = new byte[H];
                p2.c.c(j7, bArr, 0L, j5);
                String str = new String(bArr, o0.f724a);
                this.f734l += j5;
                return str;
            }
        }
        if (H > 0 && H <= K()) {
            byte[] bArr2 = new byte[H];
            E(bArr2, H);
            return new String(bArr2, o0.f724a);
        } else if (H == 0) {
            return "";
        } else {
            if (H < 0) {
                throw q0.f();
            }
            throw q0.h();
        }
    }

    @Override // com.google.protobuf.r
    public final String w() {
        int H = H();
        if (H > 0) {
            long j5 = H;
            long j6 = this.f736n;
            long j7 = this.f734l;
            if (j5 <= j6 - j7) {
                String b6 = s2.b((int) (j7 - this.f735m), this.f728f, H);
                this.f734l += j5;
                return b6;
            }
        }
        if (H >= 0 && H <= K()) {
            byte[] bArr = new byte[H];
            E(bArr, H);
            return s2.f785a.T(bArr, 0, H);
        } else if (H == 0) {
            return "";
        } else {
            if (H <= 0) {
                throw q0.f();
            }
            throw q0.h();
        }
    }

    @Override // com.google.protobuf.r
    public final int x() {
        if (e()) {
            this.f732j = 0;
            return 0;
        }
        int H = H();
        this.f732j = H;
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
