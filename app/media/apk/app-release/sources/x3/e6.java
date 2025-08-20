package x3;

import java.io.Closeable;
/* loaded from: classes.dex */
public final class e6 implements x3 {

    /* renamed from: a  reason: collision with root package name */
    public final x3 f3695a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3696b;

    public e6(w1 w1Var) {
        this.f3695a = w1Var;
    }

    @Override // x3.x3
    public final void a(h6 h6Var) {
        if (this.f3696b) {
            if (h6Var instanceof Closeable) {
                t1.b((Closeable) h6Var);
                return;
            }
            return;
        }
        this.f3695a.a(h6Var);
    }

    @Override // x3.x3
    public final void b(Throwable th) {
        this.f3696b = true;
        this.f3695a.b(th);
    }

    @Override // x3.x3
    public final void c(boolean z5) {
        this.f3696b = true;
        this.f3695a.c(z5);
    }

    @Override // x3.x3
    public final void d(int i5) {
        this.f3695a.d(i5);
    }
}
