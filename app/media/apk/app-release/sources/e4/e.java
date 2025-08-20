package e4;

import java.util.List;
import m2.d0;
import v3.c0;
import v3.g0;
import v3.r0;
import v3.u0;
import v3.w0;
/* loaded from: classes.dex */
public final class e extends b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1114a = 0;

    /* renamed from: b  reason: collision with root package name */
    public Object f1115b;
    public final /* synthetic */ w0 c;

    public e(f fVar) {
        this.c = fVar;
    }

    @Override // e4.b, v3.g0
    public final v3.f j(r0 r0Var) {
        switch (this.f1114a) {
            case 1:
                v vVar = (v) this.c;
                t tVar = new t(vVar, r0Var, (g0) this.f1115b);
                List list = r0Var.f3258b;
                if (v.g(list) && vVar.f1168f.containsKey(((c0) list.get(0)).f3158a.get(0))) {
                    l lVar = (l) vVar.f1168f.get(((c0) list.get(0)).f3158a.get(0));
                    lVar.a(tVar);
                    if (lVar.f1143d != null) {
                        tVar.u();
                    }
                }
                return tVar;
            default:
                return super.j(r0Var);
        }
    }

    @Override // v3.g0
    public final void s(v3.t tVar, u0 u0Var) {
        boolean z5;
        switch (this.f1114a) {
            case 0:
                w0 w0Var = (w0) this.f1115b;
                f fVar = (f) this.c;
                w0 w0Var2 = fVar.f1122k;
                v3.t tVar2 = v3.t.f3270d;
                if (w0Var == w0Var2) {
                    d0.n("there's pending lb while current lb has been out of READY", fVar.f1125n);
                    fVar.f1123l = tVar;
                    fVar.f1124m = u0Var;
                    if (tVar != tVar2) {
                        return;
                    }
                } else if (w0Var == fVar.f1120i) {
                    if (tVar == tVar2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    fVar.f1125n = z5;
                    if (z5 || w0Var2 == fVar.f1117f) {
                        fVar.f1118g.s(tVar, u0Var);
                        return;
                    }
                } else {
                    return;
                }
                fVar.h();
                return;
            default:
                ((g0) this.f1115b).s(tVar, new s(u0Var));
                return;
        }
    }

    @Override // e4.b
    public final g0 t() {
        switch (this.f1114a) {
            case 0:
                return ((f) this.c).f1118g;
            default:
                return (g0) this.f1115b;
        }
    }

    public e(v vVar, g0 g0Var) {
        this.c = vVar;
        this.f1115b = new i(g0Var);
    }
}
