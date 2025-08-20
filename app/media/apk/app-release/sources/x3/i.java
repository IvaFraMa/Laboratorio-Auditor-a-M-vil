package x3;

import java.io.Closeable;
/* loaded from: classes.dex */
public final class i extends o0.h0 implements Closeable {

    /* renamed from: f  reason: collision with root package name */
    public final Closeable f3776f;

    public i(k kVar, y1 y1Var, g gVar) {
        super(kVar, y1Var);
        this.f3776f = gVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f3776f.close();
    }
}
