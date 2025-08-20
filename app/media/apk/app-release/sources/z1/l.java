package z1;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
/* loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ r f4505d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ List f4506e;

    public /* synthetic */ l(r rVar, List list, int i5) {
        this.c = i5;
        this.f4505d = rVar;
        this.f4506e = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        int i5 = this.c;
        List<s> list = this.f4506e;
        int i6 = 1;
        r rVar = this.f4505d;
        switch (i5) {
            case 0:
                rVar.getClass();
                for (s sVar : list) {
                    int i7 = sVar.f4549a;
                    f.e eVar = rVar.f4540h;
                    eVar.getClass();
                    Iterator it = sVar.c.iterator();
                    while (true) {
                        r1.f fVar = (r1.f) it;
                        if (fVar.hasNext()) {
                            d dVar = new d(i7, (a2.i) fVar.next());
                            eVar.f1222b = ((r1.g) eVar.f1222b).f(dVar);
                            eVar.c = ((r1.g) eVar.c).f(dVar);
                        } else {
                            r1.g gVar = sVar.f4551d;
                            Iterator it2 = gVar.iterator();
                            while (true) {
                                r1.f fVar2 = (r1.f) it2;
                                if (fVar2.hasNext()) {
                                    rVar.f4534a.j().l((a2.i) fVar2.next());
                                } else {
                                    Iterator it3 = gVar.iterator();
                                    while (true) {
                                        r1.f fVar3 = (r1.f) it3;
                                        if (fVar3.hasNext()) {
                                            d dVar2 = new d(i7, (a2.i) fVar3.next());
                                            eVar.f1222b = ((r1.g) eVar.f1222b).h(dVar2);
                                            eVar.c = ((r1.g) eVar.c).h(dVar2);
                                        } else {
                                            if (!sVar.f4550b) {
                                                SparseArray sparseArray = rVar.f4543k;
                                                j1 j1Var = (j1) sparseArray.get(i7);
                                                if (j1Var != null) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                Object[] objArr = new Object[i6];
                                                objArr[0] = Integer.valueOf(i7);
                                                z3.d.x("Can't set limbo-free snapshot version for unknown target: %s", z5, objArr);
                                                a2.q qVar = j1Var.f4496e;
                                                j1 j1Var2 = new j1(j1Var.f4493a, j1Var.f4494b, j1Var.c, j1Var.f4495d, qVar, qVar, j1Var.f4498g, j1Var.f4499h);
                                                sparseArray.put(i7, j1Var2);
                                                if (r.f(j1Var, j1Var2, null)) {
                                                    rVar.f4541i.a(j1Var2);
                                                }
                                            }
                                            i6 = 1;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return;
            default:
                Collection j5 = rVar.f4535b.j();
                c cVar = a2.a.f24f;
                final h hVar = rVar.f4535b;
                Objects.requireNonNull(hVar);
                e2.i iVar = new e2.i() { // from class: z1.p
                    @Override // e2.i
                    public final void accept(Object obj) {
                        int i8 = r2;
                        h hVar2 = hVar;
                        a2.a aVar = (a2.a) obj;
                        switch (i8) {
                            case 0:
                                hVar2.g(aVar);
                                return;
                            default:
                                hVar2.e(aVar);
                                return;
                        }
                    }
                };
                final h hVar2 = rVar.f4535b;
                Objects.requireNonNull(hVar2);
                e2.i iVar2 = new e2.i() { // from class: z1.p
                    @Override // e2.i
                    public final void accept(Object obj) {
                        int i8 = r2;
                        h hVar22 = hVar2;
                        a2.a aVar = (a2.a) obj;
                        switch (i8) {
                            case 0:
                                hVar22.g(aVar);
                                return;
                            default:
                                hVar22.e(aVar);
                                return;
                        }
                    }
                };
                o.c cVar2 = e2.s.f1098a;
                ArrayList arrayList = new ArrayList(j5);
                Collections.sort(arrayList, cVar);
                ArrayList arrayList2 = new ArrayList(list);
                Collections.sort(arrayList2, cVar);
                e2.s.g(arrayList.iterator(), arrayList2.iterator(), cVar, iVar, iVar2);
                return;
        }
    }
}
