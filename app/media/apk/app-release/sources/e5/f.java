package e5;

import java.nio.channels.WritableByteChannel;
/* loaded from: classes.dex */
public interface f extends o, WritableByteChannel {
    f G(int i5);

    f c(byte[] bArr);

    @Override // e5.o, java.io.Flushable
    void flush();

    f o(int i5);

    f t(int i5);
}
