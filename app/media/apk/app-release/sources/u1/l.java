package u1;

import android.app.Activity;
/* loaded from: classes.dex */
public final /* synthetic */ class l implements e2.o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3052a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ x1.l f3053b;
    public final /* synthetic */ x1.e c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Activity f3054d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f3055e;

    public /* synthetic */ l(Object obj, x1.l lVar, x1.e eVar, Activity activity, int i5) {
        this.f3052a = i5;
        this.f3055e = obj;
        this.f3053b = lVar;
        this.c = eVar;
        this.f3054d = activity;
    }

    @Override // e2.o
    public final Object apply(Object obj) {
        int i5 = this.f3052a;
        Activity activity = this.f3054d;
        final x1.e eVar = this.c;
        x1.l lVar = this.f3053b;
        Object obj2 = this.f3055e;
        switch (i5) {
            case 0:
                final x1.a0 a0Var = (x1.a0) obj;
                a0Var.d();
                final x1.j0 j0Var = new x1.j0((x1.i0) obj2, lVar, eVar);
                a0Var.f3388d.a(new x1.z(a0Var, j0Var, 0));
                r0 r0Var = new r0() { // from class: u1.m
                    @Override // u1.r0
                    public final void remove() {
                        switch (r4) {
                            case 0:
                                x1.e eVar2 = eVar;
                                x1.a0 a0Var2 = a0Var;
                                x1.j0 j0Var2 = j0Var;
                                eVar2.c = true;
                                a0Var2.getClass();
                                a0Var2.f3388d.a(new x1.z(a0Var2, j0Var2, 1));
                                return;
                            default:
                                x1.e eVar3 = eVar;
                                x1.a0 a0Var3 = a0Var;
                                x1.j0 j0Var3 = j0Var;
                                eVar3.c = true;
                                a0Var3.getClass();
                                a0Var3.f3388d.a(new x1.z(a0Var3, j0Var3, 1));
                                return;
                        }
                    }
                };
                z3.d.c(activity, r0Var);
                return r0Var;
            default:
                final x1.a0 a0Var2 = (x1.a0) obj;
                x1.i0 i0Var = ((d1) obj2).f3008a;
                a0Var2.d();
                final x1.j0 j0Var2 = new x1.j0(i0Var, lVar, eVar);
                a0Var2.f3388d.a(new x1.z(a0Var2, j0Var2, 0));
                r0 r0Var2 = new r0() { // from class: u1.m
                    @Override // u1.r0
                    public final void remove() {
                        switch (r4) {
                            case 0:
                                x1.e eVar2 = eVar;
                                x1.a0 a0Var22 = a0Var2;
                                x1.j0 j0Var22 = j0Var2;
                                eVar2.c = true;
                                a0Var22.getClass();
                                a0Var22.f3388d.a(new x1.z(a0Var22, j0Var22, 1));
                                return;
                            default:
                                x1.e eVar3 = eVar;
                                x1.a0 a0Var3 = a0Var2;
                                x1.j0 j0Var3 = j0Var2;
                                eVar3.c = true;
                                a0Var3.getClass();
                                a0Var3.f3388d.a(new x1.z(a0Var3, j0Var3, 1));
                                return;
                        }
                    }
                };
                z3.d.c(activity, r0Var2);
                return r0Var2;
        }
    }
}
