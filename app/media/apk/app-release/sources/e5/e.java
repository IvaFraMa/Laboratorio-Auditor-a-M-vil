package e5;

import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
/* loaded from: classes.dex */
public final class e implements g, f, Cloneable, ByteChannel {
    public l c;

    /* renamed from: d  reason: collision with root package name */
    public long f1197d;

    public final h B() {
        long j5 = this.f1197d;
        if (j5 <= 2147483647L) {
            return O((int) j5);
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f1197d).toString());
    }

    @Override // e5.g
    public final void D(long j5) {
        if (this.f1197d < j5) {
            throw new EOFException();
        }
    }

    @Override // e5.g
    public final e F() {
        return this;
    }

    @Override // e5.f
    public final /* bridge */ /* synthetic */ f G(int i5) {
        R(i5);
        return this;
    }

    @Override // e5.g
    public final byte M() {
        if (this.f1197d != 0) {
            l lVar = this.c;
            h4.i.d(lVar);
            int i5 = lVar.f1207b;
            int i6 = lVar.c;
            int i7 = i5 + 1;
            byte b6 = lVar.f1206a[i5];
            this.f1197d--;
            if (i7 == i6) {
                this.c = lVar.a();
                m.a(lVar);
            } else {
                lVar.f1207b = i7;
            }
            return b6;
        }
        throw new EOFException();
    }

    public final h O(int i5) {
        if (i5 == 0) {
            return h.f1198f;
        }
        h4.i.h(this.f1197d, 0L, i5);
        l lVar = this.c;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i7 < i5) {
            h4.i.d(lVar);
            int i9 = lVar.c;
            int i10 = lVar.f1207b;
            if (i9 != i10) {
                i7 += i9 - i10;
                i8++;
                lVar = lVar.f1210f;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        byte[][] bArr = new byte[i8];
        int[] iArr = new int[i8 * 2];
        l lVar2 = this.c;
        int i11 = 0;
        while (i6 < i5) {
            h4.i.d(lVar2);
            bArr[i11] = lVar2.f1206a;
            i6 += lVar2.c - lVar2.f1207b;
            iArr[i11] = Math.min(i6, i5);
            iArr[i11 + i8] = lVar2.f1207b;
            lVar2.f1208d = true;
            i11++;
            lVar2 = lVar2.f1210f;
        }
        return new n(bArr, iArr);
    }

    public final l P(int i5) {
        if (i5 < 1 || i5 > 8192) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        l lVar = this.c;
        if (lVar == null) {
            l b6 = m.b();
            this.c = b6;
            b6.f1211g = b6;
            b6.f1210f = b6;
            return b6;
        }
        l lVar2 = lVar.f1211g;
        h4.i.d(lVar2);
        if (lVar2.c + i5 > 8192 || !lVar2.f1209e) {
            l b7 = m.b();
            lVar2.b(b7);
            return b7;
        }
        return lVar2;
    }

    public final void Q(byte[] bArr, int i5, int i6) {
        h4.i.g(bArr, "source");
        long j5 = i6;
        h4.i.h(bArr.length, i5, j5);
        int i7 = i6 + i5;
        while (i5 < i7) {
            l P = P(1);
            int min = Math.min(i7 - i5, 8192 - P.c);
            int i8 = i5 + min;
            h4.h.Z(P.c, i5, i8, bArr, P.f1206a);
            P.c += min;
            i5 = i8;
        }
        this.f1197d += j5;
    }

    public final void R(int i5) {
        l P = P(1);
        int i6 = P.c;
        P.c = i6 + 1;
        P.f1206a[i6] = (byte) i5;
        this.f1197d++;
    }

    public final void S(int i5) {
        l P = P(4);
        int i6 = P.c;
        byte[] bArr = P.f1206a;
        bArr[i6] = (byte) ((i5 >>> 24) & 255);
        bArr[i6 + 1] = (byte) ((i5 >>> 16) & 255);
        bArr[i6 + 2] = (byte) ((i5 >>> 8) & 255);
        bArr[i6 + 3] = (byte) (i5 & 255);
        P.c = i6 + 4;
        this.f1197d += 4;
    }

    public final void T(int i5) {
        l P = P(2);
        int i6 = P.c;
        byte[] bArr = P.f1206a;
        bArr[i6] = (byte) ((i5 >>> 8) & 255);
        bArr[i6 + 1] = (byte) (i5 & 255);
        P.c = i6 + 2;
        this.f1197d += 2;
    }

    public final void U(int i5, String str) {
        char charAt;
        long j5;
        long j6;
        char c;
        h4.i.g(str, "string");
        if (i5 >= 0) {
            if (i5 <= str.length()) {
                int i6 = 0;
                while (i6 < i5) {
                    char charAt2 = str.charAt(i6);
                    if (charAt2 < 128) {
                        l P = P(1);
                        int i7 = P.c - i6;
                        int min = Math.min(i5, 8192 - i7);
                        int i8 = i6 + 1;
                        byte[] bArr = P.f1206a;
                        bArr[i6 + i7] = (byte) charAt2;
                        while (true) {
                            i6 = i8;
                            if (i6 >= min || (charAt = str.charAt(i6)) >= 128) {
                                break;
                            }
                            i8 = i6 + 1;
                            bArr[i6 + i7] = (byte) charAt;
                        }
                        int i9 = P.c;
                        int i10 = (i7 + i6) - i9;
                        P.c = i9 + i10;
                        this.f1197d += i10;
                    } else {
                        if (charAt2 < 2048) {
                            l P2 = P(2);
                            int i11 = P2.c;
                            byte[] bArr2 = P2.f1206a;
                            bArr2[i11] = (byte) ((charAt2 >> 6) | 192);
                            bArr2[i11 + 1] = (byte) ((charAt2 & '?') | 128);
                            P2.c = i11 + 2;
                            j5 = this.f1197d;
                            j6 = 2;
                        } else if (charAt2 >= 55296 && charAt2 <= 57343) {
                            int i12 = i6 + 1;
                            if (i12 < i5) {
                                c = str.charAt(i12);
                            } else {
                                c = 0;
                            }
                            if (charAt2 <= 56319 && 56320 <= c && c < 57344) {
                                int i13 = (((charAt2 & 1023) << 10) | (c & 1023)) + 65536;
                                l P3 = P(4);
                                int i14 = P3.c;
                                byte[] bArr3 = P3.f1206a;
                                bArr3[i14] = (byte) ((i13 >> 18) | 240);
                                bArr3[i14 + 1] = (byte) (((i13 >> 12) & 63) | 128);
                                bArr3[i14 + 2] = (byte) (((i13 >> 6) & 63) | 128);
                                bArr3[i14 + 3] = (byte) ((i13 & 63) | 128);
                                P3.c = i14 + 4;
                                this.f1197d += 4;
                                i6 += 2;
                            } else {
                                R(63);
                                i6 = i12;
                            }
                        } else {
                            l P4 = P(3);
                            int i15 = P4.c;
                            byte[] bArr4 = P4.f1206a;
                            bArr4[i15] = (byte) ((charAt2 >> '\f') | 224);
                            bArr4[i15 + 1] = (byte) ((63 & (charAt2 >> 6)) | 128);
                            bArr4[i15 + 2] = (byte) ((charAt2 & '?') | 128);
                            P4.c = i15 + 3;
                            j5 = this.f1197d;
                            j6 = 3;
                        }
                        this.f1197d = j5 + j6;
                        i6++;
                    }
                }
                return;
            }
            StringBuilder p = a2.l.p("endIndex > string.length: ", i5, " > ");
            p.append(str.length());
            throw new IllegalArgumentException(p.toString().toString());
        }
        throw new IllegalArgumentException(("endIndex < beginIndex: " + i5 + " < 0").toString());
    }

    public final void V(String str) {
        h4.i.g(str, "string");
        U(str.length(), str);
    }

    public final long a() {
        long j5 = this.f1197d;
        if (j5 == 0) {
            return 0L;
        }
        l lVar = this.c;
        h4.i.d(lVar);
        l lVar2 = lVar.f1211g;
        h4.i.d(lVar2);
        int i5 = lVar2.c;
        if (i5 < 8192 && lVar2.f1209e) {
            j5 -= i5 - lVar2.f1207b;
        }
        return j5;
    }

    public final byte b(long j5) {
        h4.i.h(this.f1197d, j5, 1L);
        l lVar = this.c;
        if (lVar != null) {
            long j6 = this.f1197d;
            if (j6 - j5 < j5) {
                while (j6 > j5) {
                    lVar = lVar.f1211g;
                    h4.i.d(lVar);
                    j6 -= lVar.c - lVar.f1207b;
                }
                return lVar.f1206a[(int) ((lVar.f1207b + j5) - j6)];
            }
            long j7 = 0;
            while (true) {
                int i5 = lVar.c;
                int i6 = lVar.f1207b;
                long j8 = (i5 - i6) + j7;
                if (j8 <= j5) {
                    lVar = lVar.f1210f;
                    h4.i.d(lVar);
                    j7 = j8;
                } else {
                    return lVar.f1206a[(int) ((i6 + j5) - j7)];
                }
            }
        } else {
            h4.i.d(null);
            throw null;
        }
    }

    @Override // e5.f
    public final f c(byte[] bArr) {
        h4.i.g(bArr, "source");
        Q(bArr, 0, bArr.length);
        return this;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [e5.e, java.lang.Object] */
    public final Object clone() {
        ?? obj = new Object();
        if (this.f1197d != 0) {
            l lVar = this.c;
            h4.i.d(lVar);
            l c = lVar.c();
            obj.c = c;
            c.f1211g = c;
            c.f1210f = c;
            for (l lVar2 = lVar.f1210f; lVar2 != lVar; lVar2 = lVar2.f1210f) {
                l lVar3 = c.f1211g;
                h4.i.d(lVar3);
                h4.i.d(lVar2);
                lVar3.b(lVar2.c());
            }
            obj.f1197d = this.f1197d;
        }
        return obj;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, e5.o
    public final void close() {
    }

    public final int d(byte[] bArr, int i5, int i6) {
        h4.i.g(bArr, "sink");
        h4.i.h(bArr.length, i5, i6);
        l lVar = this.c;
        if (lVar == null) {
            return -1;
        }
        int min = Math.min(i6, lVar.c - lVar.f1207b);
        int i7 = lVar.f1207b;
        h4.h.Z(i5, i7, i7 + min, lVar.f1206a, bArr);
        int i8 = lVar.f1207b + min;
        lVar.f1207b = i8;
        this.f1197d -= min;
        if (i8 == lVar.c) {
            this.c = lVar.a();
            m.a(lVar);
        }
        return min;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof e) {
                long j5 = this.f1197d;
                e eVar = (e) obj;
                if (j5 == eVar.f1197d) {
                    if (j5 != 0) {
                        l lVar = this.c;
                        h4.i.d(lVar);
                        l lVar2 = eVar.c;
                        h4.i.d(lVar2);
                        int i5 = lVar.f1207b;
                        int i6 = lVar2.f1207b;
                        long j6 = 0;
                        while (j6 < this.f1197d) {
                            long min = Math.min(lVar.c - i5, lVar2.c - i6);
                            long j7 = 0;
                            while (j7 < min) {
                                int i7 = i5 + 1;
                                byte b6 = lVar.f1206a[i5];
                                int i8 = i6 + 1;
                                if (b6 == lVar2.f1206a[i6]) {
                                    j7++;
                                    i6 = i8;
                                    i5 = i7;
                                }
                            }
                            if (i5 == lVar.c) {
                                l lVar3 = lVar.f1210f;
                                h4.i.d(lVar3);
                                i5 = lVar3.f1207b;
                                lVar = lVar3;
                            }
                            if (i6 == lVar2.c) {
                                lVar2 = lVar2.f1210f;
                                h4.i.d(lVar2);
                                i6 = lVar2.f1207b;
                            }
                            j6 += min;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // e5.f, e5.o, java.io.Flushable
    public final void flush() {
    }

    public final int hashCode() {
        l lVar = this.c;
        if (lVar == null) {
            return 0;
        }
        int i5 = 1;
        do {
            int i6 = lVar.c;
            for (int i7 = lVar.f1207b; i7 < i6; i7++) {
                i5 = (i5 * 31) + lVar.f1206a[i7];
            }
            lVar = lVar.f1210f;
            h4.i.d(lVar);
        } while (lVar != this.c);
        return i5;
    }

    @Override // e5.g
    public final h i(long j5) {
        if (j5 >= 0 && j5 <= 2147483647L) {
            if (this.f1197d >= j5) {
                if (j5 >= 4096) {
                    h O = O((int) j5);
                    l(j5);
                    return O;
                }
                return new h(p(j5));
            }
            throw new EOFException();
        }
        throw new IllegalArgumentException(("byteCount: " + j5).toString());
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // e5.g
    public final void l(long j5) {
        while (j5 > 0) {
            l lVar = this.c;
            if (lVar != null) {
                int min = (int) Math.min(j5, lVar.c - lVar.f1207b);
                long j6 = min;
                this.f1197d -= j6;
                j5 -= j6;
                int i5 = lVar.f1207b + min;
                lVar.f1207b = i5;
                if (i5 == lVar.c) {
                    this.c = lVar.a();
                    m.a(lVar);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    @Override // e5.g
    public final short n() {
        if (this.f1197d >= 2) {
            l lVar = this.c;
            h4.i.d(lVar);
            int i5 = lVar.f1207b;
            int i6 = lVar.c;
            if (i6 - i5 < 2) {
                return (short) (((M() & 255) << 8) | (M() & 255));
            }
            int i7 = i5 + 1;
            byte[] bArr = lVar.f1206a;
            int i8 = i5 + 2;
            int i9 = (bArr[i7] & 255) | ((bArr[i5] & 255) << 8);
            this.f1197d -= 2;
            if (i8 == i6) {
                this.c = lVar.a();
                m.a(lVar);
            } else {
                lVar.f1207b = i8;
            }
            return (short) i9;
        }
        throw new EOFException();
    }

    @Override // e5.f
    public final /* bridge */ /* synthetic */ f o(int i5) {
        T(i5);
        return this;
    }

    public final byte[] p(long j5) {
        if (j5 >= 0 && j5 <= 2147483647L) {
            if (this.f1197d >= j5) {
                int i5 = (int) j5;
                byte[] bArr = new byte[i5];
                int i6 = 0;
                while (i6 < i5) {
                    int d6 = d(bArr, i6, i5 - i6);
                    if (d6 != -1) {
                        i6 += d6;
                    } else {
                        throw new EOFException();
                    }
                }
                return bArr;
            }
            throw new EOFException();
        }
        throw new IllegalArgumentException(("byteCount: " + j5).toString());
    }

    public final String q(long j5, Charset charset) {
        h4.i.g(charset, "charset");
        int i5 = (j5 > 0L ? 1 : (j5 == 0L ? 0 : -1));
        if (i5 < 0 || j5 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j5).toString());
        } else if (this.f1197d >= j5) {
            if (i5 == 0) {
                return "";
            }
            l lVar = this.c;
            h4.i.d(lVar);
            int i6 = lVar.f1207b;
            if (i6 + j5 > lVar.c) {
                return new String(p(j5), charset);
            }
            int i7 = (int) j5;
            String str = new String(lVar.f1206a, i6, i7, charset);
            int i8 = lVar.f1207b + i7;
            lVar.f1207b = i8;
            this.f1197d -= j5;
            if (i8 == lVar.c) {
                this.c = lVar.a();
                m.a(lVar);
            }
            return str;
        } else {
            throw new EOFException();
        }
    }

    @Override // e5.g
    public final int r() {
        if (this.f1197d >= 4) {
            l lVar = this.c;
            h4.i.d(lVar);
            int i5 = lVar.f1207b;
            int i6 = lVar.c;
            if (i6 - i5 < 4) {
                return ((M() & 255) << 24) | ((M() & 255) << 16) | ((M() & 255) << 8) | (M() & 255);
            }
            byte[] bArr = lVar.f1206a;
            int i7 = ((bArr[i5 + 1] & 255) << 16) | ((bArr[i5] & 255) << 24);
            int i8 = i5 + 3;
            int i9 = i5 + 4;
            int i10 = i7 | ((bArr[i5 + 2] & 255) << 8) | (bArr[i8] & 255);
            this.f1197d -= 4;
            if (i9 == i6) {
                this.c = lVar.a();
                m.a(lVar);
            } else {
                lVar.f1207b = i9;
            }
            return i10;
        }
        throw new EOFException();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        h4.i.g(byteBuffer, "sink");
        l lVar = this.c;
        if (lVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), lVar.c - lVar.f1207b);
        byteBuffer.put(lVar.f1206a, lVar.f1207b, min);
        int i5 = lVar.f1207b + min;
        lVar.f1207b = i5;
        this.f1197d -= min;
        if (i5 == lVar.c) {
            this.c = lVar.a();
            m.a(lVar);
        }
        return min;
    }

    @Override // e5.o
    public final void s(e eVar, long j5) {
        l lVar;
        l lVar2;
        l b6;
        int i5;
        h4.i.g(eVar, "source");
        if (eVar != this) {
            h4.i.h(eVar.f1197d, 0L, j5);
            while (j5 > 0) {
                l lVar3 = eVar.c;
                h4.i.d(lVar3);
                int i6 = lVar3.c;
                h4.i.d(eVar.c);
                int i7 = 0;
                if (j5 < i6 - lVar.f1207b) {
                    l lVar4 = this.c;
                    if (lVar4 != null) {
                        lVar2 = lVar4.f1211g;
                    } else {
                        lVar2 = null;
                    }
                    if (lVar2 != null && lVar2.f1209e) {
                        long j6 = lVar2.c + j5;
                        if (lVar2.f1208d) {
                            i5 = 0;
                        } else {
                            i5 = lVar2.f1207b;
                        }
                        if (j6 - i5 <= 8192) {
                            l lVar5 = eVar.c;
                            h4.i.d(lVar5);
                            lVar5.d(lVar2, (int) j5);
                            eVar.f1197d -= j5;
                            this.f1197d += j5;
                            return;
                        }
                    }
                    l lVar6 = eVar.c;
                    h4.i.d(lVar6);
                    int i8 = (int) j5;
                    if (i8 > 0 && i8 <= lVar6.c - lVar6.f1207b) {
                        if (i8 >= 1024) {
                            b6 = lVar6.c();
                        } else {
                            b6 = m.b();
                            int i9 = lVar6.f1207b;
                            h4.h.Z(0, i9, i9 + i8, lVar6.f1206a, b6.f1206a);
                        }
                        b6.c = b6.f1207b + i8;
                        lVar6.f1207b += i8;
                        l lVar7 = lVar6.f1211g;
                        h4.i.d(lVar7);
                        lVar7.b(b6);
                        eVar.c = b6;
                    } else {
                        throw new IllegalArgumentException("byteCount out of range".toString());
                    }
                }
                l lVar8 = eVar.c;
                h4.i.d(lVar8);
                long j7 = lVar8.c - lVar8.f1207b;
                eVar.c = lVar8.a();
                l lVar9 = this.c;
                if (lVar9 == null) {
                    this.c = lVar8;
                    lVar8.f1211g = lVar8;
                    lVar8.f1210f = lVar8;
                } else {
                    l lVar10 = lVar9.f1211g;
                    h4.i.d(lVar10);
                    lVar10.b(lVar8);
                    l lVar11 = lVar8.f1211g;
                    if (lVar11 != lVar8) {
                        h4.i.d(lVar11);
                        if (lVar11.f1209e) {
                            int i10 = lVar8.c - lVar8.f1207b;
                            l lVar12 = lVar8.f1211g;
                            h4.i.d(lVar12);
                            int i11 = 8192 - lVar12.c;
                            l lVar13 = lVar8.f1211g;
                            h4.i.d(lVar13);
                            if (!lVar13.f1208d) {
                                l lVar14 = lVar8.f1211g;
                                h4.i.d(lVar14);
                                i7 = lVar14.f1207b;
                            }
                            if (i10 <= i11 + i7) {
                                l lVar15 = lVar8.f1211g;
                                h4.i.d(lVar15);
                                lVar8.d(lVar15, i10);
                                lVar8.a();
                                m.a(lVar8);
                            }
                        }
                    } else {
                        throw new IllegalStateException("cannot compact".toString());
                    }
                }
                eVar.f1197d -= j7;
                this.f1197d += j7;
                j5 -= j7;
            }
            return;
        }
        throw new IllegalArgumentException("source == this".toString());
    }

    @Override // e5.f
    public final /* bridge */ /* synthetic */ f t(int i5) {
        S(i5);
        return this;
    }

    public final String toString() {
        return B().toString();
    }

    @Override // e5.q
    public final long v(e eVar, long j5) {
        h4.i.g(eVar, "sink");
        if (j5 >= 0) {
            long j6 = this.f1197d;
            if (j6 == 0) {
                return -1L;
            }
            if (j5 > j6) {
                j5 = j6;
            }
            eVar.s(this, j5);
            return j5;
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j5).toString());
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        h4.i.g(byteBuffer, "source");
        int remaining = byteBuffer.remaining();
        int i5 = remaining;
        while (i5 > 0) {
            l P = P(1);
            int min = Math.min(i5, 8192 - P.c);
            byteBuffer.get(P.f1206a, P.c, min);
            i5 -= min;
            P.c += min;
        }
        this.f1197d += remaining;
        return remaining;
    }
}
