package d2;

import java.util.List;
/* loaded from: classes.dex */
public final class h0 extends x4.x {

    /* renamed from: a  reason: collision with root package name */
    public final List f923a;

    /* renamed from: b  reason: collision with root package name */
    public final List f924b;
    public final a2.i c;

    /* renamed from: d  reason: collision with root package name */
    public final a2.n f925d;

    public h0(List list, com.google.protobuf.m0 m0Var, a2.i iVar, a2.n nVar) {
        this.f923a = list;
        this.f924b = m0Var;
        this.c = iVar;
        this.f925d = nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h0.class != obj.getClass()) {
            return false;
        }
        h0 h0Var = (h0) obj;
        if (this.f923a.equals(h0Var.f923a) && this.f924b.equals(h0Var.f924b) && this.c.equals(h0Var.c)) {
            a2.n nVar = h0Var.f925d;
            a2.n nVar2 = this.f925d;
            return nVar2 != null ? nVar2.equals(nVar) : nVar == null;
        }
        return false;
    }

    public final int hashCode() {
        int i5;
        int hashCode = this.f924b.hashCode();
        int hashCode2 = (this.c.c.hashCode() + ((hashCode + (this.f923a.hashCode() * 31)) * 31)) * 31;
        a2.n nVar = this.f925d;
        if (nVar != null) {
            i5 = nVar.hashCode();
        } else {
            i5 = 0;
        }
        return hashCode2 + i5;
    }

    public final String toString() {
        return "DocumentChange{updatedTargetIds=" + this.f923a + ", removedTargetIds=" + this.f924b + ", key=" + this.c + ", newDocument=" + this.f925d + '}';
    }
}
