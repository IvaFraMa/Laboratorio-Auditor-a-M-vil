package e2;

import com.google.protobuf.o0;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.Iterator;
import m2.d0;
import u1.i0;
import u1.j0;
import v3.y1;
import v3.z1;
/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a  reason: collision with root package name */
    public static final o.c f1098a;

    static {
        new SecureRandom();
        f1098a = new o.c(13);
    }

    public static Object a(Iterator it) {
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static int b(byte[] bArr, byte[] bArr2) {
        int min = Math.min(bArr.length, bArr2.length);
        for (int i5 = 0; i5 < min; i5++) {
            int i6 = bArr[i5] & 255;
            int i7 = bArr2[i5] & 255;
            if (i6 < i7) {
                return -1;
            }
            if (i6 > i7) {
                return 1;
            }
        }
        return d(bArr.length, bArr2.length);
    }

    public static int c(com.google.protobuf.n nVar, com.google.protobuf.n nVar2) {
        int min = Math.min(nVar.size(), nVar2.size());
        for (int i5 = 0; i5 < min; i5++) {
            int h5 = nVar.h(i5) & 255;
            int h6 = nVar2.h(i5) & 255;
            if (h5 < h6) {
                return -1;
            }
            if (h5 > h6) {
                return 1;
            }
        }
        return d(nVar.size(), nVar2.size());
    }

    public static int d(int i5, int i6) {
        if (i5 < i6) {
            return -1;
        }
        return i5 > i6 ? 1 : 0;
    }

    public static int e(double d6, long j5) {
        if (Double.isNaN(d6) || d6 < -9.223372036854776E18d) {
            return -1;
        }
        if (d6 >= 9.223372036854776E18d) {
            return 1;
        }
        int compare = Long.compare((long) d6, j5);
        if (compare == 0) {
            return d0.o(d6, j5);
        }
        return compare;
    }

    public static int f(String str, String str2) {
        int i5 = 0;
        while (i5 < str.length() && i5 < str2.length()) {
            int codePointAt = str.codePointAt(i5);
            int codePointAt2 = str2.codePointAt(i5);
            if (codePointAt != codePointAt2) {
                if (codePointAt < 128 && codePointAt2 < 128) {
                    return Integer.compare(codePointAt, codePointAt2);
                }
                String substring = str.substring(i5, Character.charCount(str.codePointAt(i5)) + i5);
                com.google.protobuf.m mVar = com.google.protobuf.n.f712d;
                Charset charset = o0.f724a;
                int c = c(new com.google.protobuf.m(substring.getBytes(charset)), new com.google.protobuf.m(str2.substring(i5, Character.charCount(str2.codePointAt(i5)) + i5).getBytes(charset)));
                if (c != 0) {
                    return c;
                }
                return Integer.compare(codePointAt, codePointAt2);
            }
            i5 += Character.charCount(codePointAt);
        }
        return Integer.compare(str.length(), str2.length());
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001b, code lost:
        if (r4 > 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x001e, code lost:
        if (r0 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0021, code lost:
        r2 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0029 A[EDGE_INSN: B:22:0x0029->B:25:0x0000 ?: BREAK  ] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void g(java.util.Iterator r5, java.util.Iterator r6, java.util.Comparator r7, e2.i r8, e2.i r9) {
        /*
        L0:
            java.lang.Object r0 = a(r5)
        L4:
            java.lang.Object r1 = a(r6)
        L8:
            if (r0 != 0) goto Le
            if (r1 == 0) goto Ld
            goto Le
        Ld:
            return
        Le:
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L1e
            if (r1 == 0) goto L1e
            int r4 = r7.compare(r0, r1)
            if (r4 >= 0) goto L1b
            goto L23
        L1b:
            if (r4 <= 0) goto L22
            goto L21
        L1e:
            if (r0 == 0) goto L21
            goto L23
        L21:
            r2 = 1
        L22:
            r3 = 0
        L23:
            if (r2 == 0) goto L29
            r8.accept(r1)
            goto L4
        L29:
            if (r3 == 0) goto L0
            r9.accept(r0)
            java.lang.Object r0 = a(r5)
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: e2.s.g(java.util.Iterator, java.util.Iterator, java.util.Comparator, e2.i, e2.i):void");
    }

    public static j0 h(y1 y1Var) {
        y1Var.getClass();
        z1 z1Var = new z1(y1Var);
        return new j0(z1Var.getMessage(), (i0) i0.f3042o.get(y1Var.f3326a.c, i0.f3033f), z1Var);
    }

    public static StringBuilder i(CharSequence charSequence, int i5, String str) {
        StringBuilder sb = new StringBuilder();
        if (i5 != 0) {
            sb.append(charSequence);
            for (int i6 = 1; i6 < i5; i6++) {
                sb.append((CharSequence) str);
                sb.append(charSequence);
            }
        }
        return sb;
    }

    public static String j(com.google.protobuf.n nVar) {
        int size = nVar.size();
        StringBuilder sb = new StringBuilder(size * 2);
        for (int i5 = 0; i5 < size; i5++) {
            byte h5 = nVar.h(i5);
            sb.append(Character.forDigit((h5 & 255) >>> 4, 16));
            sb.append(Character.forDigit(h5 & 15, 16));
        }
        return sb.toString();
    }
}
