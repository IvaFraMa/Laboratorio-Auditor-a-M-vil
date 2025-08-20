package w4;

import h4.i;
import java.util.Collection;
import java.util.Iterator;
/* loaded from: classes.dex */
public abstract class d extends c {
    public static final int H(CharSequence charSequence) {
        i.g(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:?, code lost:
        return r11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int I(java.lang.CharSequence r9, java.lang.String r10, int r11, boolean r12) {
        /*
            java.lang.String r0 = "string"
            h4.i.g(r10, r0)
            if (r12 != 0) goto L14
            boolean r0 = r9 instanceof java.lang.String
            if (r0 != 0) goto Lc
            goto L14
        Lc:
            java.lang.String r9 = (java.lang.String) r9
            int r9 = r9.indexOf(r10, r11)
            goto L9a
        L14:
            int r0 = r9.length()
            t4.c r1 = new t4.c
            r2 = 0
            if (r11 >= 0) goto L1e
            r11 = 0
        L1e:
            int r3 = r9.length()
            if (r0 <= r3) goto L25
            r0 = r3
        L25:
            r3 = 1
            r1.<init>(r11, r0, r3)
            boolean r0 = r9 instanceof java.lang.String
            int r1 = r1.f2951d
            if (r0 == 0) goto L52
            if (r11 <= r1) goto L33
            goto L99
        L33:
            r6 = r9
            java.lang.String r6 = (java.lang.String) r6
            int r8 = r10.length()
            r5 = 0
            if (r12 != 0) goto L42
            boolean r0 = r10.regionMatches(r5, r6, r11, r8)
            goto L49
        L42:
            r3 = r10
            r4 = r12
            r7 = r11
            boolean r0 = r3.regionMatches(r4, r5, r6, r7, r8)
        L49:
            if (r0 == 0) goto L4d
        L4b:
            r9 = r11
            goto L9a
        L4d:
            if (r11 == r1) goto L99
            int r11 = r11 + 1
            goto L33
        L52:
            if (r11 <= r1) goto L55
            goto L99
        L55:
            int r0 = r10.length()
            if (r11 < 0) goto L94
            int r3 = r10.length()
            int r3 = r3 - r0
            if (r3 < 0) goto L94
            int r3 = r9.length()
            int r3 = r3 - r0
            if (r11 <= r3) goto L6a
            goto L94
        L6a:
            r3 = 0
        L6b:
            if (r3 >= r0) goto L4b
            char r4 = r10.charAt(r3)
            int r5 = r11 + r3
            char r5 = r9.charAt(r5)
            if (r4 != r5) goto L7a
            goto L91
        L7a:
            if (r12 != 0) goto L7d
            goto L94
        L7d:
            char r4 = java.lang.Character.toUpperCase(r4)
            char r5 = java.lang.Character.toUpperCase(r5)
            if (r4 == r5) goto L91
            char r4 = java.lang.Character.toLowerCase(r4)
            char r5 = java.lang.Character.toLowerCase(r5)
            if (r4 != r5) goto L94
        L91:
            int r3 = r3 + 1
            goto L6b
        L94:
            if (r11 == r1) goto L99
            int r11 = r11 + 1
            goto L55
        L99:
            r9 = -1
        L9a:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: w4.d.I(java.lang.CharSequence, java.lang.String, int, boolean):int");
    }

    public static /* synthetic */ int J(CharSequence charSequence, String str, boolean z5, int i5) {
        if ((i5 & 4) != 0) {
            z5 = false;
        }
        return I(charSequence, str, 0, z5);
    }

    public static boolean K(CharSequence charSequence) {
        i.g(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return true;
        }
        t4.a aVar = new t4.a(0, charSequence.length() - 1, 1);
        if ((aVar instanceof Collection) && ((Collection) aVar).isEmpty()) {
            return true;
        }
        Iterator it = aVar.iterator();
        while (((t4.b) it).f2954e) {
            char charAt = charSequence.charAt(((t4.b) it).b());
            if (!Character.isWhitespace(charAt) && !Character.isSpaceChar(charAt)) {
                return false;
            }
        }
        return true;
    }

    public static String L(String str, String str2, String str3) {
        int I = I(str, str2, 0, false);
        if (I >= 0) {
            int length = str2.length();
            int i5 = 1;
            if (length >= 1) {
                i5 = length;
            }
            int length2 = str3.length() + (str.length() - length);
            if (length2 >= 0) {
                StringBuilder sb = new StringBuilder(length2);
                int i6 = 0;
                do {
                    sb.append((CharSequence) str, i6, I);
                    sb.append(str3);
                    i6 = I + length;
                    if (I >= str.length()) {
                        break;
                    }
                    I = I(str, str2, I + i5, false);
                } while (I > 0);
                sb.append((CharSequence) str, i6, str.length());
                String sb2 = sb.toString();
                i.f(sb2, "toString(...)");
                return sb2;
            }
            throw new OutOfMemoryError();
        }
        return str;
    }

    public static String M(String str, String str2) {
        i.g(str2, "delimiter");
        int J = J(str, str2, false, 6);
        if (J != -1) {
            String substring = str.substring(str2.length() + J, str.length());
            i.f(substring, "substring(...)");
            return substring;
        }
        return str;
    }

    public static String N(String str) {
        i.g(str, "<this>");
        i.g(str, "missingDelimiterValue");
        int lastIndexOf = str.lastIndexOf(46, H(str));
        if (lastIndexOf != -1) {
            String substring = str.substring(lastIndexOf + 1, str.length());
            i.f(substring, "substring(...)");
            return substring;
        }
        return str;
    }
}
