package x3;

import java.io.Closeable;
/* loaded from: classes.dex */
public final class g implements Closeable {
    public final /* synthetic */ t4 c;

    public g(y3.s sVar) {
        this.c = sVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.c.close();
    }
}
