package x3;

import java.util.Arrays;
import java.util.Map;
/* loaded from: classes.dex */
public final class y5 {

    /* renamed from: a  reason: collision with root package name */
    public final String f4134a;

    /* renamed from: b  reason: collision with root package name */
    public final Map f4135b;

    public y5(String str, Map map) {
        m2.d0.j(str, "policyName");
        this.f4134a = str;
        m2.d0.j(map, "rawConfigValue");
        this.f4135b = map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y5) {
            y5 y5Var = (y5) obj;
            return this.f4134a.equals(y5Var.f4134a) && this.f4135b.equals(y5Var.f4135b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4134a, this.f4135b});
    }

    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.b(this.f4134a, "policyName");
        C.b(this.f4135b, "rawConfigValue");
        return C.toString();
    }
}
