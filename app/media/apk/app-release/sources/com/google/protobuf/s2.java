package com.google.protobuf;

import java.nio.ByteBuffer;
/* loaded from: classes.dex */
public abstract class s2 {

    /* renamed from: a  reason: collision with root package name */
    public static final q2 f785a;

    static {
        q2 q2Var;
        if (p2.f740e && p2.f739d && !d.a()) {
            q2Var = new q2(1);
        } else {
            q2Var = new q2(0);
        }
        f785a = q2Var;
    }

    public static int a(byte[] bArr, int i5, int i6) {
        byte b6 = bArr[i5 - 1];
        int i7 = i6 - i5;
        if (i7 != 0) {
            if (i7 != 1) {
                if (i7 == 2) {
                    return e(b6, bArr[i5], bArr[i5 + 1]);
                }
                throw new AssertionError();
            }
            return d(b6, bArr[i5]);
        }
        if (b6 > -12) {
            b6 = -1;
        }
        return b6;
    }

    public static String b(int i5, ByteBuffer byteBuffer, int i6) {
        q2 q2Var = f785a;
        q2Var.getClass();
        if (byteBuffer.hasArray()) {
            return q2Var.T(byteBuffer.array(), byteBuffer.arrayOffset() + i5, i6);
        } else if (byteBuffer.isDirect()) {
            return q2Var.U(i5, byteBuffer, i6);
        } else {
            return a2.H(i5, byteBuffer, i6);
        }
    }

    public static int c(CharSequence charSequence) {
        int length = charSequence.length();
        int i5 = 0;
        int i6 = 0;
        while (i6 < length && charSequence.charAt(i6) < 128) {
            i6++;
        }
        int i7 = length;
        while (true) {
            if (i6 >= length) {
                break;
            }
            char charAt = charSequence.charAt(i6);
            if (charAt < 2048) {
                i7 += (127 - charAt) >>> 31;
                i6++;
            } else {
                int length2 = charSequence.length();
                while (i6 < length2) {
                    char charAt2 = charSequence.charAt(i6);
                    if (charAt2 < 2048) {
                        i5 += (127 - charAt2) >>> 31;
                    } else {
                        i5 += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i6) >= 65536) {
                                i6++;
                            } else {
                                throw new r2(i6, length2);
                            }
                        }
                    }
                    i6++;
                }
                i7 += i5;
            }
        }
        if (i7 >= length) {
            return i7;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (i7 + 4294967296L));
    }

    public static int d(int i5, int i6) {
        if (i5 > -12 || i6 > -65) {
            return -1;
        }
        return i5 ^ (i6 << 8);
    }

    public static int e(int i5, int i6, int i7) {
        if (i5 > -12 || i6 > -65 || i7 > -65) {
            return -1;
        }
        return (i5 ^ (i6 << 8)) ^ (i7 << 16);
    }

    public static boolean f(byte[] bArr, int i5, int i6) {
        if (f785a.W(0, i5, i6, bArr) != 0) {
            return false;
        }
        return true;
    }
}
