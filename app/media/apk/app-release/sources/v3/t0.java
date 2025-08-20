package v3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class t0 {

    /* renamed from: a  reason: collision with root package name */
    public final List f3275a;

    /* renamed from: b  reason: collision with root package name */
    public final c f3276b;
    public final Object c;

    public t0(List list, c cVar, Object obj) {
        m2.d0.j(list, "addresses");
        this.f3275a = Collections.unmodifiableList(new ArrayList(list));
        m2.d0.j(cVar, "attributes");
        this.f3276b = cVar;
        this.c = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t0) {
            t0 t0Var = (t0) obj;
            return x4.x.n(this.f3275a, t0Var.f3275a) && x4.x.n(this.f3276b, t0Var.f3276b) && x4.x.n(this.c, t0Var.c);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3275a, this.f3276b, this.c});
    }

    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.b(this.f3275a, "addresses");
        C.b(this.f3276b, "attributes");
        C.b(this.c, "loadBalancingPolicyConfig");
        return C.toString();
    }
}
