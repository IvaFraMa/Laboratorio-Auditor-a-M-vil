package n2;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Arrays;
import m2.a2;
import m2.h2;
/* loaded from: classes.dex */
public final class a implements Closeable {
    public final Reader c;

    /* renamed from: j  reason: collision with root package name */
    public long f2119j;

    /* renamed from: k  reason: collision with root package name */
    public int f2120k;

    /* renamed from: l  reason: collision with root package name */
    public String f2121l;

    /* renamed from: m  reason: collision with root package name */
    public int[] f2122m;

    /* renamed from: o  reason: collision with root package name */
    public String[] f2124o;
    public int[] p;

    /* renamed from: d  reason: collision with root package name */
    public final char[] f2113d = new char[1024];

    /* renamed from: e  reason: collision with root package name */
    public int f2114e = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f2115f = 0;

    /* renamed from: g  reason: collision with root package name */
    public int f2116g = 0;

    /* renamed from: h  reason: collision with root package name */
    public int f2117h = 0;

    /* renamed from: i  reason: collision with root package name */
    public int f2118i = 0;

    /* renamed from: n  reason: collision with root package name */
    public int f2123n = 1;

    public a(StringReader stringReader) {
        int[] iArr = new int[32];
        this.f2122m = iArr;
        iArr[0] = 6;
        this.f2124o = new String[32];
        this.p = new int[32];
        this.c = stringReader;
    }

    public final boolean B(char c) {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        a();
        throw null;
    }

    public final String O() {
        return " at line " + (this.f2116g + 1) + " column " + ((this.f2114e - this.f2117h) + 1) + " path " + p();
    }

