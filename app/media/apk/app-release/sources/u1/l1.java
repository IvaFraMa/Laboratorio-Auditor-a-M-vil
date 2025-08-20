package u1;

import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
/* loaded from: classes.dex */
public final class l1 {

    /* renamed from: a  reason: collision with root package name */
    public final x1.q0 f3060a;

    /* renamed from: b  reason: collision with root package name */
    public final FirebaseFirestore f3061b;

    public l1(x1.q0 q0Var, FirebaseFirestore firebaseFirestore) {
        q0Var.getClass();
        this.f3060a = q0Var;
        this.f3061b = firebaseFirestore;
    }

    public final q a(o oVar) {
        this.f3061b.j(oVar);
        try {
            return (q) x4.x.a(b(oVar));
        } catch (InterruptedException e6) {
            throw new RuntimeException(e6);
        } catch (ExecutionException e7) {
            if (e7.getCause() instanceof j0) {
                throw ((j0) e7.getCause());
            }
            throw new RuntimeException(e7.getCause());
        }
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, q.w] */
    public final f1.h b(o oVar) {
        f1.h h5;
        x1.q0 q0Var = this.f3060a;
        List<a2.i> singletonList = Collections.singletonList(oVar.f3075a);
        z3.d.x("A transaction object cannot be used after its update callback has been invoked.", !q0Var.f3509d, new Object[0]);
        if (q0Var.c.size() != 0) {
            h5 = x4.x.p(new j0("Firestore transactions require all reads to be executed before all writes.", i0.f3034g));
        } else {
            d2.l lVar = q0Var.f3507a;
            lVar.getClass();
            m2.g y5 = m2.h.y();
            String str = lVar.f942a.f997b;
            y5.d();
            m2.h.v((m2.h) y5.f671d, str);
            for (a2.i iVar : singletonList) {
                String h6 = lVar.f942a.h(iVar);
                y5.d();
                m2.h.w((m2.h) y5.f671d, h6);
            }
            ArrayList arrayList = new ArrayList();
            f1.i iVar2 = new f1.i();
            d2.r rVar = lVar.c;
            v3.n1 n1Var = m2.d0.f1974a;
            if (n1Var == null) {
                synchronized (m2.d0.class) {
                    try {
                        n1Var = m2.d0.f1974a;
                        if (n1Var == null) {
                            v3.k1 b6 = v3.n1.b();
                            b6.c = v3.m1.f3226d;
                            b6.f3222d = v3.n1.a("google.firestore.v1.Firestore", "BatchGetDocuments");
                            b6.f3223e = true;
                            m2.h x5 = m2.h.x();
                            com.google.protobuf.x xVar = c4.c.f518a;
                            b6.f3220a = new c4.b(x5);
                            b6.f3221b = new c4.b(m2.i.w());
                            v3.n1 a6 = b6.a();
                            m2.d0.f1974a = a6;
                            n1Var = a6;
                        }
                    } finally {
                    }
                }
            }
            ?? obj = new Object();
            obj.f2503d = lVar;
            obj.f2501a = arrayList;
            obj.f2502b = singletonList;
            obj.c = iVar2;
            rVar.f978d.a(n1Var).c(rVar.f976a.f1075a, new z1.m(rVar, obj, (m2.h) y5.b(), 3));
            h5 = iVar2.f1234a.h(e2.m.f1089b, new p1.a(4, q0Var));
        }
        return h5.f(e2.m.f1089b, new p1.a(3, this));
    }

    public final void c(o oVar, Map map, i1 i1Var) {
        x1.s0 r5;
        FirebaseFirestore firebaseFirestore = this.f3061b;
        firebaseFirestore.j(oVar);
        if (i1Var != null) {
            boolean z5 = i1Var.f3044a;
            o.a0 a0Var = firebaseFirestore.f640h;
            if (z5) {
                r5 = a0Var.p(map, i1Var.f3045b);
            } else {
                r5 = a0Var.r(map);
            }
            x1.q0 q0Var = this.f3060a;
            a2.i iVar = oVar.f3075a;
            List singletonList = Collections.singletonList(r5.a(iVar, q0Var.a(iVar)));
            z3.d.x("A transaction object cannot be used after its update callback has been invoked.", !q0Var.f3509d, new Object[0]);
            q0Var.c.addAll(singletonList);
            q0Var.f3511f.add(iVar);
            return;
        }
        throw new NullPointerException("Provided options must not be null.");
    }
}
