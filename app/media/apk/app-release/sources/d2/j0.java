package d2;

import java.util.List;
import v3.y1;
/* loaded from: classes.dex */
public final class j0 extends x4.x {

    /* renamed from: a  reason: collision with root package name */
    public final k0 f931a;

    /* renamed from: b  reason: collision with root package name */
    public final List f932b;
    public final com.google.protobuf.n c;

    /* renamed from: d  reason: collision with root package name */
    public final y1 f933d;

    public j0(k0 k0Var, com.google.protobuf.m0 m0Var, com.google.protobuf.n nVar, y1 y1Var) {
        boolean z5;
        if (y1Var != null && k0Var != k0.f937e) {
            z5 = false;
        } else {
            z5 = true;
        }
        z3.d.x("Got cause for a target change that was not a removal", z5, new Object[0]);
        this.f931a = k0Var;
        this.f932b = m0Var;
        this.c = nVar;
        if (y1Var != null && !y1Var.e()) {
            this.f933d = y1Var;
        } else {
            this.f933d = null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j0.class != obj.getClass()) {
            return false;
        }
        j0 j0Var = (j0) obj;
        if (this.f931a != j0Var.f931a || !this.f932b.equals(j0Var.f932b) || !this.c.equals(j0Var.c)) {
            return false;
        }
        y1 y1Var = j0Var.f933d;
        y1 y1Var2 = this.f933d;
        if (y1Var2 != null) {
            if (y1Var != null && y1Var2.f3326a.equals(y1Var.f3326a)) {
                return true;
            }
            return false;
        } else if (y1Var == null) {
            return true;
        } else {
            return false;
        }
    }

    public final int hashCode() {
        int hashCode = (this.c.hashCode() + ((this.f932b.hashCode() + (this.f931a.hashCode() * 31)) * 31)) * 31;
        y1 y1Var = this.f933d;
        return hashCode + (y1Var != null ? y1Var.f3326a.hashCode() : 0);
    }

    public final String toString() {
        return "WatchTargetChange{changeType=" + this.f931a + ", targetIds=" + this.f932b + '}';
    }
}
