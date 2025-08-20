package e5;

import java.io.Closeable;
import java.io.Flushable;
/* loaded from: classes.dex */
public interface o extends Closeable, Flushable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();

    void s(e eVar, long j5);
}
