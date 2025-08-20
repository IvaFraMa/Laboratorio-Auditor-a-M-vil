package i1;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import x4.x;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final String f1452a;

    /* renamed from: b  reason: collision with root package name */
    public final char[] f1453b;
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1454d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1455e;

    /* renamed from: f  reason: collision with root package name */
    public final int f1456f;

    /* renamed from: g  reason: collision with root package name */
    public final byte[] f1457g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean[] f1458h;

    public a(String str, char[] cArr) {
        boolean z5;
        boolean z6;
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i5 = 0; i5 < cArr.length; i5++) {
            char c = cArr[i5];
            if (c < 128) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                if (bArr[c] == -1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    bArr[c] = (byte) i5;
                } else {
                    throw new IllegalArgumentException(x.t("Duplicate character: %s", Character.valueOf(c)));
                }
            } else {
                throw new IllegalArgumentException(x.t("Non-ASCII character: %s", Character.valueOf(c)));
            }
        }
        this.f1452a = str;
        this.f1453b = cArr;
        try {
            int u5 = x.u(cArr.length, RoundingMode.UNNECESSARY);
            this.f1454d = u5;
            int numberOfTrailingZeros = Integer.numberOfTrailingZeros(u5);
            int i6 = 1 << (3 - numberOfTrailingZeros);
            this.f1455e = i6;
            this.f1456f = u5 >> numberOfTrailingZeros;
            this.c = cArr.length - 1;
            this.f1457g = bArr;
            boolean[] zArr = new boolean[i6];
            for (int i7 = 0; i7 < this.f1456f; i7++) {
                zArr[x.k(i7 * 8, this.f1454d, RoundingMode.CEILING)] = true;
            }
            this.f1458h = zArr;
        } catch (ArithmeticException e6) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e6);
        }
    }

    public final int a(char c) {
        if (c <= 127) {
            byte b6 = this.f1457g[c];
            if (b6 == -1) {
                if (c > ' ' && c != 127) {
                    throw new IOException("Unrecognized character: " + c);
                }
                throw new IOException("Unrecognized character: 0x" + Integer.toHexString(c));
            }
            return b6;
        }
        throw new IOException("Unrecognized character: 0x" + Integer.toHexString(c));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            aVar.getClass();
            return Arrays.equals(this.f1453b, aVar.f1453b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f1453b) + 1237;
    }

    public final String toString() {
        return this.f1452a;
    }
}
