package u1;

import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public final /* synthetic */ class k implements r {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3048a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f3049b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k(Object obj, int i5, Object obj2) {
        this.f3048a = i5;
        this.c = obj;
        this.f3049b = obj2;
    }

    @Override // u1.r
    public final void a(Object obj, j0 j0Var) {
        boolean z5;
        q qVar;
        int i5 = this.f3048a;
        boolean z6 = true;
        Object obj2 = this.f3049b;
        Object obj3 = this.c;
        switch (i5) {
            case 0:
                o oVar = (o) obj3;
                r rVar = (r) obj2;
                x1.w0 w0Var = (x1.w0) obj;
                oVar.getClass();
                if (j0Var != null) {
                    rVar.a(null, j0Var);
                    return;
                }
                if (w0Var != null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z3.d.x("Got event without value or error set", z5, new Object[0]);
                if (w0Var.f3551b.c.size() > 1) {
                    z6 = false;
                }
                z3.d.x("Too many documents returned on a document query", z6, new Object[0]);
                a2.i iVar = oVar.f3075a;
                a2.g gVar = (a2.g) w0Var.f3551b.c.g(iVar);
                FirebaseFirestore firebaseFirestore = oVar.f3076b;
                boolean z7 = w0Var.f3553e;
                if (gVar != null) {
                    a2.n nVar = (a2.n) gVar;
                    qVar = new q(firebaseFirestore, nVar.f45b, gVar, z7, w0Var.f3554f.c.f(nVar.f45b));
                } else {
                    qVar = new q(firebaseFirestore, iVar, null, z7, false);
                }
                rVar.a(qVar, null);
                return;
            case 1:
                d1 d1Var = (d1) obj3;
                r rVar2 = (r) obj2;
                x1.w0 w0Var2 = (x1.w0) obj;
                d1Var.getClass();
                if (j0Var != null) {
                    rVar2.a(null, j0Var);
                    return;
                }
                if (w0Var2 == null) {
                    z6 = false;
                }
                z3.d.x("Got event without value or error set", z6, new Object[0]);
                rVar2.a(new g1(d1Var, w0Var2, d1Var.f3009b), null);
                return;
            case 2:
                p3.a aVar = (p3.a) obj3;
                j3.g gVar2 = (j3.g) obj2;
                q qVar2 = (q) obj;
                if (j0Var != null) {
                    aVar.getClass();
                    gVar2.b(j0Var.getMessage(), t0.a.s(j0Var));
                    gVar2.a();
                    aVar.b();
                    return;
                }
                gVar2.c(x4.x.M(qVar2, aVar.f2436d).b());
                return;
            default:
                p3.c cVar = (p3.c) obj3;
                j3.g gVar3 = (j3.g) obj2;
                g1 g1Var = (g1) obj;
                cVar.getClass();
                if (j0Var != null) {
                    gVar3.b(j0Var.getMessage(), t0.a.s(j0Var));
                    gVar3.a();
                    cVar.b();
                    return;
                }
                ArrayList arrayList = new ArrayList(3);
                ArrayList arrayList2 = new ArrayList(g1Var.g().size());
                ArrayList arrayList3 = new ArrayList(g1Var.f().size());
                Iterator it = g1Var.g().iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    p pVar = cVar.f2442d;
                    if (hasNext) {
                        arrayList2.add(x4.x.M((q) it.next(), pVar).b());
                    } else {
                        for (i iVar2 : g1Var.f()) {
                            arrayList3.add(x4.x.L(iVar2, pVar).a());
                        }
                        arrayList.add(arrayList2);
                        arrayList.add(arrayList3);
                        arrayList.add(x4.x.O(g1Var.f3025h).b());
                        gVar3.c(arrayList);
                        return;
                    }
                }
        }
    }
}
