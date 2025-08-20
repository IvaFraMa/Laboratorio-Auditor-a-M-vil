package v3;

import java.util.Map;
/* loaded from: classes.dex */
public abstract class y0 extends m2.d0 {
    public abstract String F();

    public abstract int G();

    public abstract boolean H();

    public abstract o1 I(Map map);

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.b(F(), "policy");
        C.d(String.valueOf(G()), "priority");
        C.c("available", H());
        return C.toString();
    }
}
