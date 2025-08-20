package x3;

import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class r0 {

    /* renamed from: a  reason: collision with root package name */
    public volatile Object f3988a;

    /* renamed from: b  reason: collision with root package name */
    public Object f3989b;

    public final l0 a(q4 q4Var) {
        v3.u0 u0Var = ((n3) this.f3989b).f3919y;
        if (((n3) this.f3989b).G.get()) {
            return ((n3) this.f3989b).E;
        }
        if (u0Var == null) {
            ((n3) this.f3989b).f3908m.execute(new v0(4, this));
            return ((n3) this.f3989b).E;
        }
        l0 f6 = t1.f(u0Var.a(q4Var), Boolean.TRUE.equals(q4Var.f3984a.f3183h));
        if (f6 != null) {
            return f6;
        }
        return ((n3) this.f3989b).E;
    }

    public final void b(v3.t tVar) {
        m2.d0.j(tVar, "newState");
        if (((v3.t) this.f3988a) != tVar && ((v3.t) this.f3988a) != v3.t.f3273g) {
            this.f3988a = tVar;
            if (((ArrayList) this.f3989b).isEmpty()) {
                return;
            }
            this.f3989b = new ArrayList();
            Iterator it = ((ArrayList) this.f3989b).iterator();
            while (it.hasNext()) {
                q0 q0Var = (q0) it.next();
                q0Var.f3976b.execute(q0Var.f3975a);
            }
        }
    }
}
