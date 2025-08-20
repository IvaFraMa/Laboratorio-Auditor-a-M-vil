package e5;

import java.io.Serializable;
import java.util.Arrays;
/* loaded from: classes.dex */
public class h implements Serializable, Comparable {

    /* renamed from: f  reason: collision with root package name */
    public static final h f1198f = new h(new byte[0]);
    public final byte[] c;

    /* renamed from: d  reason: collision with root package name */
    public transient int f1199d;

    /* renamed from: e  reason: collision with root package name */
    public transient String f1200e;

    public h(byte[] bArr) {
        h4.i.g(bArr, "data");
        this.c = bArr;
    }

    public static final h f(byte... bArr) {
        h4.i.g(bArr, "data");
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        h4.i.f(copyOf, "copyOf(this, size)");
        return new h(copyOf);
    }

    public String a() {
        byte[] bArr = a.f1186a;
        byte[] bArr2 = this.c;
        h4.i.g(bArr2, "<this>");
        h4.i.g(bArr, "map");
        byte[] bArr3 = new byte[((bArr2.length + 2) / 3) * 4];
        int length = bArr2.length - (bArr2.length % 3);
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            byte b6 = bArr2[i5];
            int i7 = i5 + 2;
            byte b7 = bArr2[i5 + 1];
            i5 += 3;
            byte b8 = bArr2[i7];
            bArr3[i6] = bArr[(b6 & 255) >> 2];
            bArr3[i6 + 1] = bArr[((b6 & 3) << 4) | ((b7 & 255) >> 4)];
            int i8 = i6 + 3;
            bArr3[i6 + 2] = bArr[((b7 & 15) << 2) | ((b8 & 255) >> 6)];
            i6 += 4;
            bArr3[i8] = bArr[b8 & 63];
        }
        int length2 = bArr2.length - length;
        if (length2 != 1) {
            if (length2 == 2) {
                int i9 = i5 + 1;
                byte b9 = bArr2[i5];
                byte b10 = bArr2[i9];
                bArr3[i6] = bArr[(b9 & 255) >> 2];
                bArr3[i6 + 1] = bArr[((b9 & 3) << 4) | ((b10 & 255) >> 4)];
                bArr3[i6 + 2] = bArr[(b10 & 15) << 2];
                bArr3[i6 + 3] = 61;
            }
        } else {
            byte b11 = bArr2[i5];
            bArr3[i6] = bArr[(b11 & 255) >> 2];
            bArr3[i6 + 1] = bArr[(b11 & 3) << 4];
            bArr3[i6 + 2] = 61;
            bArr3[i6 + 3] = 61;
        }
        return new String(bArr3, w4.a.f3383a);
    }

    public int b() {
        return this.c.length;
    }

    public String c() {
        byte[] bArr = this.c;
        char[] cArr = new char[bArr.length * 2];
        int i5 = 0;
        for (byte b6 : bArr) {
            int i6 = i5 + 1;
            char[] cArr2 = f5.b.f1278a;
            cArr[i5] = cArr2[(b6 >> 4) & 15];
            i5 += 2;
            cArr[i6] = cArr2[b6 & 15];
        }
        return new String(cArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c A[ORIG_RETURN, RETURN] */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int compareTo(java.lang.Object r10) {
        /*
            r9 = this;
            e5.h r10 = (e5.h) r10
            java.lang.String r0 = "other"
            h4.i.g(r10, r0)
            int r0 = r9.b()
            int r1 = r10.b()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = 0
        L15:
            r5 = 1
            r6 = -1
            if (r4 >= r2) goto L30
            byte r7 = r9.e(r4)
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r8 = r10.e(r4)
            r8 = r8 & 255(0xff, float:3.57E-43)
            if (r7 != r8) goto L2a
            int r4 = r4 + 1
            goto L15
        L2a:
            if (r7 >= r8) goto L2e
        L2c:
            r3 = -1
            goto L36
        L2e:
            r3 = 1
            goto L36
        L30:
            if (r0 != r1) goto L33
            goto L36
        L33:
            if (r0 >= r1) goto L2e
            goto L2c
        L36:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: e5.h.compareTo(java.lang.Object):int");
    }

    public byte[] d() {
        return this.c;
    }

    public byte e(int i5) {
        return this.c[i5];
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            int b6 = hVar.b();
            byte[] bArr = this.c;
            if (b6 == bArr.length && hVar.g(0, 0, bArr.length, bArr)) {
                return true;
            }
        }
        return false;
    }

    public boolean g(int i5, int i6, int i7, byte[] bArr) {
        h4.i.g(bArr, "other");
        if (i5 >= 0) {
            byte[] bArr2 = this.c;
            if (i5 <= bArr2.length - i7 && i6 >= 0 && i6 <= bArr.length - i7 && h4.i.c(i5, i6, i7, bArr2, bArr)) {
                return true;
            }
        }
        return false;
    }

    public boolean h(h hVar, int i5) {
        return hVar.g(0, 0, i5, this.c);
    }

    public int hashCode() {
        int i5 = this.f1199d;
        if (i5 == 0) {
            int hashCode = Arrays.hashCode(this.c);
            this.f1199d = hashCode;
            return hashCode;
        }
        return i5;
    }

    public h i() {
        int i5 = 0;
        while (true) {
            byte[] bArr = this.c;
            if (i5 >= bArr.length) {
                return this;
            }
            byte b6 = bArr[i5];
            if (b6 >= 65 && b6 <= 90) {
                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                h4.i.f(copyOf, "copyOf(this, size)");
                copyOf[i5] = (byte) (b6 + 32);
                for (int i6 = i5 + 1; i6 < copyOf.length; i6++) {
                    byte b7 = copyOf[i6];
                    if (b7 >= 65 && b7 <= 90) {
                        copyOf[i6] = (byte) (b7 + 32);
                    }
                }
                return new h(copyOf);
            }
            i5++;
        }
    }

    public byte[] j() {
        byte[] bArr = this.c;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        h4.i.f(copyOf, "copyOf(this, size)");
        return copyOf;
    }

    public final String k() {
        String str = this.f1200e;
        if (str == null) {
            byte[] d6 = d();
            h4.i.g(d6, "<this>");
            String str2 = new String(d6, w4.a.f3383a);
            this.f1200e = str2;
            return str2;
        }
        return str;
    }

    public void l(e eVar, int i5) {
        h4.i.g(eVar, "buffer");
        eVar.Q(this.c, 0, i5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x0120, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0124, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0130, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x015c, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0163, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x016a, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x019b, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x019e, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x01a1, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x01a4, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x007a, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x008b, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00b6, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00c8, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00e8, code lost:
        if (r6 == 64) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x00f0, code lost:
        if (r6 == 64) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e5.h.toString():java.lang.String");
    }
}
