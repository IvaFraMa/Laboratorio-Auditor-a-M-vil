package v3;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class o1 {

    /* renamed from: a  reason: collision with root package name */
    public final y1 f3243a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f3244b;

    public o1(Object obj) {
        this.f3244b = obj;
        this.f3243a = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o1.class != obj.getClass()) {
            return false;
        }
        o1 o1Var = (o1) obj;
        return x4.x.n(this.f3243a, o1Var.f3243a) && x4.x.n(this.f3244b, o1Var.f3244b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3243a, this.f3244b});
    }

    public final String toString() {
        Object obj = this.f3244b;
        if (obj != null) {
            g1.f C = m2.d0.C(this);
            C.b(obj, "config");
            return C.toString();
        }
        g1.f C2 = m2.d0.C(this);
        C2.b(this.f3243a, "error");
        return C2.toString();
    }

    public o1(y1 y1Var) {
        this.f3244b = null;
        m2.d0.j(y1Var, "status");
        this.f3243a = y1Var;
        m2.d0.c(y1Var, "cannot use OK status: %s", !y1Var.e());
    }
}
