package e4;

import m2.d0;
import v3.t0;
import v3.w0;
import v3.y1;
/* loaded from: classes.dex */
public abstract class a extends w0 {
    @Override // v3.w0
    public final boolean b() {
        return g().b();
    }

    @Override // v3.w0
    public final void c(y1 y1Var) {
        g().c(y1Var);
    }

    @Override // v3.w0
    public final void d(t0 t0Var) {
        g().d(t0Var);
    }

    @Override // v3.w0
    public final void e() {
        g().e();
    }

    public abstract w0 g();

    public final String toString() {
        g1.f C = d0.C(this);
        C.b(g(), "delegate");
        return C.toString();
    }
}
