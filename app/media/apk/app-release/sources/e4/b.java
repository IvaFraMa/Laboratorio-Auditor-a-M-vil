package e4;

import java.util.concurrent.ScheduledExecutorService;
import m2.d0;
import v3.d2;
import v3.g0;
import v3.r0;
/* loaded from: classes.dex */
public abstract class b extends g0 {
    @Override // v3.g0
    public v3.f j(r0 r0Var) {
        return t().j(r0Var);
    }

    @Override // v3.g0
    public final v3.f l() {
        return t().l();
    }

    @Override // v3.g0
    public final ScheduledExecutorService m() {
        return t().m();
    }

    @Override // v3.g0
    public final d2 n() {
        return t().n();
    }

    @Override // v3.g0
    public final void r() {
        t().r();
    }

    public abstract g0 t();

    public final String toString() {
        g1.f C = d0.C(this);
        C.b(t(), "delegate");
        return C.toString();
    }
}
