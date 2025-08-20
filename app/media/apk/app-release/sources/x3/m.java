package x3;

import java.io.InputStream;
import java.util.ArrayDeque;
/* loaded from: classes.dex */
public final class m implements x3 {

    /* renamed from: a  reason: collision with root package name */
    public final j f3864a;

    /* renamed from: b  reason: collision with root package name */
    public final x3 f3865b;
    public final ArrayDeque c = new ArrayDeque();

    public m(x3 x3Var, w1 w1Var) {
        this.f3865b = x3Var;
        this.f3864a = w1Var;
    }

    @Override // x3.x3
    public final void a(h6 h6Var) {
        while (true) {
            InputStream next = h6Var.next();
            if (next == null) {
                return;
            }
            this.c.add(next);
        }
    }

    @Override // x3.x3
    public final void b(Throwable th) {
        ((y3.k) this.f3864a).q(new y1(this, th, 2));
    }

    @Override // x3.x3
    public final void c(boolean z5) {
        ((y3.k) this.f3864a).q(new l(this, z5, 0));
    }

    @Override // x3.x3
    public final void d(int i5) {
        ((y3.k) this.f3864a).q(new n0.o(i5, 3, this));
    }
}
