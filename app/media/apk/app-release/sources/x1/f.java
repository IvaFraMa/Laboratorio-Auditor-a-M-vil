package x1;

import java.util.List;
import m2.h2;
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3408a;

    /* renamed from: b  reason: collision with root package name */
    public final List f3409b;

    public f(List list, boolean z5) {
        this.f3409b = list;
        this.f3408a = z5;
    }

    public final int a(List list, a2.g gVar) {
        boolean z5;
        boolean z6;
        int b6;
        List list2 = this.f3409b;
        if (list2.size() <= list.size()) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("Bound has more components than query's orderBy", z5, new Object[0]);
        int i5 = 0;
        for (int i6 = 0; i6 < list2.size(); i6++) {
            g0 g0Var = (g0) list.get(i6);
            h2 h2Var = (h2) list2.get(i6);
            if (g0Var.f3427b.equals(a2.m.f43d)) {
                z3.d.x("Bound has a non-key value where the key path is being used %s", a2.r.i(h2Var), h2Var);
                b6 = a2.i.c(h2Var.O()).compareTo(((a2.n) gVar).f45b);
            } else {
                h2 f6 = ((a2.n) gVar).f48f.f(g0Var.f3427b);
                if (f6 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z3.d.x("Field should exist since document matched the orderBy already.", z6, new Object[0]);
                b6 = a2.r.b(h2Var, f6);
            }
            if (q.c0.b(g0Var.f3426a, 2)) {
                b6 *= -1;
            }
            i5 = b6;
            if (i5 != 0) {
                break;
            }
        }
        return i5;
    }

    public final String b() {
        StringBuilder sb = new StringBuilder();
        boolean z5 = true;
        for (h2 h2Var : this.f3409b) {
            if (!z5) {
                sb.append(",");
            }
            h2 h2Var2 = a2.r.f53a;
            StringBuilder sb2 = new StringBuilder();
            a2.r.a(sb2, h2Var);
            sb.append(sb2.toString());
            z5 = false;
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        return this.f3408a == fVar.f3408a && this.f3409b.equals(fVar.f3409b);
    }

    public final int hashCode() {
        return this.f3409b.hashCode() + ((this.f3408a ? 1 : 0) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Bound(inclusive=");
        sb.append(this.f3408a);
        sb.append(", position=");
        int i5 = 0;
        while (true) {
            List list = this.f3409b;
            if (i5 < list.size()) {
                if (i5 > 0) {
                    sb.append(" and ");
                }
                h2 h2Var = a2.r.f53a;
                StringBuilder sb2 = new StringBuilder();
                a2.r.a(sb2, (h2) list.get(i5));
                sb.append(sb2.toString());
                i5++;
            } else {
                sb.append(")");
                return sb.toString();
            }
        }
    }
}
