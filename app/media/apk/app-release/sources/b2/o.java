package b2;

import java.util.HashMap;
import java.util.List;
/* loaded from: classes.dex */
public final class o extends h {

    /* renamed from: d  reason: collision with root package name */
    public final a2.o f422d;

    public o(a2.i iVar, a2.o oVar, m mVar, List list) {
        super(iVar, mVar, list);
        this.f422d = oVar;
    }

    @Override // b2.h
    public final f a(a2.n nVar, f fVar, l1.p pVar) {
        j(nVar);
        if (!this.f410b.b(nVar)) {
            return fVar;
        }
        HashMap h5 = h(pVar, nVar);
        a2.o oVar = new a2.o(this.f422d.b());
        oVar.h(h5);
        nVar.a(nVar.f46d, oVar);
        nVar.f49g = 1;
        nVar.f46d = a2.q.f52d;
        return null;
    }

    @Override // b2.h
    public final void b(a2.n nVar, j jVar) {
        j(nVar);
        a2.o oVar = new a2.o(this.f422d.b());
        oVar.h(i(nVar, jVar.f415b));
        nVar.a(jVar.f414a, oVar);
        nVar.f49g = 2;
    }

    @Override // b2.h
    public final f d() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        return e(oVar) && this.f422d.equals(oVar.f422d) && this.c.equals(oVar.c);
    }

    public final int hashCode() {
        return this.f422d.hashCode() + (f() * 31);
    }

    public final String toString() {
        return "SetMutation{" + g() + ", value=" + this.f422d + "}";
    }
}
