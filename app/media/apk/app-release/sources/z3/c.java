package z3;

import javax.security.auth.x500.X500Principal;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final String f4614a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4615b;
    public int c;

    /* renamed from: d  reason: collision with root package name */
    public int f4616d;

    /* renamed from: e  reason: collision with root package name */
    public int f4617e;

    /* renamed from: f  reason: collision with root package name */
    public int f4618f;

    /* renamed from: g  reason: collision with root package name */
    public char[] f4619g;

    public c(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f4614a = name;
        this.f4615b = name.length();
    }

    public final int a(int i5) {
        int i6;
        int i7;
        int i8 = i5 + 1;
        int i9 = this.f4615b;
        String str = this.f4614a;
        if (i8 >= i9) {
            throw new IllegalStateException("Malformed DN: " + str);
        }
        char[] cArr = this.f4619g;
        char c = cArr[i5];
        if (c >= '0' && c <= '9') {
            i6 = c - '0';
        } else if (c >= 'a' && c <= 'f') {
            i6 = c - 'W';
        } else if (c < 'A' || c > 'F') {
            throw new IllegalStateException("Malformed DN: " + str);
        } else {
            i6 = c - '7';
        }
        char c6 = cArr[i8];
        if (c6 >= '0' && c6 <= '9') {
            i7 = c6 - '0';
        } else if (c6 >= 'a' && c6 <= 'f') {
            i7 = c6 - 'W';
        } else if (c6 < 'A' || c6 > 'F') {
            throw new IllegalStateException("Malformed DN: " + str);
        } else {
            i7 = c6 - '7';
        }
        return (i6 << 4) + i7;
    }

    public final char b() {
        int i5;
        int i6 = this.c + 1;
        this.c = i6;
        int i7 = this.f4615b;
        if (i6 != i7) {
            char c = this.f4619g[i6];
            if (c != ' ' && c != '%' && c != '\\' && c != '_' && c != '\"' && c != '#') {
                switch (c) {
                    case '*':
                    case '+':
                    case ',':
                        break;
                    default:
                        switch (c) {
                            case ';':
                            case '<':
                            case '=':
                            case '>':
                                break;
                            default:
                                int a6 = a(i6);
                                this.c++;
                                if (a6 >= 128) {
                                    if (a6 >= 192 && a6 <= 247) {
                                        if (a6 <= 223) {
                                            a6 &= 31;
                                            i5 = 1;
                                        } else if (a6 <= 239) {
                                            a6 &= 15;
                                            i5 = 2;
                                        } else {
                                            a6 &= 7;
                                            i5 = 3;
                                        }
                                        for (int i8 = 0; i8 < i5; i8++) {
                                            int i9 = this.c;
                                            int i10 = i9 + 1;
                                            this.c = i10;
                                            if (i10 != i7 && this.f4619g[i10] == '\\') {
                                                int i11 = i9 + 2;
                                                this.c = i11;
                                                int a7 = a(i11);
                                                this.c++;
                                                if ((a7 & 192) == 128) {
                                                    a6 = (a6 << 6) + (a7 & 63);
                                                }
                                            }
                                        }
                                    }
                                    return '?';
                                }
                                return (char) a6;
                        }
                }
            }
            return c;
        }
        throw new IllegalStateException("Unexpected end of DN: " + this.f4614a);
    }

    public final String c() {
        int i5;
        int i6;
        char c;
        int i7;
        char c6;
        char c7;
        while (true) {
            i5 = this.c;
            i6 = this.f4615b;
            if (i5 >= i6 || this.f4619g[i5] != ' ') {
                break;
            }
            this.c = i5 + 1;
        }
        if (i5 == i6) {
            return null;
        }
        this.f4616d = i5;
        do {
            this.c = i5 + 1;
            i5 = this.c;
            if (i5 >= i6 || (c7 = this.f4619g[i5]) == '=') {
                break;
            }
        } while (c7 != ' ');
        String str = this.f4614a;
        if (i5 >= i6) {
            throw new IllegalStateException("Unexpected end of DN: " + str);
        }
        this.f4617e = i5;
        if (this.f4619g[i5] == ' ') {
            while (true) {
                i7 = this.c;
                if (i7 >= i6 || (c6 = this.f4619g[i7]) == '=' || c6 != ' ') {
                    break;
                }
                this.c = i7 + 1;
            }
            if (this.f4619g[i7] != '=' || i7 == i6) {
                throw new IllegalStateException("Unexpected end of DN: " + str);
            }
        }
        int i8 = this.c;
        do {
            this.c = i8 + 1;
            i8 = this.c;
            if (i8 >= i6) {
                break;
            }
        } while (this.f4619g[i8] == ' ');
        int i9 = this.f4617e;
        int i10 = this.f4616d;
        if (i9 - i10 > 4) {
            char[] cArr = this.f4619g;
            if (cArr[i10 + 3] == '.' && (((c = cArr[i10]) == 'O' || c == 'o') && ((cArr[i10 + 1] == 'I' || cArr[i10 + 1] == 'i') && (cArr[i10 + 2] == 'D' || cArr[i10 + 2] == 'd')))) {
                this.f4616d = i10 + 4;
            }
        }
        char[] cArr2 = this.f4619g;
        int i11 = this.f4616d;
        return new String(cArr2, i11, i9 - i11);
    }
}
