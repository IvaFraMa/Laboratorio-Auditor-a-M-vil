package v3;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class x1 implements i1 {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f3307a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

    @Override // v3.i1
    public final byte[] a(Serializable serializable) {
        byte[] bytes = ((String) serializable).getBytes(g1.c.f1341b);
        int i5 = 0;
        while (i5 < bytes.length) {
            byte b6 = bytes[i5];
            if (b6 >= 32 && b6 < 126 && b6 != 37) {
                i5++;
            } else {
                byte[] bArr = new byte[((bytes.length - i5) * 3) + i5];
                if (i5 != 0) {
                    System.arraycopy(bytes, 0, bArr, 0, i5);
                }
                int i6 = i5;
                while (i5 < bytes.length) {
                    byte b7 = bytes[i5];
                    if (b7 >= 32 && b7 < 126 && b7 != 37) {
                        bArr[i6] = b7;
                        i6++;
                    } else {
                        bArr[i6] = 37;
                        byte[] bArr2 = f3307a;
                        bArr[i6 + 1] = bArr2[(b7 >> 4) & 15];
                        bArr[i6 + 2] = bArr2[b7 & 15];
                        i6 += 3;
                    }
                    i5++;
                }
                return Arrays.copyOf(bArr, i6);
            }
        }
        return bytes;
    }

    @Override // v3.i1
    public final Object b(byte[] bArr) {
        for (int i5 = 0; i5 < bArr.length; i5++) {
            byte b6 = bArr[i5];
            if (b6 < 32 || b6 >= 126 || (b6 == 37 && i5 + 2 < bArr.length)) {
                ByteBuffer allocate = ByteBuffer.allocate(bArr.length);
                int i6 = 0;
                while (i6 < bArr.length) {
                    if (bArr[i6] == 37 && i6 + 2 < bArr.length) {
                        try {
                            allocate.put((byte) Integer.parseInt(new String(bArr, i6 + 1, 2, g1.c.f1340a), 16));
                            i6 += 3;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    allocate.put(bArr[i6]);
                    i6++;
                }
                return new String(allocate.array(), 0, allocate.position(), g1.c.f1341b);
            }
        }
        return new String(bArr, 0);
    }
}
