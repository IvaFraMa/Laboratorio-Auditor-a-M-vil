package p1;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public final class i implements d, s1.a {

    /* renamed from: h  reason: collision with root package name */
    public static final h f2395h = new h(0);

    /* renamed from: e  reason: collision with root package name */
    public final n f2399e;

    /* renamed from: g  reason: collision with root package name */
    public final g f2401g;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f2396a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f2397b = new HashMap();
    public final HashMap c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public final HashSet f2398d = new HashSet();

    /* renamed from: f  reason: collision with root package name */
    public final AtomicReference f2400f = new AtomicReference();

    public i(List list, List list2, g gVar) {
        n nVar = new n();
        this.f2399e = nVar;
        this.f2401g = gVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c.b(nVar, n.class, t1.c.class, t1.b.class));
        arrayList.add(c.b(this, s1.a.class, new Class[0]));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar != null) {
                arrayList.add(cVar);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            arrayList2.add(obj);
        }
        ArrayList arrayList3 = new ArrayList();
        synchronized (this) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((g2.c) it2.next()).get();
                    if (componentRegistrar != null) {
                        arrayList.addAll(this.f2401g.b(componentRegistrar));
                        it2.remove();
                    }
                } catch (o e6) {
                    it2.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e6);
                }
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Object[] array = ((c) it3.next()).f2387b.toArray();
                int length = array.length;
                int i5 = 0;
                while (true) {
                    if (i5 < length) {
                        Object obj2 = array[i5];
                        if (obj2.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (this.f2398d.contains(obj2.toString())) {
                                it3.remove();
                                break;
                            }
                            this.f2398d.add(obj2.toString());
                        }
                        i5++;
                    }
                }
            }
            if (this.f2396a.isEmpty()) {
                z3.d.n(arrayList);
            } else {
                ArrayList arrayList4 = new ArrayList(this.f2396a.keySet());
                arrayList4.addAll(arrayList);
                z3.d.n(arrayList4);
            }
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                c cVar2 = (c) it4.next();
                this.f2396a.put(cVar2, new p(new l1.d(this, 1, cVar2)));
            }
            arrayList3.addAll(j(arrayList));
            arrayList3.addAll(k());
            i();
        }
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            ((Runnable) it5.next()).run();
        }
        Boolean bool = (Boolean) this.f2400f.get();
        if (bool != null) {
            h(this.f2396a, bool.booleanValue());
        }
    }

    @Override // p1.d
    public final Object a(Class cls) {
        return f(u.a(cls));
    }

    @Override // p1.d
    public final Set b(u uVar) {
        return (Set) l(uVar).get();
    }

    @Override // p1.d
    public final g2.c c(Class cls) {
        return e(u.a(cls));
    }

    @Override // p1.d
    public final g2.b d(u uVar) {
        g2.c e6 = e(uVar);
        if (e6 == null) {
            return new s(s.c, s.f2416d);
        }
        if (e6 instanceof s) {
            return (s) e6;
        }
        return new s(null, e6);
    }

    @Override // p1.d
    public final synchronized g2.c e(u uVar) {
        if (uVar != null) {
        } else {
            throw new NullPointerException("Null interface requested.");
        }
        return (g2.c) this.f2397b.get(uVar);
    }

    @Override // p1.d
    public final Object f(u uVar) {
        g2.c e6 = e(uVar);
        if (e6 == null) {
            return null;
        }
        return e6.get();
    }

    @Override // p1.d
    public final g2.b g(Class cls) {
        return d(u.a(cls));
    }

    public final void h(Map map, boolean z5) {
        ArrayDeque<t1.a> arrayDeque;
        for (Map.Entry entry : map.entrySet()) {
            g2.c cVar = (g2.c) entry.getValue();
            int i5 = ((c) entry.getKey()).f2388d;
            if (i5 == 1 || (i5 == 2 && z5)) {
                cVar.get();
            }
        }
        n nVar = this.f2399e;
        synchronized (nVar) {
            arrayDeque = nVar.f2409b;
            if (arrayDeque != null) {
                nVar.f2409b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            for (t1.a aVar : arrayDeque) {
                nVar.a(aVar);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [p1.q, java.lang.Object] */
    public final void i() {
        boolean z5;
        for (c cVar : this.f2396a.keySet()) {
            for (l lVar : cVar.c) {
                if (lVar.f2407b == 2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                u uVar = lVar.f2406a;
                if (z5) {
                    HashMap hashMap = this.c;
                    if (!hashMap.containsKey(uVar)) {
                        Set emptySet = Collections.emptySet();
                        ?? obj = new Object();
                        obj.f2413b = null;
                        obj.f2412a = Collections.newSetFromMap(new ConcurrentHashMap());
                        obj.f2412a.addAll(emptySet);
                        hashMap.put(uVar, obj);
                    }
                }
                HashMap hashMap2 = this.f2397b;
                if (hashMap2.containsKey(uVar)) {
                    continue;
                } else {
                    int i5 = lVar.f2407b;
                    if (i5 != 1) {
                        if (i5 != 2) {
                            hashMap2.put(uVar, new s(s.c, s.f2416d));
                        }
                    } else {
                        throw new RuntimeException(String.format("Unsatisfied dependency for component %s: %s", cVar, uVar));
                    }
                }
            }
        }
    }

    public final ArrayList j(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.f2389e == 0) {
                g2.c cVar2 = (g2.c) this.f2396a.get(cVar);
                for (u uVar : cVar.f2387b) {
                    HashMap hashMap = this.f2397b;
                    if (!hashMap.containsKey(uVar)) {
                        hashMap.put(uVar, cVar2);
                    } else {
                        arrayList2.add(new q.b((s) ((g2.c) hashMap.get(uVar)), 6, cVar2));
                    }
                }
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [p1.q, java.lang.Object] */
    public final ArrayList k() {
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.f2396a.entrySet()) {
            c cVar = (c) entry.getKey();
            if (cVar.f2389e != 0) {
                g2.c cVar2 = (g2.c) entry.getValue();
                for (u uVar : cVar.f2387b) {
                    if (!hashMap.containsKey(uVar)) {
                        hashMap.put(uVar, new HashSet());
                    }
                    ((Set) hashMap.get(uVar)).add(cVar2);
                }
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            Object key = entry2.getKey();
            HashMap hashMap2 = this.c;
            if (!hashMap2.containsKey(key)) {
                ?? obj = new Object();
                obj.f2413b = null;
                obj.f2412a = Collections.newSetFromMap(new ConcurrentHashMap());
                obj.f2412a.addAll((Set) ((Collection) entry2.getValue()));
                hashMap2.put((u) entry2.getKey(), obj);
            } else {
                q qVar = (q) hashMap2.get(entry2.getKey());
                for (g2.c cVar3 : (Set) entry2.getValue()) {
                    arrayList.add(new q.b(qVar, 7, cVar3));
                }
            }
        }
        return arrayList;
    }

    public final synchronized g2.c l(u uVar) {
        q qVar = (q) this.c.get(uVar);
        if (qVar != null) {
            return qVar;
        }
        return f2395h;
    }
}
