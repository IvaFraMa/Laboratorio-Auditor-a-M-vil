package i1;

import java.io.IOException;
import m2.d0;
/* loaded from: classes.dex */
public final class c extends e {
    public c(a aVar, Character ch) {
        super(aVar, ch);
        d0.e(aVar.f1453b.length == 64);
    }

    @Override // i1.e
    public final int b(byte[] bArr, CharSequence charSequence) {
        CharSequence f6 = f(charSequence);
        int length = f6.length();
        a aVar = this.f1460a;
        if (aVar.f1458h[length % aVar.f1455e]) {
            int i5 = 0;
            int i6 = 0;
            while (i5 < f6.length()) {
                int i7 = i5 + 2;
                int a6 = (aVar.a(f6.charAt(i5 + 1)) << 12) | (aVar.a(f6.charAt(i5)) << 18);
                int i8 = i6 + 1;
                bArr[i6] = (byte) (a6 >>> 16);
                if (i7 < f6.length()) {
                    int i9 = i5 + 3;
                    int a7 = a6 | (aVar.a(f6.charAt(i7)) << 6);
                    int i10 = i6 + 2;
                    bArr[i8] = (byte) ((a7 >>> 8) & 255);
                    if (i9 < f6.length()) {
                        i5 += 4;
                        i6 += 3;
                        bArr[i10] = (byte) ((a7 | aVar.a(f6.charAt(i9))) & 255);
                    } else {
                        i6 = i10;
                        i5 = i9;
                    }
                } else {
                    i6 = i8;
                    i5 = i7;
                }
            }
            return i6;
        }
        throw new IOException("Invalid input length " + f6.length());
    }

    @Override // i1.e
    public final void e(StringBuilder sb, byte[] bArr, int i5) {
        int i6 = 0;
        d0.l(0, i5, bArr.length);
        for (int i7 = i5; i7 >= 3; i7 -= 3) {
            int i8 = i6 + 2;
            int i9 = (bArr[i6 + 1] & 255) << 8;
            i6 += 3;
            int i10 = i9 | ((bArr[i6] & 255) << 16) | (bArr[i8] & 255);
            a aVar = this.f1460a;
            sb.append(aVar.f1453b[i10 >>> 18]);
            char[] cArr = aVar.f1453b;
            sb.append(cArr[(i10 >>> 12) & 63]);
            sb.append(cArr[(i10 >>> 6) & 63]);
            sb.append(cArr[i10 & 63]);
        }
        if (i6 < i5) {
            d(sb, bArr, i6, i5 - i6);
        }
    }

    public final e g(a aVar) {
        return new c(aVar, null);
    }

    public c(String str, String str2, Character ch) {
        this(new a(str, str2.toCharArray()), ch);
    }
}
