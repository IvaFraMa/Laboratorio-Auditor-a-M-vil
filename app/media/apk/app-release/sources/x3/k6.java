package x3;

import java.util.logging.Logger;
/* loaded from: classes.dex */
public abstract class k6 {

    /* renamed from: a  reason: collision with root package name */
    public static final Logger f3829a = Logger.getLogger(k6.class.getName());

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f3830b = "-bin".getBytes(g1.c.f1340a);

    public static boolean a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length - bArr2.length;
        if (length < 0) {
            return false;
        }
        for (int i5 = length; i5 < bArr.length; i5++) {
            if (bArr[i5] != bArr2[i5 - length]) {
                return false;
            }
        }
        return true;
    }
}
