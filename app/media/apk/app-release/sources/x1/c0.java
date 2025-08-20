package x1;

import java.util.ArrayList;
import java.util.List;
import m2.h2;
/* loaded from: classes.dex */
public final class c0 extends p {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f3399d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f3400e;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c0(a2.m r2, m2.h2 r3, int r4) {
        /*
            r1 = this;
            r1.f3399d = r4
            r0 = 1
            if (r4 == r0) goto L19
            x1.o r4 = x1.o.f3492l
            r1.<init>(r2, r4, r3)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f3400e = r2
            java.util.ArrayList r3 = h(r4, r3)
            r2.addAll(r3)
            return
        L19:
            x1.o r4 = x1.o.f3493m
            r1.<init>(r2, r4, r3)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f3400e = r2
            java.util.ArrayList r3 = h(r4, r3)
            r2.addAll(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.c0.<init>(a2.m, m2.h2, int):void");
    }

    public static ArrayList h(o oVar, h2 h2Var) {
        boolean z5;
        if (oVar != o.f3492l && oVar != o.f3493m) {
            z5 = false;
        } else {
            z5 = true;
        }
        z3.d.x("extractDocumentKeysFromArrayValue requires IN or NOT_IN operators", z5, new Object[0]);
        z3.d.x("KeyFieldInFilter/KeyFieldNotInFilter expects an ArrayValue", a2.r.f(h2Var), new Object[0]);
        ArrayList arrayList = new ArrayList();
        for (h2 h2Var2 : h2Var.G().a()) {
            z3.d.x(a2.l.o(new StringBuilder("Comparing on key with "), oVar.c, ", but an array value was not a ReferenceValue"), a2.r.i(h2Var2), new Object[0]);
            arrayList.add(a2.i.c(h2Var2.O()));
        }
        return arrayList;
    }

    @Override // x1.p, x1.q
    public final boolean d(a2.g gVar) {
        int i5 = this.f3399d;
        Object obj = this.f3400e;
        switch (i5) {
            case 0:
                return ((List) obj).contains(((a2.n) gVar).f45b);
            case 1:
                return !((List) obj).contains(((a2.n) gVar).f45b);
            default:
                return g(((a2.n) gVar).f45b.compareTo((a2.i) obj));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(a2.m mVar, o oVar, h2 h2Var) {
        super(mVar, oVar, h2Var);
        this.f3399d = 2;
        z3.d.x("KeyFieldFilter expects a ReferenceValue", a2.r.i(h2Var), new Object[0]);
        this.f3400e = a2.i.c(h2Var.O());
    }
}
