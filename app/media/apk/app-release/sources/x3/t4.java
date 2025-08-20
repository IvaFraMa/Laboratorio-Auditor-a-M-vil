package x3;

import java.io.Closeable;
import java.io.OutputStream;
import java.nio.ByteBuffer;
/* loaded from: classes.dex */
public interface t4 extends Closeable {
    int A();

    void E(ByteBuffer byteBuffer);

    void L(byte[] bArr, int i5, int i6);

    void f(int i5);

    void h(OutputStream outputStream, int i5);

    int j();

    void k();

    boolean markSupported();

    void reset();

    t4 u(int i5);
}
