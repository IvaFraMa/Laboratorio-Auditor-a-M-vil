package b2;
/* loaded from: classes.dex */
public final class q extends h {
    @Override // b2.h
    public final f a(a2.n nVar, f fVar, l1.p pVar) {
        z3.d.q("VerifyMutation should only be used in Transactions.", new Object[0]);
        throw null;
    }

    @Override // b2.h
    public final void b(a2.n nVar, j jVar) {
        z3.d.q("VerifyMutation should only be used in Transactions.", new Object[0]);
        throw null;
    }

    @Override // b2.h
    public final f d() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass()) {
            return false;
        }
        return e((q) obj);
    }

    public final int hashCode() {
        return f();
    }

    public final String toString() {
        return "VerifyMutation{" + g() + "}";
    }
}
