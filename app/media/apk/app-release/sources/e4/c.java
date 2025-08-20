package e4;

import java.util.List;
import m2.d0;
/* loaded from: classes.dex */
public abstract class c extends v3.f {
    @Override // v3.f
    public final List c() {
        return t().c();
    }

    @Override // v3.f
    public final v3.f e() {
        return t().e();
    }

    @Override // v3.f
    public final Object f() {
        return t().f();
    }

    @Override // v3.f
    public final void o() {
        t().o();
    }

    @Override // v3.f
    public void p() {
        t().p();
    }

    @Override // v3.f
    public void s(List list) {
        t().s(list);
    }

    public abstract v3.f t();

    public String toString() {
        g1.f C = d0.C(this);
        C.b(t(), "delegate");
        return C.toString();
    }
}
