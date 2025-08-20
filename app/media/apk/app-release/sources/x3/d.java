package x3;
/* loaded from: classes.dex */
public abstract class d implements t4 {
    public final void a(int i5) {
        if (j() < i5) {
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // x3.t4
    public void k() {
    }

    @Override // x3.t4
    public boolean markSupported() {
        return this instanceof v4;
    }

    @Override // x3.t4
    public void reset() {
        throw new UnsupportedOperationException();
    }
}
