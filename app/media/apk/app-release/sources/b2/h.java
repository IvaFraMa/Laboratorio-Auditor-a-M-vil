package b2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import m2.h2;
/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a  reason: collision with root package name */
    public final a2.i f409a;

    /* renamed from: b  reason: collision with root package name */
    public final m f410b;
    public final List c;

    public h(a2.i iVar, m mVar) {
        this(iVar, mVar, new ArrayList());
    }

    public static h c(a2.n nVar, f fVar) {
        if (nVar.c()) {
            if (fVar == null || !fVar.f406a.isEmpty()) {
                a2.i iVar = nVar.f45b;
                if (fVar == null) {
                    if (nVar.e()) {
                        return new h(iVar, m.c);
                    }
                    return new o(iVar, nVar.f48f, m.c, new ArrayList());
                }
                a2.o oVar = nVar.f48f;
                a2.o oVar2 = new a2.o();
                HashSet hashSet = new HashSet();
                for (a2.m mVar : fVar.f406a) {
                    if (!hashSet.contains(mVar)) {
                        if (oVar.f(mVar) == null && mVar.c.size() > 1) {
                            mVar = (a2.m) mVar.k();
                        }
                        oVar2.g(mVar, oVar.f(mVar));
                        hashSet.add(mVar);
                    }
                }
                return new l(iVar, oVar2, new f(hashSet), m.c);
            }
            return null;
        }
        return null;
    }

    public abstract f a(a2.n nVar, f fVar, l1.p pVar);

    public abstract void b(a2.n nVar, j jVar);

    public abstract f d();

    public final boolean e(h hVar) {
        return this.f409a.equals(hVar.f409a) && this.f410b.equals(hVar.f410b);
    }

    public final int f() {
        return this.f410b.hashCode() + (this.f409a.c.hashCode() * 31);
    }

    public final String g() {
        return "key=" + this.f409a + ", precondition=" + this.f410b;
    }

    public final HashMap h(l1.p pVar, a2.n nVar) {
        List<g> list = this.c;
        HashMap hashMap = new HashMap(list.size());
        for (g gVar : list) {
            p pVar2 = gVar.f408b;
            a2.o oVar = nVar.f48f;
            a2.m mVar = gVar.f407a;
            hashMap.put(mVar, pVar2.b(pVar, oVar.f(mVar)));
        }
        return hashMap;
    }

    public final HashMap i(a2.n nVar, List list) {
        boolean z5;
        List list2 = this.c;
        HashMap hashMap = new HashMap(list2.size());
        if (list2.size() == list.size()) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("server transform count (%d) should match field transform count (%d)", z5, Integer.valueOf(list.size()), Integer.valueOf(list2.size()));
        for (int i5 = 0; i5 < list.size(); i5++) {
            g gVar = (g) list2.get(i5);
            p pVar = gVar.f408b;
            a2.o oVar = nVar.f48f;
            a2.m mVar = gVar.f407a;
            hashMap.put(mVar, pVar.a(oVar.f(mVar), (h2) list.get(i5)));
        }
        return hashMap;
    }

    public final void j(a2.n nVar) {
        z3.d.x("Can only apply a mutation to a document with the same key", nVar.f45b.equals(this.f409a), new Object[0]);
    }

    public h(a2.i iVar, m mVar, List list) {
        this.f409a = iVar;
        this.f410b = mVar;
        this.c = list;
    }
}
