package w1;

import a2.n;
import a2.p;
import a2.q;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import l0.j;
import u1.u0;
import u1.z0;
import x1.i0;
import z1.b0;
import z1.c0;
import z1.d0;
import z1.e0;
import z1.f0;
import z1.j1;
import z1.l0;
import z1.m;
import z1.r;
import z1.t;
import z1.u;
/* loaded from: classes.dex */
public final class d implements l0, t {

    /* renamed from: b  reason: collision with root package name */
    public long f3349b;
    public final Object c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f3350d;

    /* renamed from: g  reason: collision with root package name */
    public Object f3353g;

    /* renamed from: e  reason: collision with root package name */
    public Object f3351e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    public Object f3352f = a2.h.f37a;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f3348a = new HashMap();

    public d(r rVar, e eVar) {
        this.c = rVar;
        this.f3350d = eVar;
    }

    @Override // z1.t
    public final void a(e2.i iVar) {
        for (Map.Entry entry : this.f3348a.entrySet()) {
            if (!i((a2.i) entry.getKey(), ((Long) entry.getValue()).longValue())) {
                iVar.accept((Long) entry.getValue());
            }
        }
    }

    @Override // z1.t
    public final long b() {
        long[] jArr = new long[1];
        a(new b0(0, jArr));
        return ((d0) this.c).f4455h.f4465a.size() + jArr[0];
    }

