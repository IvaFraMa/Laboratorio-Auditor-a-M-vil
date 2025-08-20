package z1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
/* loaded from: classes.dex */
public final class c0 implements g0 {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f4438a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public r1.g f4439b = new r1.g(Collections.emptyList(), d.c);
    public int c = 1;

    /* renamed from: d  reason: collision with root package name */
    public com.google.protobuf.n f4440d = d2.n0.f960w;

    /* renamed from: e  reason: collision with root package name */
    public final d0 f4441e;

    /* renamed from: f  reason: collision with root package name */
    public final a0 f4442f;

    public c0(d0 d0Var) {
        this.f4441e = d0Var;
        this.f4442f = d0Var.f4454g;
    }

    @Override // z1.g0
    public final void a() {
        if (this.f4438a.isEmpty()) {
            this.c = 1;
        }
    }

    @Override // z1.g0
    public final com.google.protobuf.n b() {
        return this.f4440d;
    }

    @Override // z1.g0
    public final void c() {
        if (this.f4438a.isEmpty()) {
            z3.d.x("Document leak -- detected dangling mutation references when queue is empty.", this.f4439b.c.isEmpty(), new Object[0]);
        }
    }

    @Override // z1.g0
    public final void d(b2.i iVar) {
        boolean z5;
        if (o("removed", iVar.f411a) == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("Can only remove the first entry of the mutation queue", z5, new Object[0]);
        this.f4438a.remove(0);
        r1.g gVar = this.f4439b;
        for (b2.h hVar : iVar.f413d) {
            a2.i iVar2 = hVar.f409a;
            this.f4441e.f4458k.o(iVar2);
            gVar = gVar.h(new d(iVar.f411a, iVar2));
        }
        this.f4439b = gVar;
    }

    @Override // z1.g0
    public final b2.i e(int i5) {
        int n5 = n(i5 + 1);
        if (n5 < 0) {
            n5 = 0;
        }
        ArrayList arrayList = this.f4438a;
        if (arrayList.size() > n5) {
            return (b2.i) arrayList.get(n5);
        }
        return null;
    }

    @Override // z1.g0
    public final int f() {
        if (this.f4438a.isEmpty()) {
            return -1;
        }
        return this.c - 1;
    }

    @Override // z1.g0
    public final void g(com.google.protobuf.n nVar) {
        nVar.getClass();
        this.f4440d = nVar;
    }

    @Override // z1.g0
    public final void h(b2.i iVar, com.google.protobuf.n nVar) {
        boolean z5;
        boolean z6;
        int i5 = iVar.f411a;
        int o5 = o("acknowledged", i5);
        if (o5 == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("Can only acknowledge the first batch in the mutation queue", z5, new Object[0]);
        b2.i iVar2 = (b2.i) this.f4438a.get(o5);
        if (i5 == iVar2.f411a) {
            z6 = true;
        } else {
            z6 = false;
        }
        z3.d.x("Queue ordering failure: expected batch %d, got batch %d", z6, Integer.valueOf(i5), Integer.valueOf(iVar2.f411a));
        nVar.getClass();
        this.f4440d = nVar;
    }

    @Override // z1.g0
    public final List i() {
        return Collections.unmodifiableList(this.f4438a);
    }

    @Override // z1.g0
    public final b2.i j(l1.p pVar, ArrayList arrayList, List list) {
        boolean z5 = true;
        z3.d.x("Mutation batches should not be empty", !list.isEmpty(), new Object[0]);
        int i5 = this.c;
        this.c = i5 + 1;
        ArrayList arrayList2 = this.f4438a;
        int size = arrayList2.size();
        if (size > 0) {
            if (((b2.i) arrayList2.get(size - 1)).f411a >= i5) {
                z5 = false;
            }
            z3.d.x("Mutation batchIds must be monotonically increasing order", z5, new Object[0]);
        }
        b2.i iVar = new b2.i(i5, pVar, arrayList, list);
        arrayList2.add(iVar);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b2.h hVar = (b2.h) it.next();
            this.f4439b = this.f4439b.f(new d(i5, hVar.f409a));
            this.f4442f.f(hVar.f409a.d());
        }
        return iVar;
    }

    @Override // z1.g0
    public final ArrayList k(Set set) {
        List emptyList = Collections.emptyList();
        o.c cVar = e2.s.f1098a;
        r1.g gVar = new r1.g(emptyList, new c(10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            a2.i iVar = (a2.i) it.next();
            r1.f g5 = this.f4439b.g(new d(0, iVar));
            while (g5.hasNext()) {
                d dVar = (d) g5.next();
                if (!iVar.equals(dVar.f4449a)) {
                    break;
                }
                gVar = gVar.f(Integer.valueOf(dVar.f4450b));
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = gVar.iterator();
        while (true) {
            r1.f fVar = (r1.f) it2;
            if (fVar.hasNext()) {
                b2.i l5 = l(((Integer) fVar.next()).intValue());
                if (l5 != null) {
                    arrayList.add(l5);
                }
            } else {
                return arrayList;
            }
        }
    }

    @Override // z1.g0
    public final b2.i l(int i5) {
        boolean z5;
        int n5 = n(i5);
        if (n5 >= 0) {
            ArrayList arrayList = this.f4438a;
            if (n5 < arrayList.size()) {
                b2.i iVar = (b2.i) arrayList.get(n5);
                if (iVar.f411a == i5) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z3.d.x("If found batch must match", z5, new Object[0]);
                return iVar;
            }
            return null;
        }
        return null;
    }

    public final boolean m(a2.i iVar) {
        r1.f g5 = this.f4439b.g(new d(0, iVar));
        if (!g5.hasNext()) {
            return false;
        }
        return ((d) g5.next()).f4449a.equals(iVar);
    }

    public final int n(int i5) {
        ArrayList arrayList = this.f4438a;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return i5 - ((b2.i) arrayList.get(0)).f411a;
    }

    public final int o(String str, int i5) {
        int n5 = n(i5);
        z3.d.x("Batches must exist to be %s", n5 >= 0 && n5 < this.f4438a.size(), str);
        return n5;
    }
}
