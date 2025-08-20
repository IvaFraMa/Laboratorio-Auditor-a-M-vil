package b2;
/* loaded from: classes.dex */
public final class e extends h {
    @Override // b2.h
    public final f a(a2.n nVar, f fVar, l1.p pVar) {
        j(nVar);
        if (this.f410b.b(nVar)) {
            nVar.b(nVar.f46d);
            nVar.f49g = 1;
            nVar.f46d = a2.q.f52d;
            return null;
        }
        return fVar;
    }

    @Override // b2.h
    public final void b(a2.n nVar, j jVar) {
        j(nVar);
        z3.d.x("Transform results received by DeleteMutation.", jVar.f415b.isEmpty(), new Object[0]);
        nVar.b(jVar.f414a);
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
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        return e((e) obj);
    }

    public final int hashCode() {
        return f();
    }

    public final String toString() {
        return "DeleteMutation{" + g() + "}";
    }
}
