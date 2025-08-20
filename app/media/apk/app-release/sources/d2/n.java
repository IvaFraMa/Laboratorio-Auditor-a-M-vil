package d2;

import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import java.util.concurrent.Executor;
import v3.e1;
import v3.g1;
import v3.j1;
/* loaded from: classes.dex */
public final class n extends v3.f {

    /* renamed from: f  reason: collision with root package name */
    public static final e1 f956f;

    /* renamed from: g  reason: collision with root package name */
    public static final e1 f957g;

    /* renamed from: d  reason: collision with root package name */
    public final h4.i f958d;

    /* renamed from: e  reason: collision with root package name */
    public final h4.i f959e;

    static {
        a.a aVar = j1.f3209d;
        BitSet bitSet = g1.f3193d;
        f956f = new e1("Authorization", aVar);
        f957g = new e1("x-firebase-appcheck", aVar);
    }

    public n(h4.i iVar, h4.i iVar2) {
        this.f958d = iVar;
        this.f959e = iVar2;
    }

    @Override // v3.f
    public final void a(x3.k kVar, Executor executor, v3.g0 g0Var) {
        f1.p q3;
        f1.p n5 = this.f958d.n();
        f1.p n6 = this.f959e.n();
        List<f1.h> asList = Arrays.asList(n5, n6);
        if (asList != null && !asList.isEmpty()) {
            for (f1.h hVar : asList) {
                if (hVar == null) {
                    throw new NullPointerException("null tasks are not accepted");
                }
            }
            q3 = new f1.p();
            f1.k kVar2 = new f1.k(asList.size(), q3);
            for (f1.h hVar2 : asList) {
                f1.o oVar = f1.j.f1236b;
                hVar2.e(oVar, kVar2);
                hVar2.d(oVar, kVar2);
                hVar2.a(oVar, kVar2);
            }
        } else {
            q3 = x4.x.q(null);
        }
        q3.c(e2.m.f1089b, new z1.m(n5, g0Var, n6, 2));
    }
}
