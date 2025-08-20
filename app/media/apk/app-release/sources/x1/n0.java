package x1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import v3.v1;
import v3.y1;
import z1.j1;
/* loaded from: classes.dex */
public final class n0 implements d2.a0 {

    /* renamed from: a  reason: collision with root package name */
    public final z1.r f3471a;

    /* renamed from: b  reason: collision with root package name */
    public final d2.b0 f3472b;

    /* renamed from: e  reason: collision with root package name */
    public final int f3474e;

    /* renamed from: m  reason: collision with root package name */
    public v1.f f3482m;

    /* renamed from: n  reason: collision with root package name */
    public n f3483n;
    public final HashMap c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f3473d = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    public final LinkedHashSet f3475f = new LinkedHashSet();

    /* renamed from: g  reason: collision with root package name */
    public final HashMap f3476g = new HashMap();

    /* renamed from: h  reason: collision with root package name */
    public final HashMap f3477h = new HashMap();

    /* renamed from: i  reason: collision with root package name */
    public final f.e f3478i = new f.e(17);

    /* renamed from: j  reason: collision with root package name */
    public final HashMap f3479j = new HashMap();

    /* renamed from: l  reason: collision with root package name */
    public final p0 f3481l = new p0(1, 1, 0);

    /* renamed from: k  reason: collision with root package name */
    public final HashMap f3480k = new HashMap();

    public n0(z1.r rVar, d2.b0 b0Var, v1.f fVar, int i5) {
        this.f3471a = rVar;
        this.f3472b = b0Var;
        this.f3474e = i5;
        this.f3482m = fVar;
    }

    public static void j(y1 y1Var, String str, Object... objArr) {
        v1 v1Var = y1Var.f3326a;
        String str2 = y1Var.f3327b;
        if (str2 == null) {
            str2 = "";
        }
        if ((v1Var == v1.f3291n && str2.contains("requires an index")) || v1Var == v1.f3289l) {
            z3.d.p(2, "Firestore", "%s: %s", String.format(str, objArr), y1Var);
        }
    }

    @Override // d2.a0
    public final void a(int i5) {
        boolean z5;
        f.e eVar;
        g("handleOnlineStateChange");
        ArrayList arrayList = new ArrayList();
        Iterator it = this.c.entrySet().iterator();
        while (true) {
            z5 = false;
            if (!it.hasNext()) {
                break;
            }
            u0 u0Var = ((k0) ((Map.Entry) it.next()).getValue()).c;
            if (u0Var.f3538a && i5 == 3) {
                u0Var.f3538a = false;
                eVar = u0Var.a(new i((a2.k) u0Var.f3540d, new o.k(7), (r1.g) u0Var.f3543g, false), null, false);
            } else {
                eVar = new f.e((Object) null, 13, Collections.emptyList());
            }
            z3.d.x("OnlineState should not affect limbo documents.", ((List) eVar.c).isEmpty(), new Object[0]);
            w0 w0Var = (w0) eVar.f1222b;
            if (w0Var != null) {
                arrayList.add(w0Var);
            }
        }
        this.f3483n.a(arrayList);
        n nVar = this.f3483n;
        nVar.f3470d = i5;
        for (m mVar : nVar.f3469b.values()) {
            Iterator it2 = mVar.f3464a.iterator();
            while (it2.hasNext()) {
                j0 j0Var = (j0) it2.next();
                j0Var.f3455e = i5;
                w0 w0Var2 = j0Var.f3456f;
                if (w0Var2 != null && !j0Var.f3454d && j0Var.d(w0Var2, i5)) {
                    j0Var.c(j0Var.f3456f);
                    z5 = true;
                }
            }
        }
        if (z5) {
            nVar.b();
        }
    }

