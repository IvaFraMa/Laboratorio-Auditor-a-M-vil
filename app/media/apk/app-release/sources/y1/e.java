package y1;

import java.math.RoundingMode;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class e {
    public static final byte[][] c = {new byte[]{0, 0}, new byte[]{Byte.MIN_VALUE, 0}, new byte[]{-64, 0}, new byte[]{-32, 0}, new byte[]{-16, 0}, new byte[]{-8, 0}, new byte[]{-4, 0}, new byte[]{-2, 0}, new byte[]{-1, 0}, new byte[]{-1, Byte.MIN_VALUE}, new byte[]{-1, -64}};

    /* renamed from: a  reason: collision with root package name */
    public byte[] f4264a;

    /* renamed from: b  reason: collision with root package name */
    public int f4265b;

    public final void a(int i5) {
        int i6 = i5 + this.f4265b;
        byte[] bArr = this.f4264a;
        if (i6 <= bArr.length) {
            return;
        }
        int length = bArr.length * 2;
        if (length >= i6) {
            i6 = length;
        }
        this.f4264a = Arrays.copyOf(bArr, i6);
    }

    public final void b(byte b6) {
        if (b6 == 0) {
            d((byte) 0);
            d((byte) -1);
        } else if (b6 != -1) {
            d(b6);
        } else {
            d((byte) -1);
            d((byte) 0);
        }
    }

    public final void c(byte b6) {
        if (b6 == 0) {
            e((byte) 0);
            e((byte) -1);
        } else if (b6 != -1) {
            e(b6);
        } else {
            e((byte) -1);
            e((byte) 0);
        }
    }

    public final void d(byte b6) {
        a(1);
        byte[] bArr = this.f4264a;
        int i5 = this.f4265b;
        this.f4265b = i5 + 1;
        bArr[i5] = b6;
    }

    public final void e(byte b6) {
        a(1);
        byte[] bArr = this.f4264a;
        int i5 = this.f4265b;
        this.f4265b = i5 + 1;
        bArr[i5] = (byte) (~b6);
    }

    public final void f(long j5) {
        long j6;
        byte b6;
        int i5;
        int i6 = (j5 > 0L ? 1 : (j5 == 0L ? 0 : -1));
        if (i6 < 0) {
            j6 = ~j5;
        } else {
            j6 = j5;
        }
        byte[][] bArr = c;
        if (j6 < 64) {
            a(1);
            byte[] bArr2 = this.f4264a;
            int i7 = this.f4265b;
            this.f4265b = i7 + 1;
            bArr2[i7] = (byte) (j5 ^ bArr[1][0]);
            return;
        }
        if (j6 < 0) {
            j6 = ~j6;
        }
        int o5 = z3.d.o(65 - Long.numberOfLeadingZeros(j6), 7, RoundingMode.UP);
        a(o5);
        if (o5 >= 2) {
            if (i6 < 0) {
                b6 = -1;
            } else {
                b6 = 0;
            }
            int i8 = this.f4265b;
            if (o5 == 10) {
                i5 = i8 + 2;
                byte[] bArr3 = this.f4264a;
                bArr3[i8] = b6;
                bArr3[i8 + 1] = b6;
            } else if (o5 == 9) {
                i5 = i8 + 1;
                this.f4264a[i8] = b6;
            } else {
                i5 = i8;
            }
            for (int i9 = (o5 - 1) + i8; i9 >= i5; i9--) {
                this.f4264a[i9] = (byte) (255 & j5);
                j5 >>= 8;
            }
            byte[] bArr4 = this.f4264a;
            int i10 = this.f4265b;
            byte b7 = bArr4[i10];
            byte[] bArr5 = bArr[o5];
            bArr4[i10] = (byte) (b7 ^ bArr5[0]);
            int i11 = i10 + 1;
            bArr4[i11] = (byte) (bArr5[1] ^ bArr4[i11]);
            this.f4265b = i10 + o5;
            return;
        }
        throw new AssertionError(String.format("Invalid length (%d) returned by signedNumLength", Integer.valueOf(o5)));
    }
}
