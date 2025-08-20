package x1;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import m2.h2;
/* loaded from: classes.dex */
public final /* synthetic */ class s implements e2.p, e2.q {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f3522a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f3523b;
    public final /* synthetic */ Object c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f3524d;

    public /* synthetic */ s(Object obj, Serializable serializable, Object obj2, Object obj3) {
        this.f3522a = obj;
        this.f3523b = serializable;
        this.c = obj2;
        this.f3524d = obj3;
    }

    @Override // e2.p
    public final void a() {
        v1.f fVar = v1.f.f3140b;
        a0 a0Var = (a0) this.f3522a;
        f1.i iVar = (f1.i) this.c;
        e2.g gVar = (e2.g) this.f3524d;
        a0Var.getClass();
        if (((AtomicBoolean) this.f3523b).compareAndSet(false, true)) {
            z3.d.x("Already fulfilled first user task", !iVar.f1234a.l(), new Object[0]);
            iVar.b(fVar);
            return;
        }
        gVar.a(new q.b(a0Var, 15, fVar));
    }

    @Override // e2.q
    public final Object b() {
        z1.r rVar = (z1.r) this.f3522a;
        List list = (List) this.c;
        l1.p pVar = (l1.p) this.f3524d;
        HashMap w5 = rVar.f4537e.w((Set) this.f3523b);
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : w5.entrySet()) {
            if (!(true ^ q.c0.b(((a2.n) entry.getValue()).c, 1))) {
                hashSet.add((a2.i) entry.getKey());
            }
        }
        z1.j jVar = rVar.f4538f;
        jVar.getClass();
        HashMap hashMap = new HashMap();
        jVar.f(hashMap, w5.keySet());
        HashMap a6 = jVar.a(w5, hashMap, new HashSet());
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            a2.o oVar = null;
            if (!it.hasNext()) {
                break;
            }
            b2.h hVar = (b2.h) it.next();
            a2.g gVar = ((z1.i0) a6.get(hVar.f409a)).f4485a;
            for (b2.g gVar2 : hVar.c) {
                h2 c = gVar2.f408b.c(((a2.n) gVar).f48f.f(gVar2.f407a));
                if (c != null) {
                    if (oVar == null) {
                        oVar = new a2.o();
                    }
                    oVar.g(gVar2.f407a, c);
                }
            }
            if (oVar != null) {
                arrayList.add(new b2.l(hVar.f409a, oVar, a2.o.c(oVar.b().N()), b2.m.a(true)));
            }
        }
        b2.i j5 = rVar.c.j(pVar, arrayList, list);
        j5.getClass();
        HashMap hashMap2 = new HashMap();
        Iterator it2 = j5.b().iterator();
        while (it2.hasNext()) {
            a2.i iVar = (a2.i) it2.next();
            a2.n nVar = (a2.n) ((z1.i0) a6.get(iVar)).f4485a;
            b2.f a7 = j5.a(nVar, ((z1.i0) a6.get(iVar)).f4486b);
            if (hashSet.contains(iVar)) {
                a7 = null;
            }
            b2.h c6 = b2.h.c(nVar, a7);
            if (c6 != null) {
                hashMap2.put(iVar, c6);
            }
            if (!(!q.c0.b(nVar.c, 1))) {
                nVar.b(a2.q.f52d);
            }
        }
        z1.b bVar = rVar.f4536d;
        int i5 = j5.f411a;
        bVar.c(i5, hashMap2);
        return z1.i.a(i5, a6);
    }
}
