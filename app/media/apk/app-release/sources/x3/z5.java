package x3;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class z5 {

    /* renamed from: a  reason: collision with root package name */
    public final v3.y0 f4170a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4171b;

    public z5(v3.y0 y0Var, Object obj) {
        this.f4170a = y0Var;
        this.f4171b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z5.class != obj.getClass()) {
            return false;
        }
        z5 z5Var = (z5) obj;
        return x4.x.n(this.f4170a, z5Var.f4170a) && x4.x.n(this.f4171b, z5Var.f4171b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4170a, this.f4171b});
    }

    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.b(this.f4170a, "provider");
        C.b(this.f4171b, "config");
        return C.toString();
    }
}
