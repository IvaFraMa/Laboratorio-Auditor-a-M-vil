package z1;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final m0 f4487a;

    /* renamed from: b  reason: collision with root package name */
    public final g0 f4488b;
    public final b c;

    /* renamed from: d  reason: collision with root package name */
    public final h f4489d;

    public j(m0 m0Var, g0 g0Var, b bVar, h hVar) {
        this.f4487a = m0Var;
        this.f4488b = g0Var;
        this.c = bVar;
        this.f4489d = hVar;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [z1.i0, java.lang.Object] */
    public final HashMap a(Map map, Map map2, Set set) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        for (a2.n nVar : map.values()) {
            b2.d dVar = (b2.d) map2.get(nVar.f45b);
            a2.i iVar = nVar.f45b;
            if (set.contains(iVar) && (dVar == null || (dVar.f404b instanceof b2.l))) {
                hashMap.put(iVar, nVar);
            } else if (dVar != null) {
                b2.h hVar = dVar.f404b;
                hashMap2.put(iVar, hVar.d());
                hVar.a(nVar, hVar.d(), new l1.p(new Date()));
            } else {
                hashMap2.put(iVar, b2.f.f405b);
            }
        }
        hashMap2.putAll(g(hashMap));
        HashMap hashMap3 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            ?? obj = new Object();
            obj.f4485a = (a2.g) entry.getValue();
            obj.f4486b = (b2.f) hashMap2.get(entry.getKey());
            hashMap3.put((a2.i) entry.getKey(), obj);
        }
        return hashMap3;
    }

    public final r1.d b(Iterable iterable) {
        return e(this.f4487a.w(iterable), new HashSet());
    }

    public final r1.d c(x1.i0 i0Var, a2.b bVar, com.google.protobuf.j jVar) {
        HashMap p = this.c.p(i0Var.f3442f, bVar.f31e);
        HashMap j5 = this.f4487a.j(i0Var, bVar, p.keySet(), jVar);
        for (Map.Entry entry : p.entrySet()) {
            if (!j5.containsKey(entry.getKey())) {
                j5.put((a2.i) entry.getKey(), a2.n.g((a2.i) entry.getKey()));
            }
        }
        r1.d dVar = a2.h.f37a;
        for (Map.Entry entry2 : j5.entrySet()) {
            b2.d dVar2 = (b2.d) p.get(entry2.getKey());
            if (dVar2 != null) {
                b2.f fVar = b2.f.f405b;
                l1.p pVar = new l1.p(new Date());
                dVar2.f404b.a((a2.n) entry2.getValue(), fVar, pVar);
            }
            if (i0Var.g((a2.g) entry2.getValue())) {
                dVar = dVar.l((a2.i) entry2.getKey(), (a2.g) entry2.getValue());
            }
        }
        return dVar;
    }

    public final r1.d d(x1.i0 i0Var, a2.b bVar, com.google.protobuf.j jVar) {
        a2.n x5;
        a2.p pVar = i0Var.f3442f;
        if (i0Var.e()) {
            r1.b bVar2 = a2.h.f37a;
            a2.i iVar = new a2.i(pVar);
            b2.d h5 = this.c.h(iVar);
            if (h5 != null && !(h5.f404b instanceof b2.l)) {
                x5 = a2.n.g(iVar);
            } else {
                x5 = this.f4487a.x(iVar);
            }
            if (h5 != null) {
                h5.f404b.a(x5, b2.f.f405b, new l1.p(new Date()));
            }
            if (x5.d()) {
                return bVar2.l(x5.f45b, x5);
            }
            return bVar2;
        }
        String str = i0Var.f3443g;
        if (str != null) {
            z3.d.x("Currently we only support collection group queries at the root.", i0Var.f3442f.h(), new Object[0]);
            r1.d dVar = a2.h.f37a;
            for (a2.p pVar2 : this.f4489d.c(str)) {
                for (Map.Entry entry : c(new x1.i0((a2.p) pVar2.b(str), null, i0Var.f3441e, i0Var.f3438a, i0Var.f3444h, i0Var.f3445i, i0Var.f3446j, i0Var.f3447k), bVar, jVar)) {
                    dVar = dVar.l((a2.i) entry.getKey(), (a2.g) entry.getValue());
                }
            }
            return dVar;
        }
        return c(i0Var, bVar, jVar);
    }

    public final r1.d e(Map map, Set set) {
        HashMap hashMap = new HashMap();
        f(hashMap, map.keySet());
        r1.d dVar = a2.h.f37a;
        for (Map.Entry entry : a(map, hashMap, set).entrySet()) {
            dVar = dVar.l((a2.i) entry.getKey(), ((i0) entry.getValue()).f4485a);
        }
        return dVar;
    }

    public final void f(Map map, Set set) {
        TreeSet treeSet = new TreeSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            a2.i iVar = (a2.i) it.next();
            if (!map.containsKey(iVar)) {
                treeSet.add(iVar);
            }
        }
        map.putAll(this.c.m(treeSet));
    }

    public final HashMap g(Map map) {
        ArrayList<b2.i> k5 = this.f4488b.k(map.keySet());
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        for (b2.i iVar : k5) {
            Iterator it = iVar.b().iterator();
            while (it.hasNext()) {
                a2.i iVar2 = (a2.i) it.next();
                a2.n nVar = (a2.n) map.get(iVar2);
                if (nVar != null) {
                    hashMap.put(iVar2, iVar.a(nVar, hashMap.containsKey(iVar2) ? (b2.f) hashMap.get(iVar2) : b2.f.f405b));
                    int i5 = iVar.f411a;
                    if (!treeMap.containsKey(Integer.valueOf(i5))) {
                        treeMap.put(Integer.valueOf(i5), new HashSet());
                    }
                    ((Set) treeMap.get(Integer.valueOf(i5))).add(iVar2);
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : treeMap.descendingMap().entrySet()) {
            HashMap hashMap2 = new HashMap();
            for (a2.i iVar3 : (Set) entry.getValue()) {
                if (!hashSet.contains(iVar3)) {
                    b2.h c = b2.h.c((a2.n) map.get(iVar3), (b2.f) hashMap.get(iVar3));
                    if (c != null) {
                        hashMap2.put(iVar3, c);
                    }
                    hashSet.add(iVar3);
                }
            }
            this.c.c(((Integer) entry.getKey()).intValue(), hashMap2);
        }
        return hashMap;
    }
}
