package p1;

import android.app.Activity;
import android.database.Cursor;
import android.util.SparseArray;
import com.google.protobuf.q0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import m2.d0;
import m2.h2;
import m2.k2;
import m2.p0;
import m2.u1;
import q.c0;
import s3.w;
import s3.y1;
import u1.j0;
import u1.m1;
import u1.r0;
import u1.z0;
import v3.a1;
import v3.k1;
import v3.n1;
import x1.a0;
import x1.i0;
import x1.x;
import z1.m0;
import z1.y;
/* loaded from: classes.dex */
public final /* synthetic */ class r implements g2.a, f1.a, f1.d, e2.q, f1.e, j3.c, e2.o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2414a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2415b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r(Object obj, int i5, Object obj2) {
        this.f2414a = i5;
        this.f2415b = obj;
        this.c = obj2;
    }

    @Override // e2.o
    public Object apply(Object obj) {
        int i5 = this.f2414a;
        int i6 = 2;
        boolean z5 = true;
        Object obj2 = this.c;
        Object obj3 = this.f2415b;
        switch (i5) {
            case 0:
                final x1.e eVar = (x1.e) obj3;
                final a0 a0Var = (a0) obj;
                a0Var.d();
                a0Var.f3388d.a(new x(a0Var, eVar, 0));
                r0 r0Var = new r0() { // from class: u1.h0
                    @Override // u1.r0
                    public final void remove() {
                        x1.e eVar2 = x1.e.this;
                        x1.a0 a0Var2 = a0Var;
                        eVar2.c = true;
                        a0Var2.getClass();
                        a0Var2.f3388d.a(new x1.x(a0Var2, eVar2, 1));
                    }
                };
                z3.d.c((Activity) obj2, r0Var);
                return r0Var;
            case 1:
                a0 a0Var2 = (a0) obj;
                a0Var2.d();
                e2.e eVar2 = a0Var2.f3388d.f1075a;
                q1.e eVar3 = new q1.e(a0Var2, (m1) obj3, (e2.o) obj2, 2);
                f1.i iVar = new f1.i();
                eVar2.execute(new q.c(eVar3, eVar2, iVar, 8));
                return iVar.f1234a;
            case 2:
                f.e eVar4 = (f.e) obj3;
                String str = (String) obj2;
                Cursor cursor = (Cursor) obj;
                eVar4.getClass();
                if (cursor == null) {
                    return null;
                }
                try {
                    l2.c C = l2.c.C(cursor.getBlob(2));
                    l0.j jVar = (l0.j) eVar4.c;
                    jVar.getClass();
                    if (C.y().equals(l2.b.f1944d)) {
                        i6 = 1;
                    }
                    String z6 = C.z();
                    u1 A = C.A();
                    ((d2.x) jVar.f1897b).getClass();
                    return new w1.i(str, new w1.h(d2.x.e(z6, A), i6), new a2.q(new l1.p(cursor.getLong(0), cursor.getInt(1))));
                } catch (q0 e6) {
                    z3.d.q("NamedQuery failed to parse: %s", e6);
                    throw null;
                }
            default:
                Set set = (Set) obj2;
                a2.n nVar = (a2.n) obj;
                if (!((i0) obj3).g(nVar) && !set.contains(nVar.f45b)) {
                    z5 = false;
                }
                return Boolean.valueOf(z5);
        }
    }

    @Override // e2.q
    public Object b() {
        Locale locale;
        boolean z5;
        boolean z6;
        boolean z7;
        int i5 = this.f2414a;
        int i6 = 2;
        int i7 = 0;
        Object obj = this.c;
        Object obj2 = this.f2415b;
        switch (i5) {
            case 4:
                y yVar = (y) obj;
                SparseArray sparseArray = ((z1.r) obj2).f4543k;
                z0 z0Var = yVar.f4586b;
                long j5 = -1;
                if (z0Var.f3105a == -1) {
                    z3.d.p(1, "LruGarbageCollector", "Garbage collection skipped; disabled", new Object[0]);
                    return new Object();
                }
                z1.t tVar = yVar.f4585a;
                long f6 = tVar.f();
                long j6 = z0Var.f3105a;
                if (f6 < j6) {
                    z3.d.p(1, "LruGarbageCollector", "Garbage collection skipped; Cache size " + f6 + " is lower than threshold " + j6, new Object[0]);
                    return new Object();
                }
                long currentTimeMillis = System.currentTimeMillis();
                int b6 = (int) ((10 / 100.0f) * ((float) tVar.b()));
                if (b6 > 1000) {
                    z3.d.p(1, "LruGarbageCollector", c0.c("Capping sequence numbers to collect down to the maximum of 1000 from ", b6), new Object[0]);
                    b6 = 1000;
                }
                long currentTimeMillis2 = System.currentTimeMillis();
                if (b6 != 0) {
                    z1.x xVar = new z1.x(b6);
                    tVar.e(new z1.u(xVar, 0));
                    tVar.a(new z1.u(xVar, 1));
                    j5 = ((Long) xVar.f4580a.peek()).longValue();
                }
                long currentTimeMillis3 = System.currentTimeMillis();
                int c = tVar.c(j5, sparseArray);
                long currentTimeMillis4 = System.currentTimeMillis();
                int d6 = tVar.d(j5);
                long currentTimeMillis5 = System.currentTimeMillis();
                if (z3.d.I()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("LRU Garbage Collection:\n\tCounted targets in " + (currentTimeMillis2 - currentTimeMillis) + "ms\n");
                    sb.append(String.format(Locale.ROOT, "\tDetermined least recently used %d sequence numbers in %dms\n", Integer.valueOf(b6), Long.valueOf(currentTimeMillis3 - currentTimeMillis2)));
                    z3.d.p(1, "LruGarbageCollector", ((sb.toString() + String.format(locale, "\tRemoved %d targets in %dms\n", Integer.valueOf(c), Long.valueOf(currentTimeMillis4 - currentTimeMillis3))) + String.format(locale, "\tRemoved %d documents in %dms\n", Integer.valueOf(d6), Long.valueOf(currentTimeMillis5 - currentTimeMillis4))) + String.format(locale, "Total Duration: %dms", Long.valueOf(currentTimeMillis5 - currentTimeMillis)), new Object[0]);
                }
                return new Object();
            case 5:
                z1.r rVar = (z1.r) obj2;
                w1.e eVar = (w1.e) obj;
                int i8 = z1.r.f4533o;
                rVar.getClass();
                w1.e g5 = rVar.f4542j.g(eVar.f3354a);
                if (g5 != null && g5.c.compareTo(eVar.c) >= 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                return Boolean.valueOf(z5);
            case 6:
                return ((z1.r) obj2).f4542j.h((String) obj);
            default:
                z1.r rVar2 = (z1.r) obj2;
                o0.d dVar = (o0.d) obj;
                int i9 = z1.r.f4533o;
                rVar2.getClass();
                b2.i iVar = (b2.i) dVar.c;
                rVar2.c.h(iVar, (com.google.protobuf.n) dVar.f2205e);
                b2.i iVar2 = (b2.i) dVar.c;
                Iterator it = iVar2.b().iterator();
                while (it.hasNext()) {
                    a2.i iVar3 = (a2.i) it.next();
                    m0 m0Var = rVar2.f4537e;
                    a2.n x5 = m0Var.x(iVar3);
                    a2.q qVar = (a2.q) ((r1.d) dVar.f2206f).g(iVar3);
                    if (qVar != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z3.d.x("docVersions should contain every doc in the write.", z6, new Object[i7]);
                    if (x5.f46d.compareTo(qVar) < 0) {
                        List list = iVar2.f413d;
                        int size = list.size();
                        List list2 = (List) dVar.f2203b;
                        if (list2.size() == size) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        Object[] objArr = new Object[i6];
                        objArr[i7] = Integer.valueOf(size);
                        objArr[1] = Integer.valueOf(list2.size());
                        z3.d.x("Mismatch between mutations length (%d) and results length (%d)", z7, objArr);
                        for (int i10 = 0; i10 < size; i10++) {
                            b2.h hVar = (b2.h) list.get(i10);
                            if (hVar.f409a.equals(x5.f45b)) {
                                hVar.b(x5, (b2.j) list2.get(i10));
                            }
                        }
                        if (!c0.b(x5.c, 1)) {
                            m0Var.s(x5, (a2.q) dVar.f2204d);
                        }
                    }
                    i6 = 2;
                    i7 = 0;
                }
                rVar2.c.d(iVar2);
                rVar2.c.c();
                rVar2.f4536d.g(((b2.i) dVar.c).f411a);
                z1.j jVar = rVar2.f4538f;
                HashSet hashSet = new HashSet();
                for (int i11 = 0; i11 < ((List) dVar.f2203b).size(); i11++) {
                    if (!((b2.j) ((List) dVar.f2203b).get(i11)).f415b.isEmpty()) {
                        hashSet.add(((b2.h) ((b2.i) dVar.c).f413d.get(i11)).f409a);
                    }
                }
                jVar.g(jVar.f4487a.w(hashSet));
                return rVar2.f4538f.b(iVar.b());
        }
    }

    @Override // f1.d
    public void c(f1.h hVar) {
        f1.h h5;
        switch (this.f2414a) {
            case 2:
                x1.r0 r0Var = (x1.r0) this.f2415b;
                f1.h hVar2 = (f1.h) this.c;
                r0Var.getClass();
                if (hVar.m()) {
                    ((f1.i) r0Var.f3521f).b(hVar2.j());
                    return;
                } else {
                    r0Var.n(hVar);
                    return;
                }
            default:
                x1.r0 r0Var2 = (x1.r0) this.f2415b;
                x1.q0 q0Var = (x1.q0) this.c;
                r0Var2.getClass();
                if (!hVar.m()) {
                    r0Var2.n(hVar);
                    return;
                }
                z3.d.x("A transaction object cannot be used after its update callback has been invoked.", !q0Var.f3509d, new Object[0]);
                j0 j0Var = q0Var.f3510e;
                if (j0Var != null) {
                    h5 = x4.x.p(j0Var);
                } else {
                    HashSet hashSet = new HashSet(q0Var.f3508b.keySet());
                    Iterator it = q0Var.c.iterator();
                    while (it.hasNext()) {
                        hashSet.remove(((b2.h) it.next()).f409a);
                    }
                    Iterator it2 = hashSet.iterator();
                    while (it2.hasNext()) {
                        a2.i iVar = (a2.i) it2.next();
                        q0Var.c.add(new b2.h(iVar, q0Var.a(iVar)));
                    }
                    q0Var.f3509d = true;
                    d2.l lVar = q0Var.f3507a;
                    ArrayList arrayList = q0Var.c;
                    lVar.getClass();
                    m2.l y5 = m2.m.y();
                    String str = lVar.f942a.f997b;
                    y5.d();
                    m2.m.v((m2.m) y5.f671d, str);
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        k2 i5 = lVar.f942a.i((b2.h) it3.next());
                        y5.d();
                        m2.m.w((m2.m) y5.f671d, i5);
                    }
                    d2.r rVar = lVar.c;
                    n1 n1Var = d0.f1975b;
                    if (n1Var == null) {
                        synchronized (d0.class) {
                            try {
                                n1Var = d0.f1975b;
                                if (n1Var == null) {
                                    k1 b6 = n1.b();
                                    b6.c = v3.m1.c;
                                    b6.f3222d = n1.a("google.firestore.v1.Firestore", "Commit");
                                    b6.f3223e = true;
                                    m2.m x5 = m2.m.x();
                                    com.google.protobuf.x xVar = c4.c.f518a;
                                    b6.f3220a = new c4.b(x5);
                                    b6.f3221b = new c4.b(m2.n.x());
                                    n1 a6 = b6.a();
                                    d0.f1975b = a6;
                                    n1Var = a6;
                                }
                            } finally {
                            }
                        }
                    }
                    rVar.getClass();
                    f1.i iVar2 = new f1.i();
                    rVar.f978d.a(n1Var).c(rVar.f976a.f1075a, new z1.m(rVar, iVar2, (m2.m) y5.b(), 5));
                    h5 = iVar2.f1234a.f(lVar.f943b.f1075a, new a(6, lVar)).h(e2.m.f1089b, new o.c(11));
                }
                h5.c(((e2.g) r0Var2.f3518b).f1075a, new r(r0Var2, 2, hVar));
                return;
        }
    }

    @Override // f1.a
    public Object e(f1.h hVar) {
        int i5 = this.f2414a;
        Object obj = this.c;
        Object obj2 = this.f2415b;
        switch (i5) {
            case 1:
                u1.e eVar = (u1.e) obj2;
                f1.i iVar = (f1.i) obj;
                eVar.getClass();
                if (hVar.m()) {
                    iVar.b(new u1.f(eVar, (Map) hVar.j()));
                    return null;
                }
                iVar.a(hVar.i());
                return null;
            case 8:
                d2.l lVar = (d2.l) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = d2.l.f941d;
                lVar.getClass();
                if (!hVar.m()) {
                    if ((hVar.i() instanceof j0) && ((j0) hVar.i()).c == u1.i0.f3041n) {
                        d2.r rVar = lVar.c;
                        rVar.f977b.o();
                        rVar.c.o();
                    }
                    throw hVar.i();
                }
                HashMap hashMap2 = new HashMap();
                for (Map.Entry entry : ((p0) hVar.j()).x().w().entrySet()) {
                    z3.d.x("%s not present in aliasMap", hashMap.containsKey(entry.getKey()), entry.getKey());
                    hashMap2.put((String) hashMap.get(entry.getKey()), (h2) entry.getValue());
                }
                return hashMap2;
            default:
                d2.u uVar = (d2.u) obj2;
                uVar.getClass();
                return x4.x.q(((a1) hVar.j()).o((n1) obj, uVar.c));
        }
    }

    @Override // g2.a
    public void g(g2.c cVar) {
        ((g2.a) this.f2415b).g(cVar);
        ((g2.a) this.c).g(cVar);
    }

    @Override // j3.c
    public void k(Object obj) {
        w l5;
        y1 y1Var = (y1) this.f2415b;
        String str = (String) this.c;
        if (obj instanceof List) {
            List list = (List) obj;
            if (list.size() > 1) {
                y1Var.a(new w((String) list.get(0), (String) list.get(1), list.get(2)));
                return;
            } else if (list.get(0) == null) {
                l5 = new w("null-error", "Flutter api returned null value for non-null return value.", "");
            } else {
                y1Var.b((s3.u1) list.get(0));
                return;
            }
        } else {
            l5 = z3.d.l(str);
        }
        y1Var.a(l5);
    }

    @Override // f1.e
    public void l(Exception exc) {
        p3.b bVar = (p3.b) this.f2415b;
        bVar.getClass();
        ((j3.g) this.c).b(exc.getMessage(), t0.a.s(exc));
        bVar.b();
    }
}
