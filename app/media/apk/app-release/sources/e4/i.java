package e4;

import m2.d0;
import v3.g0;
import v3.r0;
import v3.u0;
import v3.v0;
import v3.w0;
/* loaded from: classes.dex */
public final class i extends b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1130a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1131b;

    public i(j jVar) {
        this.f1131b = jVar;
    }

    @Override // e4.b, v3.g0
    public final v3.f j(r0 r0Var) {
        switch (this.f1130a) {
            case 0:
                v0 v0Var = (v0) r0Var.a();
                v3.f j5 = super.j(r0Var);
                if (v0Var != null) {
                    v3.c d6 = j5.d();
                    if (d6.f3156a.get(w0.f3301d) == null) {
                        return new h(j5, v0Var);
                    }
                    return j5;
                }
                return j5;
            default:
                return super.j(r0Var);
        }
    }

    @Override // v3.g0
    public final void s(v3.t tVar, u0 u0Var) {
        switch (this.f1130a) {
            case 1:
                j jVar = (j) this.f1131b;
                if (jVar.f1138h.f1179f.containsKey(jVar.f1132a)) {
                    jVar.f1135e = tVar;
                    jVar.f1136f = u0Var;
                    if (!jVar.f1137g) {
                        z zVar = jVar.f1138h;
                        if (!zVar.f1181h) {
                            if (tVar == v3.t.f3272f) {
                                jVar.c.e();
                            }
                            zVar.k();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                t().s(tVar, u0Var);
                return;
        }
    }

    @Override // e4.b
    public final g0 t() {
        int i5 = this.f1130a;
        Object obj = this.f1131b;
        switch (i5) {
            case 0:
                return (g0) obj;
            default:
                return ((j) obj).f1138h.f1180g;
        }
    }

    public /* synthetic */ i(j jVar, int i5) {
        this(jVar);
    }

    public i(g0 g0Var) {
        d0.j(g0Var, "helper");
        this.f1131b = g0Var;
    }
}