    @Override // z1.t
    public final int c(long j5, SparseArray sparseArray) {
        f0 f0Var = ((d0) this.c).f4455h;
        Iterator it = f0Var.f4465a.entrySet().iterator();
        int i5 = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            int i6 = ((j1) entry.getValue()).f4494b;
            if (((j1) entry.getValue()).c <= j5 && sparseArray.get(i6) == null) {
                it.remove();
                f0Var.h(i6);
                i5++;
            }
        }
        return i5;
    }

    @Override // z1.t
    public final int d(long j5) {
        f.e eVar = ((d0) this.c).f4457j;
        ArrayList arrayList = new ArrayList();
        eVar.getClass();
        e0 e0Var = new e0(((r1.d) eVar.f1222b).iterator());
        while (e0Var.c.hasNext()) {
            a2.i iVar = ((n) ((a2.g) e0Var.next())).f45b;
            if (!i(iVar, j5)) {
                arrayList.add(iVar);
                this.f3348a.remove(iVar);
            }
        }
        eVar.b(arrayList);
        return arrayList.size();
    }

    @Override // z1.t
    public final void e(u uVar) {
        for (j1 j1Var : ((d0) this.c).f4455h.f4465a.values()) {
            uVar.accept(j1Var);
        }
    }

    @Override // z1.t
    public final long f() {
        Iterator it;
        e0 e0Var;
        Iterator it2;
        d0 d0Var = (d0) this.c;
        f0 f0Var = d0Var.f4455h;
        j jVar = (j) this.f3350d;
        long j5 = 0;
        while (f0Var.f4465a.entrySet().iterator().hasNext()) {
            j5 += jVar.A((j1) ((Map.Entry) it.next()).getValue()).c(null);
        }
        f.e eVar = d0Var.f4457j;
        eVar.getClass();
        long j6 = 0;
        while (new e0(((r1.d) eVar.f1222b).iterator()).c.hasNext()) {
            j6 += jVar.y((a2.g) e0Var.next()).c(null);
        }
        long j7 = j5 + j6;
        for (c0 c0Var : d0Var.f4452e.values()) {
            long j8 = 0;
            while (c0Var.f4438a.iterator().hasNext()) {
                j8 += jVar.z((b2.i) it2.next()).c(null);
            }
            j7 += j8;
        }
        return j7;
    }

    public final u0 g(c cVar, long j5) {
        r1.d l5;
        z3.d.i("Unexpected bundle metadata element.", !(cVar instanceof e), new Object[0]);
        int size = ((r1.d) this.f3352f).size();
        if (cVar instanceof i) {
            ((List) this.f3351e).add((i) cVar);
        } else if (cVar instanceof g) {
            g gVar = (g) cVar;
            HashMap hashMap = this.f3348a;
            a2.i iVar = gVar.f3363a;
            hashMap.put(iVar, gVar);
            this.f3353g = gVar;
            if (!gVar.c) {
                q qVar = gVar.f3364b;
                n h5 = n.h(iVar, qVar);
                h5.f47e = qVar;
                l5 = ((r1.d) this.f3352f).l(iVar, h5);
                this.f3352f = l5;
                this.f3353g = null;
            }
        } else if (cVar instanceof b) {
            b bVar = (b) cVar;
            g gVar2 = (g) this.f3353g;
            if (gVar2 != null && bVar.f3347a.f45b.equals(gVar2.f3363a)) {
                n nVar = bVar.f3347a;
                a2.i iVar2 = nVar.f45b;
                nVar.f47e = ((g) this.f3353g).f3364b;
                l5 = ((r1.d) this.f3352f).l(iVar2, nVar);
                this.f3352f = l5;
                this.f3353g = null;
            } else {
                throw new IllegalArgumentException("The document being added does not match the stored metadata.");
            }
        }
        this.f3349b += j5;
        if (size == ((r1.d) this.f3352f).size()) {
            return null;
        }
        int size2 = ((r1.d) this.f3352f).size();
        e eVar = (e) this.f3350d;
        return new u0(size2, eVar.f3356d, this.f3349b, eVar.f3357e, null, 2);
    }

    public final r1.d h() {
        boolean z5;
        boolean z6;
        boolean z7;
        if (((g) this.f3353g) == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.i("Bundled documents end with a document metadata element instead of a document.", z5, new Object[0]);
        e eVar = (e) this.f3350d;
        if (eVar.f3354a != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        z3.d.i("Bundle ID must be set", z6, new Object[0]);
        int size = ((r1.d) this.f3352f).size();
        int i5 = eVar.f3356d;
        if (size == i5) {
            z7 = true;
        } else {
            z7 = false;
        }
        z3.d.i("Expected %s documents, but loaded %s.", z7, Integer.valueOf(i5), Integer.valueOf(((r1.d) this.f3352f).size()));
        String str = eVar.f3354a;
        final r rVar = (r) ((a) this.c);
        rVar.getClass();
        r1.d dVar = (r1.d) rVar.f4534a.n("Apply bundle documents", new m(rVar, (r1.d) this.f3352f, rVar.a(new i0(p.l("__bundle__/docs/" + str), null).i()), 0));
        HashMap hashMap = new HashMap();
        for (i iVar : (List) this.f3351e) {
            hashMap.put(iVar.f3368a, a2.i.f39e);
        }
        for (g gVar : this.f3348a.values()) {
            for (String str2 : gVar.f3365d) {
                hashMap.put(str2, ((r1.g) hashMap.get(str2)).f(gVar.f3363a));
            }
        }
        for (final i iVar2 : (List) this.f3351e) {
            final r1.g gVar2 = (r1.g) hashMap.get(iVar2.f3368a);
            rVar.getClass();
            final j1 a6 = rVar.a(iVar2.f3369b.f3366a);
            final int i6 = a6.f4494b;
            rVar.f4534a.o("Saved named query", new Runnable() { // from class: z1.n
                @Override // java.lang.Runnable
                public final void run() {
                    r rVar2 = r.this;
                    rVar2.getClass();
                    w1.i iVar3 = iVar2;
                    a2.q qVar = iVar3.c;
                    j1 j1Var = a6;
                    if (qVar.compareTo(j1Var.f4496e) > 0) {
                        j1 a7 = j1Var.a(com.google.protobuf.n.f712d, iVar3.c);
                        SparseArray sparseArray = rVar2.f4543k;
                        int i7 = i6;
                        sparseArray.append(i7, a7);
                        i1 i1Var = rVar2.f4541i;
                        i1Var.a(a7);
                        i1Var.h(i7);
                        i1Var.e(gVar2, i7);
                    }
                    rVar2.f4542j.f(iVar3);
                }
            });
        }
        rVar.getClass();
        rVar.f4534a.o("Save bundle", new q.b(rVar, 19, eVar));
        return dVar;
    }

    public final boolean i(a2.i iVar, long j5) {
        d0 d0Var = (d0) this.c;
        for (c0 c0Var : d0Var.f4452e.values()) {
            if (c0Var.m(iVar)) {
                return true;
            }
        }
        if (((f.e) this.f3351e).o(iVar) || d0Var.f4455h.f4466b.o(iVar)) {
            return true;
        }
        Long l5 = (Long) this.f3348a.get(iVar);
        if (l5 != null && l5.longValue() > j5) {
            return true;
        }
        return false;
    }

    @Override // z1.l0
    public final void k(j1 j1Var) {
        ((d0) this.c).f4455h.g(j1Var.b(n()));
    }

    @Override // z1.l0
    public final void l(a2.i iVar) {
        this.f3348a.put(iVar, Long.valueOf(n()));
    }

    @Override // z1.l0
    public final long n() {
        z3.d.x("Attempting to get a sequence number outside of a transaction", this.f3349b != -1, new Object[0]);
        return this.f3349b;
    }

    @Override // z1.l0
    public final void o(a2.i iVar) {
        this.f3348a.put(iVar, Long.valueOf(n()));
    }

    @Override // z1.l0
    public final void r() {
        z3.d.x("Committing a transaction without having started one", this.f3349b != -1, new Object[0]);
        this.f3349b = -1L;
    }

    @Override // z1.l0
    public final void t(a2.i iVar) {
        this.f3348a.put(iVar, Long.valueOf(n()));
    }

    @Override // z1.l0
    public final void u() {
        boolean z5;
        if (this.f3349b == -1) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("Starting a transaction without committing the previous one", z5, new Object[0]);
        z0 z0Var = (z0) this.f3353g;
        long j5 = z0Var.f3105a + 1;
        z0Var.f3105a = j5;
        this.f3349b = j5;
    }

    @Override // z1.l0
    public final void v(a2.i iVar) {
        this.f3348a.put(iVar, Long.valueOf(n()));
    }

    @Override // z1.l0
    public final void y(f.e eVar) {
        this.f3351e = eVar;
    }
}
