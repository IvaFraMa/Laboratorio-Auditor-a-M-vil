package v3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class p1 {

    /* renamed from: a  reason: collision with root package name */
    public final List f3249a;

    /* renamed from: b  reason: collision with root package name */
    public final c f3250b;
    public final o1 c;

    public p1(List list, c cVar, o1 o1Var) {
        this.f3249a = Collections.unmodifiableList(new ArrayList(list));
        m2.d0.j(cVar, "attributes");
        this.f3250b = cVar;
        this.c = o1Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p1) {
            p1 p1Var = (p1) obj;
            return x4.x.n(this.f3249a, p1Var.f3249a) && x4.x.n(this.f3250b, p1Var.f3250b) && x4.x.n(this.c, p1Var.c);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3249a, this.f3250b, this.c});
    }

    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.b(this.f3249a, "addresses");
        C.b(this.f3250b, "attributes");
        C.b(this.c, "serviceConfig");
        return C.toString();
    }
}