    @Override // d2.a0
    public final void b(o0.d dVar) {
        boolean z5;
        g("handleRemoteEvent");
        for (Map.Entry entry : ((Map) dVar.f2204d).entrySet()) {
            d2.e0 e0Var = (d2.e0) entry.getValue();
            m0 m0Var = (m0) this.f3477h.get((Integer) entry.getKey());
            if (m0Var != null) {
                int size = e0Var.c.c.size();
                r1.g gVar = e0Var.f908d;
                int size2 = gVar.c.size() + size;
                r1.g gVar2 = e0Var.f909e;
                if (gVar2.c.size() + size2 <= 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z3.d.x("Limbo resolution for single document contains multiple changes.", z5, new Object[0]);
                if (e0Var.c.c.size() > 0) {
                    m0Var.f3467b = true;
                } else if (gVar.c.size() > 0) {
                    z3.d.x("Received change for limbo target document without add.", m0Var.f3467b, new Object[0]);
                } else if (gVar2.c.size() > 0) {
                    z3.d.x("Received remove for limbo target document without add.", m0Var.f3467b, new Object[0]);
                    m0Var.f3467b = false;
                }
            }
        }
        z1.r rVar = this.f3471a;
        rVar.getClass();
        h((r1.d) rVar.f4534a.n("Apply remote event", new z1.m(rVar, dVar, (a2.q) dVar.c, 1)), dVar);
    }

    @Override // d2.a0
    public final void c(o0.d dVar) {
        g("handleSuccessfulWrite");
        k(((b2.i) dVar.c).f411a, null);
        o(((b2.i) dVar.c).f411a);
        z1.r rVar = this.f3471a;
        rVar.getClass();
        h((r1.d) rVar.f4534a.n("Acknowledge batch", new p1.r(rVar, 7, dVar)), null);
    }

    @Override // d2.a0
    public final void d(int i5, y1 y1Var) {
        g("handleRejectedWrite");
        z1.r rVar = this.f3471a;
        rVar.getClass();
        r1.d dVar = (r1.d) rVar.f4534a.n("Reject batch", new v1.d(i5, rVar));
        if (!dVar.isEmpty()) {
            j(y1Var, "Write failed at %s", ((a2.i) dVar.j()).c);
        }
        k(i5, y1Var);
        o(i5);
        h(dVar, null);
    }

    @Override // d2.a0
    public final r1.g e(int i5) {
        m0 m0Var = (m0) this.f3477h.get(Integer.valueOf(i5));
        if (m0Var != null && m0Var.f3467b) {
            return a2.i.f39e.f(m0Var.f3466a);
        }
        r1.g gVar = a2.i.f39e;
        HashMap hashMap = this.f3473d;
        if (hashMap.containsKey(Integer.valueOf(i5))) {
            for (i0 i0Var : (List) hashMap.get(Integer.valueOf(i5))) {
                HashMap hashMap2 = this.c;
                if (hashMap2.containsKey(i0Var)) {
                    r1.g gVar2 = (r1.g) ((k0) hashMap2.get(i0Var)).c.f3541e;
                    if (gVar.c.size() >= gVar2.c.size()) {
                        gVar2 = gVar;
                        gVar = gVar2;
                    }
                    Iterator it = gVar.iterator();
                    while (true) {
                        r1.f fVar = (r1.f) it;
                        if (!fVar.hasNext()) {
                            break;
                        }
                        gVar2 = gVar2.f(fVar.next());
                    }
                    gVar = gVar2;
                }
            }
        }
        return gVar;
    }

    @Override // d2.a0
    public final void f(int i5, y1 y1Var) {
        a2.i iVar;
        g("handleRejectedListen");
        HashMap hashMap = this.f3477h;
        m0 m0Var = (m0) hashMap.get(Integer.valueOf(i5));
        if (m0Var != null) {
            iVar = m0Var.f3466a;
        } else {
            iVar = null;
        }
        if (iVar != null) {
            this.f3476g.remove(iVar);
            hashMap.remove(Integer.valueOf(i5));
            l();
            a2.q qVar = a2.q.f52d;
            b(new o0.d(qVar, Collections.emptyMap(), Collections.emptyMap(), Collections.singletonMap(iVar, a2.n.h(iVar, qVar)), Collections.singleton(iVar), 4));
            return;
        }
        z1.r rVar = this.f3471a;
        rVar.getClass();
        rVar.f4534a.o("Release target", new z1.o(i5, 0, rVar));
        m(i5, y1Var);
    }

    public final void g(String str) {
        z3.d.x("Trying to call %s before setting callback", this.f3483n != null, str);
    }

    public final void h(r1.d dVar, o0.d dVar2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = this.c.entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            z1.r rVar = this.f3471a;
            boolean z5 = false;
            if (hasNext) {
                k0 k0Var = (k0) ((Map.Entry) it.next()).getValue();
                u0 u0Var = k0Var.c;
                d2.e0 e0Var = null;
                i c = u0Var.c(dVar, null);
                if (c.f3433b) {
                    c = u0Var.c((r1.d) rVar.b(k0Var.f3459a, false).f1222b, c);
                }
                int i5 = k0Var.f3460b;
                if (dVar2 != null) {
                    e0Var = (d2.e0) ((Map) dVar2.f2204d).get(Integer.valueOf(i5));
                }
                if (dVar2 != null && ((Map) dVar2.f2203b).get(Integer.valueOf(i5)) != null) {
                    z5 = true;
                }
                f.e a6 = k0Var.c.a(c, e0Var, z5);
                q(i5, (List) a6.c);
                w0 w0Var = (w0) a6.f1222b;
                if (w0Var != null) {
                    arrayList.add(w0Var);
                    w0 w0Var2 = (w0) a6.f1222b;
                    ArrayList arrayList3 = new ArrayList();
                    z1.c cVar = a2.i.f38d;
                    r1.g gVar = new r1.g(arrayList3, cVar);
                    r1.g gVar2 = new r1.g(new ArrayList(), cVar);
                    for (k kVar : w0Var2.f3552d) {
                        int ordinal = kVar.f3457a.ordinal();
                        a2.g gVar3 = kVar.f3458b;
                        if (ordinal != 0) {
                            if (ordinal == 1) {
                                gVar = gVar.f(((a2.n) gVar3).f45b);
                            }
                        } else {
                            gVar2 = gVar2.f(((a2.n) gVar3).f45b);
                        }
                    }
                    arrayList2.add(new z1.s(i5, w0Var2.f3553e, gVar, gVar2));
                }
            } else {
                this.f3483n.a(arrayList);
                rVar.getClass();
                rVar.f4534a.o("notifyLocalViewChanges", new z1.l(rVar, arrayList2, 0));
                return;
            }
        }
    }

