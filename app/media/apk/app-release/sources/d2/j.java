package d2;

import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final int f928a;

    /* renamed from: b  reason: collision with root package name */
    public final com.google.protobuf.n f929b;
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final MessageDigest f930d;

    public j(com.google.protobuf.n nVar, int i5, int i6) {
        if (i5 >= 0 && i5 < 8) {
            if (i6 >= 0) {
                if (nVar.size() > 0 && i6 == 0) {
                    throw new IllegalArgumentException(q.c0.c("Invalid hash count: ", i6));
                }
                if (nVar.size() == 0 && i5 != 0) {
                    throw new IllegalArgumentException(q.c0.c("Expected padding of 0 when bitmap length is 0, but got ", i5));
                }
                this.f929b = nVar;
                this.c = i6;
                this.f928a = (nVar.size() * 8) - i5;
                try {
                    this.f930d = MessageDigest.getInstance("MD5");
                    return;
                } catch (NoSuchAlgorithmException e6) {
                    throw new RuntimeException("Missing MD5 MessageDigest provider: ", e6);
                }
            }
            throw new IllegalArgumentException(q.c0.c("Invalid hash count: ", i6));
        }
        throw new IllegalArgumentException(q.c0.c("Invalid padding: ", i5));
    }

    public static j a(com.google.protobuf.n nVar, int i5, int i6) {
        if (i5 >= 0 && i5 < 8) {
            if (i6 >= 0) {
                if (nVar.size() > 0 && i6 == 0) {
                    throw new Exception(q.c0.c("Invalid hash count: ", i6));
                }
                if (nVar.size() == 0 && i5 != 0) {
                    throw new Exception(q.c0.c("Expected padding of 0 when bitmap length is 0, but got ", i5));
                }
                return new j(nVar, i5, i6);
            }
            throw new Exception(q.c0.c("Invalid hash count: ", i6));
        }
        throw new Exception(q.c0.c("Invalid padding: ", i5));
    }

    public static long b(int i5, byte[] bArr) {
        long j5 = 0;
        for (int i6 = 0; i6 < 8; i6++) {
            j5 |= (bArr[i5 + i6] & 255) << (i6 * 8);
        }
        return j5;
    }

    public final String toString() {
        return "BloomFilter{hashCount=" + this.c + ", size=" + this.f928a + ", bitmap=\"" + Base64.encodeToString(this.f929b.u(), 2) + "\"}";
    }
}
