package x3;
/* loaded from: classes.dex */
public final class l4 implements v3.v0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v3.f f3858a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ o4 f3859b;

    public l4(o4 o4Var, v3.f fVar) {
        this.f3859b = o4Var;
        this.f3858a = fVar;
    }

    @Override // v3.v0
    public final void a(v3.u uVar) {
        v3.u0 n4Var;
        o4 o4Var = this.f3859b;
        o4Var.getClass();
        v3.t tVar = uVar.f3279a;
        if (tVar != v3.t.f3273g) {
            v3.t tVar2 = v3.t.f3271e;
            v3.t tVar3 = v3.t.f3272f;
            v3.g0 g0Var = o4Var.f3938f;
            if (tVar == tVar2 || tVar == tVar3) {
                g0Var.r();
            }
            if (o4Var.f3940h == tVar2) {
                if (tVar != v3.t.c) {
                    if (tVar == tVar3) {
                        o4Var.e();
                        return;
                    }
                } else {
                    return;
                }
            }
            int ordinal = tVar.ordinal();
            if (ordinal != 0) {
                v3.f fVar = this.f3858a;
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal == 3) {
                            n4Var = new y2(o4Var, fVar);
                        } else {
                            throw new IllegalArgumentException("Unsupported state:" + tVar);
                        }
                    } else {
                        n4Var = new n4(v3.s0.a(uVar.f3280b));
                    }
                } else {
                    n4Var = new n4(v3.s0.b(fVar, null));
                }
            } else {
                n4Var = new n4(v3.s0.f3266e);
            }
            o4Var.f3940h = tVar;
            g0Var.s(tVar, n4Var);
        }
    }
}
