package x1;

import android.content.Context;
import u1.a1;
import u1.z0;
import z1.b1;
import z1.h1;
/* loaded from: classes.dex */
public final class l0 extends f0 {
    @Override // x1.f0
    public final h1 a(g gVar) {
        v0.g gVar2 = this.c;
        z3.d.y(gVar2, "persistence not initialized yet", new Object[0]);
        z1.y yVar = (z1.y) ((b1) gVar2).f4433i.f4578e;
        z1.r d6 = d();
        yVar.getClass();
        return new z1.v(yVar, (e2.g) gVar.f3420d, d6);
    }

    @Override // x1.f0
    public final z1.g b(g gVar) {
        v0.g gVar2 = this.c;
        z3.d.y(gVar2, "persistence not initialized yet", new Object[0]);
        return new z1.g(gVar2, (e2.g) gVar.f3420d, d());
    }

    @Override // x1.f0
    public final v0.g c(g gVar) {
        long j5;
        d2.x xVar = (d2.x) this.f3411b.f2204d;
        z3.d.y(xVar, "remoteSerializer not initialized yet", new Object[0]);
        l0.j jVar = new l0.j(10, xVar);
        u1.l0 l0Var = this.f3410a;
        u1.v0 v0Var = l0Var.f3059e;
        if (v0Var != null) {
            if (v0Var instanceof a1) {
                j5 = ((a1) v0Var).f3001a;
            } else {
                u1.w0 w0Var = (u1.w0) v0Var;
                j5 = -1;
            }
        } else {
            j5 = l0Var.f3058d;
        }
        z0 z0Var = new z0(j5);
        i iVar = (i) gVar.f3421e;
        return new b1((Context) gVar.c, (String) iVar.f3434d, (a2.f) iVar.c, jVar, z0Var);
    }
}
