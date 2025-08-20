package q;

import android.util.Log;
import java.io.Writer;
/* loaded from: classes.dex */
public final class b0 extends Writer {

    /* renamed from: d  reason: collision with root package name */
    public final StringBuilder f2460d = new StringBuilder(128);
    public final String c = "FragmentManager";

    public final void a() {
        StringBuilder sb = this.f2460d;
        if (sb.length() > 0) {
            Log.d(this.c, sb.toString());
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        a();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i5, int i6) {
        for (int i7 = 0; i7 < i6; i7++) {
            char c = cArr[i5 + i7];
            if (c == '\n') {
                a();
            } else {
                this.f2460d.append(c);
            }
        }
    }
}
