package x3;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class q4 {

    /* renamed from: a  reason: collision with root package name */
    public final v3.e f3984a;

    /* renamed from: b  reason: collision with root package name */
    public final v3.j1 f3985b;
    public final v3.n1 c;

    public q4(v3.n1 n1Var, v3.j1 j1Var, v3.e eVar) {
        m2.d0.j(n1Var, "method");
        this.c = n1Var;
        m2.d0.j(j1Var, "headers");
        this.f3985b = j1Var;
        m2.d0.j(eVar, "callOptions");
        this.f3984a = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q4.class != obj.getClass()) {
            return false;
        }
        q4 q4Var = (q4) obj;
        return x4.x.n(this.f3984a, q4Var.f3984a) && x4.x.n(this.f3985b, q4Var.f3985b) && x4.x.n(this.c, q4Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3984a, this.f3985b, this.c});
    }

    public final String toString() {
        return "[method=" + this.c + " headers=" + this.f3985b + " callOptions=" + this.f3984a + "]";
    }
}
