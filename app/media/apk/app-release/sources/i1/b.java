package i1;

import java.io.IOException;
import m2.d0;
/* loaded from: classes.dex */
public final class b extends e {

    /* renamed from: d  reason: collision with root package name */
    public final char[] f1459d;

    public b(a aVar) {
        super(aVar, null);
        boolean z5;
        this.f1459d = new char[512];
        char[] cArr = aVar.f1453b;
        if (cArr.length == 16) {
            z5 = true;
        } else {
            z5 = false;
        }
        d0.e(z5);
        for (int i5 = 0; i5 < 256; i5++) {
            char[] cArr2 = this.f1459d;
            cArr2[i5] = cArr[i5 >>> 4];
            cArr2[i5 | 256] = cArr[i5 & 15];
        }
    }

    @Override // i1.e
    public final int b(byte[] bArr, CharSequence charSequence) {
        if (charSequence.length() % 2 != 1) {
            int i5 = 0;
            int i6 = 0;
            while (i5 < charSequence.length()) {
                char charAt = charSequence.charAt(i5);
                a aVar = this.f1460a;
                bArr[i6] = (byte) ((aVar.a(charAt) << 4) | aVar.a(charSequence.charAt(i5 + 1)));
                i5 += 2;
                i6++;
            }
            return i6;
        }
        throw new IOException("Invalid input length " + charSequence.length());
    }

    @Override // i1.e
    public final void e(StringBuilder sb, byte[] bArr, int i5) {
        d0.l(0, i5, bArr.length);
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = bArr[i6] & 255;
            char[] cArr = this.f1459d;
            sb.append(cArr[i7]);
            sb.append(cArr[i7 | 256]);
        }
    }
}