    public final int i(i0 i0Var, boolean z5) {
        boolean z6;
        g("listen");
        HashMap hashMap = this.c;
        z3.d.x("We already listen to query: %s", !hashMap.containsKey(i0Var), i0Var);
        o0 i5 = i0Var.i();
        z1.r rVar = this.f3471a;
        j1 a6 = rVar.a(i5);
        int i6 = a6.f4494b;
        com.google.protobuf.n nVar = a6.f4498g;
        f.e b6 = rVar.b(i0Var, true);
        v0 v0Var = v0.c;
        HashMap hashMap2 = this.f3473d;
        if (hashMap2.get(Integer.valueOf(i6)) != null) {
            v0Var = (v0) ((k0) hashMap.get((i0) ((List) hashMap2.get(Integer.valueOf(i6))).get(0))).c.c;
        }
        if (v0Var == v0.f3547e) {
            z6 = true;
        } else {
            z6 = false;
        }
        r1.g gVar = a2.i.f39e;
        d2.e0 e0Var = new d2.e0(nVar, z6, gVar, gVar, gVar);
        u0 u0Var = new u0(i0Var, (r1.g) b6.c);
        f.e a7 = u0Var.a(u0Var.c((r1.d) b6.f1222b, null), e0Var, false);
        q(i6, (List) a7.c);
        hashMap.put(i0Var, new k0(i0Var, i6, u0Var));
        if (!hashMap2.containsKey(Integer.valueOf(i6))) {
            hashMap2.put(Integer.valueOf(i6), new ArrayList(1));
        }
        ((List) hashMap2.get(Integer.valueOf(i6))).add(i0Var);
        this.f3483n.a(Collections.singletonList((w0) a7.f1222b));
        if (z5) {
            this.f3472b.d(a6);
        }
        return a6.f4494b;
    }

    public final void k(int i5, y1 y1Var) {
        Map map = (Map) this.f3479j.get(this.f3482m);
        if (map != null) {
            Integer valueOf = Integer.valueOf(i5);
            f1.i iVar = (f1.i) map.get(valueOf);
            if (iVar != null) {
                if (y1Var != null) {
                    iVar.a(e2.s.h(y1Var));
                } else {
                    iVar.b(null);
                }
                map.remove(valueOf);
            }
        }
    }

