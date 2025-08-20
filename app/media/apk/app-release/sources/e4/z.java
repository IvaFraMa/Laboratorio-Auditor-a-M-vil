package e4;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import java.util.logging.Logger;
import m2.d0;
import s3.h1;
import v3.c0;
import v3.g0;
import v3.s0;
import v3.t0;
import v3.u0;
import v3.w0;
import v3.y0;
import v3.y1;
import x3.i4;
import x3.p4;
/* loaded from: classes.dex */
public final class z extends w0 {

    /* renamed from: m  reason: collision with root package name */
    public static final Logger f1178m = Logger.getLogger(z.class.getName());

    /* renamed from: g  reason: collision with root package name */
    public final g0 f1180g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f1181h;

    /* renamed from: j  reason: collision with root package name */
    public v3.t f1183j;

    /* renamed from: k  reason: collision with root package name */
    public final AtomicInteger f1184k;

    /* renamed from: l  reason: collision with root package name */
    public u0 f1185l;

    /* renamed from: f  reason: collision with root package name */
    public final LinkedHashMap f1179f = new LinkedHashMap();

    /* renamed from: i  reason: collision with root package name */
    public final p4 f1182i = new p4();

    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, v3.u0] */
    public z(g0 g0Var) {
        d0.j(g0Var, "helper");
        this.f1180g = g0Var;
        f1178m.log(Level.FINE, "Created");
        this.f1184k = new AtomicInteger(new Random().nextInt());
        this.f1185l = new Object();
    }

    @Override // v3.w0
    public final void c(y1 y1Var) {
        if (this.f1183j != v3.t.f3270d) {
            this.f1180g.s(v3.t.f3271e, new i4(s0.a(y1Var), 1));
        }
    }

    @Override // v3.w0
    public final void f() {
        Level level = Level.FINE;
        Logger logger = f1178m;
        logger.log(level, "Shutdown");
        LinkedHashMap linkedHashMap = this.f1179f;
        for (j jVar : linkedHashMap.values()) {
            jVar.c.f();
            jVar.f1135e = v3.t.f3273g;
            logger.log(Level.FINE, "Child balancer {0} deleted", jVar.f1132a);
        }
        linkedHashMap.clear();
    }

    @Override // v3.w0
    /* renamed from: g */
    public final y1 a(t0 t0Var) {
        try {
            this.f1181h = true;
            h1 h5 = h(t0Var);
            if (!((y1) h5.f2722b).e()) {
                return (y1) h5.f2722b;
            }
            k();
            for (j jVar : (List) h5.c) {
                jVar.c.f();
                jVar.f1135e = v3.t.f3273g;
                f1178m.log(Level.FINE, "Child balancer {0} deleted", jVar.f1132a);
            }
            return (y1) h5.f2722b;
        } finally {
            this.f1181h = false;
        }
    }

    public final h1 h(t0 t0Var) {
        LinkedHashMap linkedHashMap;
        h1.h l5;
        k kVar;
        c0 c0Var;
        Level level = Level.FINE;
        Logger logger = f1178m;
        logger.log(level, "Received resolution result: {0}", t0Var);
        HashMap hashMap = new HashMap();
        List list = t0Var.f3275a;
        Iterator it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            linkedHashMap = this.f1179f;
            if (!hasNext) {
                break;
            }
            k kVar2 = new k((c0) it.next());
            j jVar = (j) linkedHashMap.get(kVar2);
            if (jVar != null) {
                hashMap.put(kVar2, jVar);
            } else {
                hashMap.put(kVar2, new j(this, kVar2, this.f1182i, new i4(s0.f3266e, 1)));
            }
        }
        if (hashMap.isEmpty()) {
            y1 g5 = y1.f3324n.g("NameResolver returned no usable address. " + t0Var);
            c(g5);
            return new h1(g5, (ArrayList) null);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            Object key = entry.getKey();
            y0 y0Var = ((j) entry.getValue()).f1134d;
            Object obj = ((j) entry.getValue()).f1133b;
            if (!linkedHashMap.containsKey(key)) {
                linkedHashMap.put(key, (j) entry.getValue());
            } else {
                j jVar2 = (j) linkedHashMap.get(key);
                if (jVar2.f1137g) {
                    jVar2.f1137g = false;
                }
            }
            j jVar3 = (j) linkedHashMap.get(key);
            if (key instanceof c0) {
                kVar = new k((c0) key);
            } else {
                d0.d("key is wrong type", key instanceof k);
                kVar = (k) key;
            }
            Iterator it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    c0Var = (c0) it2.next();
                    if (kVar.equals(new k(c0Var))) {
                        break;
                    }
                } else {
                    c0Var = null;
                    break;
                }
            }
            d0.j(c0Var, key + " no longer present in load balancer children");
            v3.c cVar = v3.c.f3155b;
            List singletonList = Collections.singletonList(c0Var);
            v3.c cVar2 = v3.c.f3155b;
            v3.b bVar = w0.f3302e;
            Boolean bool = Boolean.TRUE;
            IdentityHashMap identityHashMap = new IdentityHashMap(1);
            identityHashMap.put(bVar, bool);
            for (Map.Entry entry2 : cVar2.f3156a.entrySet()) {
                if (!identityHashMap.containsKey(entry2.getKey())) {
                    identityHashMap.put((v3.b) entry2.getKey(), entry2.getValue());
                }
            }
            t0 t0Var2 = new t0(singletonList, new v3.c(identityHashMap), obj);
            ((j) linkedHashMap.get(key)).getClass();
            if (!jVar3.f1137g) {
                jVar3.c.d(t0Var2);
            }
        }
        ArrayList arrayList = new ArrayList();
        Set keySet = linkedHashMap.keySet();
        h1.f fVar = h1.h.f1385d;
        if (keySet instanceof h1.d) {
            l5 = ((h1.d) keySet).f();
            if (l5.k()) {
                Object[] array = l5.toArray(h1.d.c);
                l5 = h1.h.l(array.length, array);
            }
        } else {
            Object[] array2 = keySet.toArray();
            int length = array2.length;
            for (int i5 = 0; i5 < length; i5++) {
                if (array2[i5] == null) {
                    throw new NullPointerException(q.c0.c("at index ", i5));
                }
            }
            l5 = h1.h.l(array2.length, array2);
        }
        h1.f listIterator = l5.listIterator(0);
        while (listIterator.hasNext()) {
            Object next = listIterator.next();
            if (!hashMap.containsKey(next)) {
                j jVar4 = (j) linkedHashMap.get(next);
                if (!jVar4.f1137g) {
                    LinkedHashMap linkedHashMap2 = jVar4.f1138h.f1179f;
                    Object obj2 = jVar4.f1132a;
                    linkedHashMap2.remove(obj2);
                    jVar4.f1137g = true;
                    logger.log(Level.FINE, "Child balancer {0} deactivated", obj2);
                }
                arrayList.add(jVar4);
            }
        }
        return new h1(y1.f3315e, arrayList);
    }

    public final y i(Collection collection) {
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((j) it.next()).f1136f);
        }
        return new y(arrayList, this.f1184k);
    }

    public final void j(v3.t tVar, u0 u0Var) {
        if (tVar == this.f1183j && u0Var.equals(this.f1185l)) {
            return;
        }
        this.f1180g.s(tVar, u0Var);
        this.f1183j = tVar;
        this.f1185l = u0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, v3.u0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k() {
        /*
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.LinkedHashMap r1 = r6.f1179f
            java.util.Collection r2 = r1.values()
            java.util.Iterator r2 = r2.iterator()
        Lf:
            boolean r3 = r2.hasNext()
            v3.t r4 = v3.t.f3270d
            if (r3 == 0) goto L29
            java.lang.Object r3 = r2.next()
            e4.j r3 = (e4.j) r3
            boolean r5 = r3.f1137g
            if (r5 != 0) goto Lf
            v3.t r5 = r3.f1135e
            if (r5 != r4) goto Lf
            r0.add(r3)
            goto Lf
        L29:
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L64
            java.util.Collection r0 = r1.values()
            java.util.Iterator r0 = r0.iterator()
        L37:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L56
            java.lang.Object r2 = r0.next()
            e4.j r2 = (e4.j) r2
            v3.t r2 = r2.f1135e
            v3.t r3 = v3.t.c
            if (r2 == r3) goto L4d
            v3.t r4 = v3.t.f3272f
            if (r2 != r4) goto L37
        L4d:
            e4.x r0 = new e4.x
            r0.<init>()
            r6.j(r3, r0)
            goto L6b
        L56:
            v3.t r0 = v3.t.f3271e
            java.util.Collection r1 = r1.values()
            e4.y r1 = r6.i(r1)
            r6.j(r0, r1)
            goto L6b
        L64:
            e4.y r0 = r6.i(r0)
            r6.j(r4, r0)
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.z.k():void");
    }
}
