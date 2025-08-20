package x3;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class g3 extends v3.g0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k3 f3721a;

    public g3(k3 k3Var) {
        this.f3721a = k3Var;
    }

    @Override // v3.g0
    public final String i() {
        return this.f3721a.f3816b;
    }

    @Override // v3.g0
    public final v3.g o(v3.n1 n1Var, v3.e eVar) {
        Executor executor;
        ScheduledExecutorService m5;
        n3 n3Var = this.f3721a.f3817d;
        Logger logger = n3.f3887d0;
        n3Var.getClass();
        Executor executor2 = eVar.f3178b;
        if (executor2 == null) {
            executor = n3Var.f3903h;
        } else {
            executor = executor2;
        }
        n3 n3Var2 = this.f3721a.f3817d;
        r0 r0Var = n3Var2.f3895a0;
        if (n3Var2.J) {
            m5 = null;
        } else {
            m5 = this.f3721a.f3817d.f3901f.c.m();
        }
        h0 h0Var = new h0(n1Var, executor, eVar, r0Var, m5, this.f3721a.f3817d.M);
        this.f3721a.f3817d.getClass();
        h0Var.f3744q = false;
        n3 n3Var3 = this.f3721a.f3817d;
        h0Var.f3745r = n3Var3.f3909n;
        h0Var.f3746s = n3Var3.f3910o;
        return h0Var;
    }
}