    public final void l() {
        while (true) {
            LinkedHashSet linkedHashSet = this.f3475f;
            if (!linkedHashSet.isEmpty()) {
                HashMap hashMap = this.f3476g;
                if (hashMap.size() < this.f3474e) {
                    Iterator it = linkedHashSet.iterator();
                    a2.i iVar = (a2.i) it.next();
                    it.remove();
                    p0 p0Var = this.f3481l;
                    int i5 = p0Var.f3504a;
                    p0Var.f3504a = i5 + 2;
                    this.f3477h.put(Integer.valueOf(i5), new m0(iVar));
                    hashMap.put(iVar, Integer.valueOf(i5));
                    this.f3472b.d(new j1(new i0(iVar.c, null).i(), i5, -1L, z1.k0.f4503f));
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void m(int i5, y1 y1Var) {
        HashMap hashMap = this.f3473d;
        for (i0 i0Var : (List) hashMap.get(Integer.valueOf(i5))) {
            this.c.remove(i0Var);
            if (!y1Var.e()) {
                HashMap hashMap2 = this.f3483n.f3469b;
                m mVar = (m) hashMap2.get(i0Var);
                if (mVar != null) {
                    Iterator it = mVar.f3464a.iterator();
                    while (it.hasNext()) {
                        ((j0) it.next()).c.a(null, e2.s.h(y1Var));
                    }
                }
                hashMap2.remove(i0Var);
                j(y1Var, "Listen for %s failed", i0Var);
            }
        }
        hashMap.remove(Integer.valueOf(i5));
        f.e eVar = this.f3478i;
        r1.g D = eVar.D(i5);
        eVar.E(i5);
        Iterator it2 = D.iterator();
        while (true) {
            r1.f fVar = (r1.f) it2;
            if (fVar.hasNext()) {
                a2.i iVar = (a2.i) fVar.next();
                if (!eVar.o(iVar)) {
                    n(iVar);
                }
            } else {
                return;
            }
        }
    }

    public final void n(a2.i iVar) {
        this.f3475f.remove(iVar);
        HashMap hashMap = this.f3476g;
        Integer num = (Integer) hashMap.get(iVar);
        if (num != null) {
            this.f3472b.j(num.intValue());
            hashMap.remove(iVar);
            this.f3477h.remove(num);
            l();
        }
    }

    public final void o(int i5) {
        HashMap hashMap = this.f3480k;
        if (hashMap.containsKey(Integer.valueOf(i5))) {
            for (f1.i iVar : (List) hashMap.get(Integer.valueOf(i5))) {
                iVar.b(null);
            }
            hashMap.remove(Integer.valueOf(i5));
        }
    }

    public final void p(i0 i0Var, boolean z5) {
        boolean z6;
        g("stopListening");
        HashMap hashMap = this.c;
        k0 k0Var = (k0) hashMap.get(i0Var);
        if (k0Var != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        z3.d.x("Trying to stop listening to a query not found", z6, new Object[0]);
        hashMap.remove(i0Var);
        int i5 = k0Var.f3460b;
        List list = (List) this.f3473d.get(Integer.valueOf(i5));
        list.remove(i0Var);
        if (list.isEmpty()) {
            z1.r rVar = this.f3471a;
            rVar.getClass();
            rVar.f4534a.o("Release target", new z1.o(i5, 0, rVar));
            if (z5) {
                this.f3472b.j(i5);
            }
            m(i5, y1.f3315e);
        }
    }

    public final void q(int i5, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e0 e0Var = (e0) it.next();
            int ordinal = e0Var.f3406a.ordinal();
            f.e eVar = this.f3478i;
            a2.i iVar = e0Var.f3407b;
            if (ordinal != 0) {
                if (ordinal == 1) {
                    z3.d.p(1, "n0", "Document no longer in limbo: %s", iVar);
                    eVar.getClass();
                    z1.d dVar = new z1.d(i5, iVar);
                    eVar.f1222b = ((r1.g) eVar.f1222b).h(dVar);
                    eVar.c = ((r1.g) eVar.c).h(dVar);
                    if (!eVar.o(iVar)) {
                        n(iVar);
                    }
                } else {
                    z3.d.q("Unknown limbo change type: %s", e0Var.f3406a);
                    throw null;
                }
            } else {
                eVar.getClass();
                z1.d dVar2 = new z1.d(i5, iVar);
                eVar.f1222b = ((r1.g) eVar.f1222b).f(dVar2);
                eVar.c = ((r1.g) eVar.c).f(dVar2);
                if (!this.f3476g.containsKey(iVar)) {
                    LinkedHashSet linkedHashSet = this.f3475f;
                    if (!linkedHashSet.contains(iVar)) {
                        z3.d.p(1, "n0", "New document in limbo: %s", iVar);
                        linkedHashSet.add(iVar);
                        l();
                    }
                }
            }
        }
    }
}
