package x1;

import m2.h2;
/* loaded from: classes.dex */
public final class d extends p {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f3401d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a2.m mVar, h2 h2Var, int i5) {
        super(mVar, o.f3491k, h2Var);
        this.f3401d = i5;
        if (i5 != 1) {
            if (i5 != 2) {
                z3.d.x("ArrayContainsAnyFilter expects an ArrayValue", a2.r.f(h2Var), new Object[0]);
                return;
            }
            super(mVar, o.f3493m, h2Var);
            z3.d.x("NotInFilter expects an ArrayValue", a2.r.f(h2Var), new Object[0]);
            return;
        }
        super(mVar, o.f3490j, h2Var);
    }

    @Override // x1.p, x1.q
    public final boolean d(a2.g gVar) {
        int i5 = this.f3401d;
        boolean z5 = true;
        a2.m mVar = this.c;
        h2 h2Var = this.f3503b;
        switch (i5) {
            case 0:
                h2 f6 = ((a2.n) gVar).f48f.f(mVar);
                if (a2.r.f(f6)) {
                    for (h2 h2Var2 : f6.G().a()) {
                        if (a2.r.d(h2Var.G(), h2Var2)) {
                            return true;
                        }
                    }
                }
                return false;
            case 1:
                h2 f7 = ((a2.n) gVar).f48f.f(mVar);
                if (a2.r.f(f7) && a2.r.d(f7.G(), h2Var)) {
                    return true;
                }
                return false;
            default:
                if (a2.r.d(h2Var.G(), a2.r.f54b)) {
                    return false;
                }
                h2 f8 = ((a2.n) gVar).f48f.f(mVar);
                return (f8 == null || a2.r.d(h2Var.G(), f8)) ? false : false;
        }
    }
}
