package j3;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
/* loaded from: classes.dex */
public final class t implements l {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f1849a = Charset.forName("UTF8");

    /* renamed from: b  reason: collision with root package name */
    public static final t f1850b = new Object();

    public static String b(ByteBuffer byteBuffer) {
        byte[] bArr;
        int i5;
        if (byteBuffer == null) {
            return null;
        }
        int remaining = byteBuffer.remaining();
        if (byteBuffer.hasArray()) {
            bArr = byteBuffer.array();
            i5 = byteBuffer.arrayOffset();
        } else {
            bArr = new byte[remaining];
            byteBuffer.get(bArr);
            i5 = 0;
        }
        return new String(bArr, i5, remaining, f1849a);
    }

    public static ByteBuffer d(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes(f1849a);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bytes.length);
        allocateDirect.put(bytes);
        return allocateDirect;
    }

    @Override // j3.l
    public final /* bridge */ /* synthetic */ Object a(ByteBuffer byteBuffer) {
        return b(byteBuffer);
    }

    @Override // j3.l
    public final /* bridge */ /* synthetic */ ByteBuffer c(Object obj) {
        return d((String) obj);
    }
}