    public final int P(boolean z5) {
        int i5 = this.f2114e;
        int i6 = this.f2115f;
        while (true) {
            if (i5 == i6) {
                this.f2114e = i5;
                if (!d(1)) {
                    if (z5) {
                        throw new EOFException("End of input" + O());
                    }
                    return -1;
                }
                i5 = this.f2114e;
                i6 = this.f2115f;
            }
            int i7 = i5 + 1;
            char c = this.f2113d[i5];
            if (c == '\n') {
                this.f2116g++;
                this.f2117h = i7;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c != '/') {
                    this.f2114e = i7;
                    if (c != '#') {
                        return c;
                    }
                    a();
                    throw null;
                }
                this.f2114e = i7;
                if (i7 == i6) {
                    this.f2114e = i5;
                    boolean d6 = d(2);
                    this.f2114e++;
                    if (!d6) {
                        return c;
                    }
                }
                a();
                throw null;
            }
            i5 = i7;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x00fe, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
        r11.f2114e = r8;
        r8 = r8 - r3;
        r2 = r8 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
        if (r1 != null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0036, code lost:
        r1 = new java.lang.StringBuilder(java.lang.Math.max(r8 * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
        r1.append(r7, r3, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
        if (r11.f2114e != r11.f2115f) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
        if (d(1) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0053, code lost:
        U("Unterminated escape sequence");
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0057, code lost:
        r2 = r11.f2114e;
        r3 = r2 + 1;
        r11.f2114e = r3;
        r6 = r7[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005f, code lost:
        if (r6 == '\n') goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0063, code lost:
        if (r6 == '\"') goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0067, code lost:
        if (r6 == '\'') goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006b, code lost:
        if (r6 == '/') goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006d, code lost:
        if (r6 == '\\') goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0071, code lost:
        if (r6 == 'b') goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0075, code lost:
        if (r6 == 'f') goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0079, code lost:
        if (r6 == 'n') goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007d, code lost:
        if (r6 == 'r') goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0081, code lost:
        if (r6 == 't') goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0085, code lost:
        if (r6 != 'u') goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x008c, code lost:
        if ((r2 + 5) <= r11.f2115f) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0092, code lost:
        if (d(4) == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0095, code lost:
        U("Unterminated escape sequence");
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0098, code lost:
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0099, code lost:
        r2 = r11.f2114e;
        r4 = r2 + 4;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x009f, code lost:
        if (r2 >= r4) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00a1, code lost:
        r5 = r7[r2];
        r8 = (char) (r9 << 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00a8, code lost:
        if (r5 < '0') goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ac, code lost:
        if (r5 > '9') goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ae, code lost:
        r5 = r5 - '0';
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00b0, code lost:
        r9 = (char) (r5 + r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b6, code lost:
        if (r5 < 'a') goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00b8, code lost:
        if (r5 > 'f') goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00ba, code lost:
        r5 = r5 - 'W';
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00bf, code lost:
        if (r5 < 'A') goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00c3, code lost:
        if (r5 > 'F') goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00c5, code lost:
        r5 = r5 - '7';
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00c8, code lost:
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00dd, code lost:
        throw new java.lang.NumberFormatException("\\u".concat(new java.lang.String(r7, r11.f2114e, 4)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00de, code lost:
        r11.f2114e += 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00e4, code lost:
        U("Invalid escape sequence");
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00e9, code lost:
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00ea, code lost:
        r9 = '\t';
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00ed, code lost:
        r9 = '\r';
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00f0, code lost:
        r9 = '\f';
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00f3, code lost:
        r9 = '\b';
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f6, code lost:
        r11.f2116g++;
        r11.f2117h = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00fd, code lost:
        r9 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0113, code lost:
        if (r1 != null) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0115, code lost:
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r2 - r3) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0123, code lost:
        r1.append(r7, r3, r2 - r3);
        r11.f2114e = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String Q(char r12) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.a.Q(char):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004b, code lost:
        a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004e, code lost:
        throw null;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String R() {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            r3 = r0
        L3:
            r2 = 0
        L4:
            int r4 = r8.f2114e
            int r5 = r4 + r2
            int r6 = r8.f2115f
            char[] r7 = r8.f2113d
            if (r5 >= r6) goto L4f
            int r4 = r4 + r2
            char r4 = r7[r4]
            r5 = 9
            if (r4 == r5) goto L5b
            r5 = 10
            if (r4 == r5) goto L5b
            r5 = 12
            if (r4 == r5) goto L5b
            r5 = 13
            if (r4 == r5) goto L5b
            r5 = 32
            if (r4 == r5) goto L5b
            r5 = 35
            if (r4 == r5) goto L4b
            r5 = 44
            if (r4 == r5) goto L5b
            r5 = 47
            if (r4 == r5) goto L4b
            r5 = 61
            if (r4 == r5) goto L4b
            r5 = 123(0x7b, float:1.72E-43)
            if (r4 == r5) goto L5b
            r5 = 125(0x7d, float:1.75E-43)
            if (r4 == r5) goto L5b
            r5 = 58
            if (r4 == r5) goto L5b
            r5 = 59
            if (r4 == r5) goto L4b
            switch(r4) {
                case 91: goto L5b;
                case 92: goto L4b;
                case 93: goto L5b;
                default: goto L48;
            }
        L48:
            int r2 = r2 + 1
            goto L4
        L4b:
            r8.a()
            throw r0
        L4f:
            int r4 = r7.length
            if (r2 >= r4) goto L5d
            int r4 = r2 + 1
            boolean r4 = r8.d(r4)
            if (r4 == 0) goto L5b
            goto L4
        L5b:
            r1 = r2
            goto L7b
        L5d:
            if (r3 != 0) goto L6a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r4 = 16
            int r4 = java.lang.Math.max(r2, r4)
            r3.<init>(r4)
        L6a:
            int r4 = r8.f2114e
            r3.append(r7, r4, r2)
            int r4 = r8.f2114e
            int r4 = r4 + r2
            r8.f2114e = r4
            r2 = 1
            boolean r2 = r8.d(r2)
            if (r2 != 0) goto L3
        L7b:
            if (r3 != 0) goto L85
            java.lang.String r0 = new java.lang.String
            int r2 = r8.f2114e
            r0.<init>(r7, r2, r1)
            goto L8e
        L85:
            int r0 = r8.f2114e
            r3.append(r7, r0, r1)
            java.lang.String r0 = r3.toString()
        L8e:
            int r2 = r8.f2114e
            int r2 = r2 + r1
            r8.f2114e = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.a.R():java.lang.String");
    }

    public final int S() {
        int i5 = this.f2118i;
        if (i5 == 0) {
            i5 = b();
        }
        switch (i5) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
            case 11:
                return 6;
            case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
            case 13:
            case 14:
                return 5;
            case 15:
            case 16:
                return 7;
            case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return 10;
            default:
                throw new AssertionError();
        }
    }

    public final void T(int i5) {
        int i6 = this.f2123n;
        int[] iArr = this.f2122m;
        if (i6 == iArr.length) {
            int i7 = i6 * 2;
            this.f2122m = Arrays.copyOf(iArr, i7);
            this.p = Arrays.copyOf(this.p, i7);
            this.f2124o = (String[]) Arrays.copyOf(this.f2124o, i7);
        }
        int[] iArr2 = this.f2122m;
        int i8 = this.f2123n;
        this.f2123n = i8 + 1;
        iArr2[i8] = i5;
    }

    public final void U(String str) {
        throw new IOException(str + O());
    }

    public final void a() {
        U("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:140:0x019a, code lost:
        if (r12 != 6) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x01ae, code lost:
        if (B(r10) != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x01b0, code lost:
        if (r12 != 2) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x01b2, code lost:
        if (r13 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x01b8, code lost:
        if (r14 != Long.MIN_VALUE) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x01ba, code lost:
        if (r16 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x01be, code lost:
        if (r14 != 0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x01c0, code lost:
        if (r16 != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x01c2, code lost:
        if (r16 == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x01c5, code lost:
        r14 = -r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x01c6, code lost:
        r20.f2119j = r14;
        r20.f2114e += r5;
        r9 = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x01cf, code lost:
        r20.f2118i = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x01d2, code lost:
        if (r12 == 2) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x01d5, code lost:
        if (r12 == 4) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x01d8, code lost:
        if (r12 != 7) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x01da, code lost:
        r20.f2120k = r5;
        r9 = 16;
     */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0213 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0115 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int b() {
        /*
            Method dump skipped, instructions count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.a.b():int");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f2118i = 0;
        this.f2122m[0] = 8;
        this.f2123n = 1;
        this.c.close();
    }

    public final boolean d(int i5) {
        int i6;
        int i7;
        int i8 = this.f2117h;
        int i9 = this.f2114e;
        this.f2117h = i8 - i9;
        int i10 = this.f2115f;
        char[] cArr = this.f2113d;
        if (i10 != i9) {
            int i11 = i10 - i9;
            this.f2115f = i11;
            System.arraycopy(cArr, i9, cArr, 0, i11);
        } else {
            this.f2115f = 0;
        }
        this.f2114e = 0;
        do {
            int i12 = this.f2115f;
            int read = this.c.read(cArr, i12, cArr.length - i12);
            if (read == -1) {
                return false;
            }
            i6 = this.f2115f + read;
            this.f2115f = i6;
            if (this.f2116g == 0 && (i7 = this.f2117h) == 0 && i6 > 0 && cArr[0] == 65279) {
                this.f2114e++;
                this.f2117h = i7 + 1;
                i5++;
                continue;
            }
        } while (i6 < i5);
        return true;
    }

    public final String p() {
        StringBuilder sb = new StringBuilder("$");
        for (int i5 = 0; i5 < this.f2123n; i5++) {
            int i6 = this.f2122m[i5];
            if (i6 != 1 && i6 != 2) {
                if (i6 == 3 || i6 == 4 || i6 == 5) {
                    sb.append('.');
                    String str = this.f2124o[i5];
                    if (str != null) {
                        sb.append(str);
                    }
                }
            } else {
                int i7 = this.p[i5];
                sb.append('[');
                sb.append(i7);
                sb.append(']');
            }
        }
        return sb.toString();
    }

    public final boolean q() {
        int i5 = this.f2118i;
        if (i5 == 0) {
            i5 = b();
        }
        return (i5 == 2 || i5 == 4 || i5 == 17) ? false : true;
    }

    public final String toString() {
        return a.class.getSimpleName() + O();
    }
}
