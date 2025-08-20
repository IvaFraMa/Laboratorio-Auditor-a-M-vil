package i1;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;
import m2.d0;
import x4.x;
/* loaded from: classes.dex */
public class e {
    public static final c c = new c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');

    /* renamed from: a  reason: collision with root package name */
    public final a f1460a;

    /* renamed from: b  reason: collision with root package name */
    public final Character f1461b;

    static {
        new c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');
        new e("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');
        new e("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');
        new b(new a("base16()", "0123456789ABCDEF".toCharArray()));
    }

    public e(a aVar, Character ch) {
        boolean z5;
        aVar.getClass();
        this.f1460a = aVar;
        if (ch != null) {
            char charValue = ch.charValue();
            byte[] bArr = aVar.f1457g;
            if (charValue < bArr.length && bArr[charValue] != -1) {
                z5 = false;
                d0.c(ch, "Padding character %s was already in alphabet", z5);
                this.f1461b = ch;
            }
        }
        z5 = true;
        d0.c(ch, "Padding character %s was already in alphabet", z5);
        this.f1461b = ch;
    }

    public final byte[] a(String str) {
        try {
            CharSequence f6 = f(str);
            int length = (int) (((this.f1460a.f1454d * f6.length()) + 7) / 8);
            byte[] bArr = new byte[length];
            int b6 = b(bArr, f6);
            if (b6 != length) {
                byte[] bArr2 = new byte[b6];
                System.arraycopy(bArr, 0, bArr2, 0, b6);
                return bArr2;
            }
            return bArr;
        } catch (d e6) {
            throw new IllegalArgumentException(e6);
        }
    }

    public int b(byte[] bArr, CharSequence charSequence) {
        int i5;
        int i6;
        CharSequence f6 = f(charSequence);
        int length = f6.length();
        a aVar = this.f1460a;
        if (aVar.f1458h[length % aVar.f1455e]) {
            int i7 = 0;
            int i8 = 0;
            while (i7 < f6.length()) {
                long j5 = 0;
                int i9 = 0;
                int i10 = 0;
                while (true) {
                    i5 = aVar.f1454d;
                    i6 = aVar.f1455e;
                    if (i9 >= i6) {
                        break;
                    }
                    j5 <<= i5;
                    if (i7 + i9 < f6.length()) {
                        j5 |= aVar.a(f6.charAt(i10 + i7));
                        i10++;
                    }
                    i9++;
                }
                int i11 = aVar.f1456f;
                int i12 = (i11 * 8) - (i10 * i5);
                int i13 = (i11 - 1) * 8;
                while (i13 >= i12) {
                    bArr[i8] = (byte) ((j5 >>> i13) & 255);
                    i13 -= 8;
                    i8++;
                }
                i7 += i6;
            }
            return i8;
        }
        throw new IOException("Invalid input length " + f6.length());
    }

    public final String c(byte[] bArr) {
        int length = bArr.length;
        d0.l(0, length, bArr.length);
        a aVar = this.f1460a;
        StringBuilder sb = new StringBuilder(x.k(length, aVar.f1456f, RoundingMode.CEILING) * aVar.f1455e);
        try {
            e(sb, bArr, length);
            return sb.toString();
        } catch (IOException e6) {
            throw new AssertionError(e6);
        }
    }

    public final void d(StringBuilder sb, byte[] bArr, int i5, int i6) {
        boolean z5;
        d0.l(i5, i5 + i6, bArr.length);
        a aVar = this.f1460a;
        int i7 = 0;
        if (i6 <= aVar.f1456f) {
            z5 = true;
        } else {
            z5 = false;
        }
        d0.e(z5);
        long j5 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            j5 = (j5 | (bArr[i5 + i8] & 255)) << 8;
        }
        int i9 = aVar.f1454d;
        int i10 = ((i6 + 1) * 8) - i9;
        while (i7 < i6 * 8) {
            sb.append(aVar.f1453b[((int) (j5 >>> (i10 - i7))) & aVar.c]);
            i7 += i9;
        }
        Character ch = this.f1461b;
        if (ch != null) {
            while (i7 < aVar.f1456f * 8) {
                sb.append(ch.charValue());
                i7 += i9;
            }
        }
    }

    public void e(StringBuilder sb, byte[] bArr, int i5) {
        int i6 = 0;
        d0.l(0, i5, bArr.length);
        while (i6 < i5) {
            a aVar = this.f1460a;
            d(sb, bArr, i6, Math.min(aVar.f1456f, i5 - i6));
            i6 += aVar.f1456f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            return this.f1460a.equals(eVar.f1460a) && Objects.equals(this.f1461b, eVar.f1461b);
        }
        return false;
    }

    public final CharSequence f(CharSequence charSequence) {
        Character ch = this.f1461b;
        if (ch == null) {
            return charSequence;
        }
        char charValue = ch.charValue();
        int length = charSequence.length() - 1;
        while (length >= 0 && charSequence.charAt(length) == charValue) {
            length--;
        }
        return charSequence.subSequence(0, length + 1);
    }

    public final int hashCode() {
        return this.f1460a.hashCode() ^ Objects.hashCode(this.f1461b);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        a aVar = this.f1460a;
        sb.append(aVar);
        if (8 % aVar.f1454d != 0) {
            Character ch = this.f1461b;
            if (ch == null) {
                str = ".omitPadding()";
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                str = "')";
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public e(String str, String str2, Character ch) {
        this(new a(str, str2.toCharArray()), ch);
    }
}
