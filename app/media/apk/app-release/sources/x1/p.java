package x1;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import m2.h2;
/* loaded from: classes.dex */
public class p extends q {

    /* renamed from: a  reason: collision with root package name */
    public final o f3502a;

    /* renamed from: b  reason: collision with root package name */
    public final h2 f3503b;
    public final a2.m c;

    public p(a2.m mVar, o oVar, h2 h2Var) {
        this.c = mVar;
        this.f3502a = oVar;
        this.f3503b = h2Var;
    }

    public static p e(a2.m mVar, o oVar, h2 h2Var) {
        boolean equals = mVar.equals(a2.m.f43d);
        o oVar2 = o.f3491k;
        o oVar3 = o.f3490j;
        o oVar4 = o.f3493m;
        o oVar5 = o.f3492l;
        boolean z5 = true;
        if (equals) {
            if (oVar == oVar5) {
                return new c0(mVar, h2Var, 0);
            }
            if (oVar == oVar4) {
                return new c0(mVar, h2Var, 1);
            }
            z3.d.x(a2.l.o(new StringBuilder(), oVar.c, "queries don't make sense on document keys"), (oVar == oVar3 || oVar == oVar2) ? false : false, new Object[0]);
            return new c0(mVar, oVar, h2Var);
        } else if (oVar == oVar3) {
            return new d(mVar, h2Var, 1);
        } else {
            if (oVar == oVar5) {
                p pVar = new p(mVar, oVar5, h2Var);
                z3.d.x("InFilter expects an ArrayValue", a2.r.f(h2Var), new Object[0]);
                return pVar;
            } else if (oVar == oVar2) {
                return new d(mVar, h2Var, 0);
            } else {
                if (oVar == oVar4) {
                    return new d(mVar, h2Var, 2);
                }
                return new p(mVar, oVar, h2Var);
            }
        }
    }

    @Override // x1.q
    public final String a() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.c.c());
        sb.append(this.f3502a.c);
        h2 h2Var = a2.r.f53a;
        StringBuilder sb2 = new StringBuilder();
        a2.r.a(sb2, this.f3503b);
        sb.append(sb2.toString());
        return sb.toString();
    }

    @Override // x1.q
    public final List b() {
        return Collections.singletonList(this);
    }

    @Override // x1.q
    public final List c() {
        return Collections.singletonList(this);
    }

    @Override // x1.q
    public boolean d(a2.g gVar) {
        h2 f6 = ((a2.n) gVar).f48f.f(this.c);
        o oVar = o.f3487g;
        o oVar2 = this.f3502a;
        h2 h2Var = this.f3503b;
        if (oVar2 == oVar) {
            if (f6 == null || !g(a2.r.b(f6, h2Var))) {
                return false;
            }
            return true;
        } else if (f6 == null || a2.r.l(f6) != a2.r.l(h2Var) || !g(a2.r.b(f6, h2Var))) {
            return false;
        } else {
            return true;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f3502a == pVar.f3502a && this.c.equals(pVar.c) && this.f3503b.equals(pVar.f3503b);
    }

    public final boolean f() {
        return Arrays.asList(o.f3484d, o.f3485e, o.f3488h, o.f3489i, o.f3487g, o.f3493m).contains(this.f3502a);
    }

    public final boolean g(int i5) {
        o oVar = this.f3502a;
        int ordinal = oVar.ordinal();
        if (ordinal == 0) {
            return i5 < 0;
        } else if (ordinal == 1) {
            return i5 <= 0;
        } else if (ordinal == 2) {
            return i5 == 0;
        } else if (ordinal == 3) {
            return i5 != 0;
        } else if (ordinal == 4) {
            return i5 > 0;
        } else if (ordinal == 5) {
            return i5 >= 0;
        } else {
            z3.d.q("Unknown FieldFilter operator: %s", oVar);
            throw null;
        }
    }

    public final int hashCode() {
        int hashCode = this.c.hashCode();
        return this.f3503b.hashCode() + ((hashCode + ((this.f3502a.hashCode() + 1147) * 31)) * 31);
    }

    public final String toString() {
        return a();
    }
}
