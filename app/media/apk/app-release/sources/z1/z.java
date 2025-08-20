package z1;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
/* loaded from: classes.dex */
public final class z implements b {

    /* renamed from: a  reason: collision with root package name */
    public final TreeMap f4588a = new TreeMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f4589b = new HashMap();

    @Override // z1.b
    public final void c(int i5, HashMap hashMap) {
        for (Map.Entry entry : hashMap.entrySet()) {
            b2.h hVar = (b2.h) entry.getValue();
            Object[] objArr = {entry.getKey()};
            if (hVar != null) {
                TreeMap treeMap = this.f4588a;
                a2.i iVar = hVar.f409a;
                b2.d dVar = (b2.d) treeMap.get(iVar);
                HashMap hashMap2 = this.f4589b;
                if (dVar != null) {
                    ((Set) hashMap2.get(Integer.valueOf(dVar.f403a))).remove(iVar);
                }
                treeMap.put(iVar, new b2.d(i5, hVar));
                if (hashMap2.get(Integer.valueOf(i5)) == null) {
                    hashMap2.put(Integer.valueOf(i5), new HashSet());
                }
                ((Set) hashMap2.get(Integer.valueOf(i5))).add(iVar);
            } else {
                throw new NullPointerException(String.format(Locale.US, "null value for key: %s", objArr));
            }
        }
    }

    @Override // z1.b
    public final void g(int i5) {
        HashMap hashMap = this.f4589b;
        if (hashMap.containsKey(Integer.valueOf(i5))) {
            hashMap.remove(Integer.valueOf(i5));
            for (a2.i iVar : (Set) hashMap.get(Integer.valueOf(i5))) {
                this.f4588a.remove(iVar);
            }
        }
    }

    @Override // z1.b
    public final b2.d h(a2.i iVar) {
        return (b2.d) this.f4588a.get(iVar);
    }

    @Override // z1.b
    public final HashMap m(TreeSet treeSet) {
        HashMap hashMap = new HashMap();
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            a2.i iVar = (a2.i) it.next();
            b2.d dVar = (b2.d) this.f4588a.get(iVar);
            if (dVar != null) {
                hashMap.put(iVar, dVar);
            }
        }
        return hashMap;
    }

    @Override // z1.b
    public final HashMap p(a2.p pVar, int i5) {
        HashMap hashMap = new HashMap();
        int size = pVar.c.size() + 1;
        for (b2.d dVar : this.f4588a.tailMap(new a2.i((a2.p) pVar.b(""))).values()) {
            a2.i iVar = dVar.f404b.f409a;
            if (!pVar.i(iVar.c)) {
                break;
            } else if (iVar.c.c.size() == size && dVar.f403a > i5) {
                hashMap.put(dVar.f404b.f409a, dVar);
            }
        }
        return hashMap;
    }

    @Override // z1.b
    public final HashMap q(int i5, int i6, String str) {
        int i7;
        TreeMap treeMap = new TreeMap();
        for (b2.d dVar : this.f4588a.values()) {
            a2.p pVar = dVar.f404b.f409a.c;
            if (pVar.g(pVar.c.size() - 2).equals(str) && (i7 = dVar.f403a) > i5) {
                Map map = (Map) treeMap.get(Integer.valueOf(i7));
                if (map == null) {
                    map = new HashMap();
                    treeMap.put(Integer.valueOf(i7), map);
                }
                map.put(dVar.f404b.f409a, dVar);
            }
        }
        HashMap hashMap = new HashMap();
        for (Map map2 : treeMap.values()) {
            hashMap.putAll(map2);
            if (hashMap.size() >= i6) {
                break;
            }
        }
        return hashMap;
    }
}
