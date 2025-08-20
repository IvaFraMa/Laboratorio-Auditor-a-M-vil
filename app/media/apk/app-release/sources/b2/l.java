package b2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
/* loaded from: classes.dex */
public final class l extends h {

    /* renamed from: d  reason: collision with root package name */
    public final a2.o f417d;

    /* renamed from: e  reason: collision with root package name */
    public final f f418e;

    public l(a2.i iVar, a2.o oVar, f fVar, m mVar) {
        this(iVar, oVar, fVar, mVar, new ArrayList());
    }

    @Override // b2.h
    public final f a(a2.n nVar, f fVar, l1.p pVar) {
        j(nVar);
        if (!this.f410b.b(nVar)) {
            return fVar;
        }
        HashMap h5 = h(pVar, nVar);
        HashMap k5 = k();
        a2.o oVar = nVar.f48f;
        oVar.h(k5);
        oVar.h(h5);
        nVar.a(nVar.f46d, nVar.f48f);
        nVar.f49g = 1;
        nVar.f46d = a2.q.f52d;
        if (fVar == null) {
            return null;
        }
        HashSet hashSet = new HashSet(fVar.f406a);
        hashSet.addAll(this.f418e.f406a);
        ArrayList arrayList = new ArrayList();
        for (g gVar : this.c) {
            arrayList.add(gVar.f407a);
        }
        hashSet.addAll(arrayList);
        return new f(hashSet);
    }

    @Override // b2.h
    public final void b(a2.n nVar, j jVar) {
        j(nVar);
        if (!this.f410b.b(nVar)) {
            nVar.f46d = jVar.f414a;
            nVar.c = 4;
            nVar.f48f = new a2.o();
            nVar.f49g = 2;
            return;
        }
        HashMap i5 = i(nVar, jVar.f415b);
        a2.o oVar = nVar.f48f;
        oVar.h(k());
        oVar.h(i5);
        nVar.a(jVar.f414a, nVar.f48f);
        nVar.f49g = 2;
    }

    @Override // b2.h
    public final f d() {
        return this.f418e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        return e(lVar) && this.f417d.equals(lVar.f417d) && this.c.equals(lVar.c);
    }

    public final int hashCode() {
        return this.f417d.hashCode() + (f() * 31);
    }

    public final HashMap k() {
        HashMap hashMap = new HashMap();
        for (a2.m mVar : this.f418e.f406a) {
            if (!mVar.h()) {
                hashMap.put(mVar, this.f417d.f(mVar));
            }
        }
        return hashMap;
    }

    public final String toString() {
        return "PatchMutation{" + g() + ", mask=" + this.f418e + ", value=" + this.f417d + "}";
    }

    public l(a2.i iVar, a2.o oVar, f fVar, m mVar, List list) {
        super(iVar, mVar, list);
        this.f417d = oVar;
        this.f418e = fVar;
    }
}
