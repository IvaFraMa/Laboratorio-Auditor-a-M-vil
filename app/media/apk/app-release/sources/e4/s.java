package e4;

import v3.s0;
import v3.u0;
import x3.q4;
/* loaded from: classes.dex */
public final class s extends u0 {

    /* renamed from: a  reason: collision with root package name */
    public final u0 f1159a;

    public s(u0 u0Var) {
        this.f1159a = u0Var;
    }

    @Override // v3.u0
    public final s0 a(q4 q4Var) {
        s0 a6 = this.f1159a.a(q4Var);
        v3.f fVar = a6.f3267a;
        if (fVar != null) {
            v3.c d6 = fVar.d();
            return s0.b(fVar, new r((l) d6.f3156a.get(v.f1167n), a6.f3268b));
        }
        return a6;
    }
}
