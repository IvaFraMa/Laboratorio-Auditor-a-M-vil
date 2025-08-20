package x3;

import java.io.OutputStream;
/* loaded from: classes.dex */
public final class b4 extends OutputStream {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f3628d;

    public /* synthetic */ b4(int i5, Object obj) {
        this.c = i5;
        this.f3628d = obj;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.c) {
            case 1:
                return;
            default:
                super.close();
                return;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        switch (this.c) {
            case 1:
                return;
            default:
                super.flush();
                return;
        }
    }

    public final String toString() {
        switch (this.c) {
            case 1:
                return ((e5.e) this.f3628d) + ".outputStream()";
            default:
                return super.toString();
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i5) {
        switch (this.c) {
            case 0:
                write(new byte[]{(byte) i5}, 0, 1);
                return;
            default:
                ((e5.e) this.f3628d).R(i5);
                return;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b4(d4 d4Var) {
        this(0, d4Var);
        this.c = 0;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i5, int i6) {
        int i7 = this.c;
        Object obj = this.f3628d;
        switch (i7) {
            case 0:
                ((d4) obj).h(bArr, i5, i6);
                return;
            default:
                h4.i.g(bArr, "data");
                ((e5.e) obj).Q(bArr, i5, i6);
                return;
        }
    }
}
