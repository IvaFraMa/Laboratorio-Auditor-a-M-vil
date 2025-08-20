package z1;

import android.util.SparseArray;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import v3.y1;
/* loaded from: classes.dex */
public final /* synthetic */ class m implements e2.q, f1.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4507a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f4508b;
    public final /* synthetic */ Object c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f4509d;

    public /* synthetic */ m(Object obj, Object obj2, Object obj3, int i5) {
        this.f4507a = i5;
        this.f4508b = obj;
        this.c = obj2;
        this.f4509d = obj3;
    }

    @Override // e2.q
    public final Object b() {
        boolean z5;
        Iterator it;
        a2.q qVar;
        r rVar;
        long j5;
        int i5 = this.f4507a;
        Object obj = this.f4509d;
        Object obj2 = this.c;
        Object obj3 = this.f4508b;
        switch (i5) {
            case 0:
                r rVar2 = (r) obj3;
                j1 j1Var = (j1) obj;
                rVar2.getClass();
                r1.g gVar = a2.i.f39e;
                HashMap hashMap = new HashMap();
                for (Map.Entry entry : (r1.d) obj2) {
                    a2.i iVar = (a2.i) entry.getKey();
                    a2.n nVar = (a2.n) entry.getValue();
                    if (nVar.d()) {
                        gVar = gVar.f(iVar);
                    }
                    hashMap.put(iVar, nVar);
                }
                int i6 = j1Var.f4494b;
                i1 i1Var = rVar2.f4541i;
                i1Var.h(i6);
                i1Var.e(gVar, j1Var.f4494b);
                f.e e6 = rVar2.e(hashMap);
                return rVar2.f4538f.e((Map) e6.f1222b, (Set) e6.c);
            default:
                r rVar3 = (r) obj3;
                o0.d dVar = (o0.d) obj2;
                a2.q qVar2 = (a2.q) obj;
                rVar3.getClass();
                v0.g gVar2 = rVar3.f4534a;
                long n5 = gVar2.j().n();
                Iterator it2 = ((Map) dVar.f2204d).entrySet().iterator();
                while (true) {
                    boolean hasNext = it2.hasNext();
                    i1 i1Var2 = rVar3.f4541i;
                    if (hasNext) {
                        Map.Entry entry2 = (Map.Entry) it2.next();
                        int intValue = ((Integer) entry2.getKey()).intValue();
                        d2.e0 e0Var = (d2.e0) entry2.getValue();
                        SparseArray sparseArray = rVar3.f4543k;
                        j1 j1Var2 = (j1) sparseArray.get(intValue);
                        if (j1Var2 != null) {
                            i1Var2.b(e0Var.f909e, intValue);
                            i1Var2.e(e0Var.c, intValue);
                            j1 b6 = j1Var2.b(n5);
                            if (((Map) dVar.f2203b).containsKey(Integer.valueOf(intValue))) {
                                com.google.protobuf.m mVar = com.google.protobuf.n.f712d;
                                a2.q qVar3 = a2.q.f52d;
                                j1 a6 = b6.a(mVar, qVar3);
                                it = it2;
                                j5 = n5;
                                qVar = qVar2;
                                rVar = rVar3;
                                b6 = new j1(a6.f4493a, a6.f4494b, a6.c, a6.f4495d, a6.f4496e, qVar3, a6.f4498g, null);
                            } else {
                                it = it2;
                                qVar = qVar2;
                                rVar = rVar3;
                                j5 = n5;
                                com.google.protobuf.n nVar2 = e0Var.f906a;
                                if (!nVar2.isEmpty()) {
                                    b6 = b6.a(nVar2, (a2.q) dVar.c);
                                }
                            }
                            sparseArray.put(intValue, b6);
                            if (r.f(j1Var2, b6, e0Var)) {
                                i1Var2.a(b6);
                            }
                            it2 = it;
                            n5 = j5;
                            qVar2 = qVar;
                            rVar3 = rVar;
                        }
                    } else {
                        a2.q qVar4 = qVar2;
                        r rVar4 = rVar3;
                        Map map = (Map) dVar.f2205e;
                        Set set = (Set) dVar.f2206f;
                        for (a2.i iVar2 : map.keySet()) {
                            if (set.contains(iVar2)) {
                                gVar2.j().t(iVar2);
                            }
                        }
                        f.e e7 = rVar4.e(map);
                        Map map2 = (Map) e7.f1222b;
                        a2.q d6 = i1Var2.d();
                        if (!qVar4.equals(a2.q.f52d)) {
                            if (qVar4.compareTo(d6) >= 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            z3.d.x("Watch stream reverted to previous snapshot?? (%s < %s)", z5, qVar4, d6);
                            i1Var2.f(qVar4);
                        }
                        return rVar4.f4538f.e(map2, (Set) e7.c);
                    }
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, v3.j1] */
    @Override // f1.d
    public final void c(f1.h hVar) {
        Exception i5;
        int i6 = this.f4507a;
        Object obj = this.f4509d;
        Object obj2 = this.c;
        Object obj3 = this.f4508b;
        switch (i6) {
            case 2:
                f1.h hVar2 = (f1.h) obj3;
                v3.g0 g0Var = (v3.g0) obj2;
                f1.h hVar3 = (f1.h) obj;
                v3.e1 e1Var = d2.n.f956f;
                ?? obj4 = new Object();
                if (hVar2.m()) {
                    String str = (String) hVar2.j();
                    z3.d.p(1, "FirestoreCallCredentials", "Successfully fetched auth token.", new Object[0]);
                    if (str != null) {
                        obj4.f(d2.n.f956f, "Bearer ".concat(str));
                    }
                } else {
                    i5 = hVar2.i();
                    if (i5 instanceof l1.c) {
                        z3.d.p(1, "FirestoreCallCredentials", "Firebase Auth API not available, not using authentication.", new Object[0]);
                    } else {
                        z3.d.p(2, "FirestoreCallCredentials", "Failed to get auth token: %s.", i5);
                        g0Var.k(y1.f3320j.f(i5));
                        return;
                    }
                }
                if (hVar3.m()) {
                    String str2 = (String) hVar3.j();
                    if (str2 != null && !str2.isEmpty()) {
                        z3.d.p(1, "FirestoreCallCredentials", "Successfully fetched AppCheck token.", new Object[0]);
                        obj4.f(d2.n.f957g, str2);
                    }
                } else {
                    i5 = hVar3.i();
                    if (i5 instanceof l1.c) {
                        z3.d.p(1, "FirestoreCallCredentials", "Firebase AppCheck API not available.", new Object[0]);
                    } else {
                        z3.d.p(2, "FirestoreCallCredentials", "Failed to get AppCheck token: %s.", i5);
                        g0Var.k(y1.f3320j.f(i5));
                        return;
                    }
                }
                g0Var.h(obj4);
                return;
            case 3:
                d2.r rVar = (d2.r) obj3;
                v3.e1 e1Var2 = d2.r.f972g;
                rVar.getClass();
                v3.g gVar = (v3.g) hVar.j();
                gVar.e(new d2.o(rVar, (q.w) obj2, gVar, 1), rVar.a());
                gVar.c(1);
                gVar.d(obj);
                gVar.b();
                return;
            case 4:
                d2.r rVar2 = (d2.r) obj3;
                v3.g[] gVarArr = (v3.g[]) obj2;
                d2.b bVar = (d2.b) obj;
                v3.e1 e1Var3 = d2.r.f972g;
                rVar2.getClass();
                v3.g gVar2 = (v3.g) hVar.j();
                gVarArr[0] = gVar2;
                gVar2.e(new d2.o(rVar2, bVar, gVarArr, 0), rVar2.a());
                ((f4.c) bVar.c).a(new b.a(10, bVar));
                gVarArr[0].c(1);
                return;
            default:
                d2.r rVar3 = (d2.r) obj3;
                v3.e1 e1Var4 = d2.r.f972g;
                rVar3.getClass();
                v3.g gVar3 = (v3.g) hVar.j();
                gVar3.e(new d2.q(rVar3, (f1.i) obj2), rVar3.a());
                gVar3.c(2);
                gVar3.d(obj);
                gVar3.b();
                return;
        }
    }
}
