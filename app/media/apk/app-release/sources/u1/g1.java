package u1;

import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public final class g1 implements Iterable {
    public final d1 c;

    /* renamed from: d  reason: collision with root package name */
    public final x1.w0 f3021d;

    /* renamed from: e  reason: collision with root package name */
    public final FirebaseFirestore f3022e;

    /* renamed from: f  reason: collision with root package name */
    public List f3023f;

    /* renamed from: g  reason: collision with root package name */
    public y0 f3024g;

    /* renamed from: h  reason: collision with root package name */
    public final j1 f3025h;

    public g1(d1 d1Var, x1.w0 w0Var, FirebaseFirestore firebaseFirestore) {
        this.c = d1Var;
        w0Var.getClass();
        this.f3021d = w0Var;
        firebaseFirestore.getClass();
        this.f3022e = firebaseFirestore;
        this.f3025h = new j1(!w0Var.f3554f.c.isEmpty(), w0Var.f3553e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g1) {
            g1 g1Var = (g1) obj;
            return this.f3022e.equals(g1Var.f3022e) && this.c.equals(g1Var.c) && this.f3021d.equals(g1Var.f3021d) && this.f3025h.equals(g1Var.f3025h);
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r14v2, types: [u1.e1, u1.q] */
    /* JADX WARN: Type inference failed for: r15v0, types: [u1.e1, u1.q] */
    public final List f() {
        y0 y0Var;
        int i5;
        int i6;
        a2.k kVar;
        int i7;
        boolean z5;
        boolean z6;
        g1 g1Var;
        boolean z7;
        a2.g gVar;
        boolean z8;
        y0 y0Var2 = y0.c;
        boolean equals = y0.f3101d.equals(y0Var2);
        x1.w0 w0Var = this.f3021d;
        if (equals && w0Var.f3556h) {
            throw new IllegalArgumentException("To include metadata changes with your document changes, you must also pass MetadataChanges.INCLUDE to addSnapshotListener().");
        }
        if (this.f3023f != null && this.f3024g == y0Var2) {
            g1Var = this;
        } else {
            ArrayList arrayList = new ArrayList();
            boolean isEmpty = w0Var.c.c.isEmpty();
            FirebaseFirestore firebaseFirestore = this.f3022e;
            boolean z9 = w0Var.f3553e;
            r1.g gVar2 = w0Var.f3554f;
            List<x1.k> list = w0Var.f3552d;
            if (isEmpty) {
                Iterator it = list.iterator();
                a2.g gVar3 = null;
                int i8 = 0;
                while (it.hasNext()) {
                    x1.k kVar2 = (x1.k) it.next();
                    a2.g gVar4 = kVar2.f3458b;
                    a2.n nVar = (a2.n) gVar4;
                    Iterator it2 = it;
                    int i9 = i8;
                    y0 y0Var3 = y0Var2;
                    a2.g gVar5 = gVar3;
                    r1.g gVar6 = gVar2;
                    ?? qVar = new q(firebaseFirestore, nVar.f45b, gVar4, z9, gVar2.c.f(nVar.f45b));
                    if (kVar2.f3457a == x1.j.f3448d) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z3.d.x("Invalid added event for first snapshot", z7, new Object[0]);
                    if (gVar5 != null) {
                        gVar = gVar4;
                        if (w0Var.f3550a.a().compare(gVar5, gVar) >= 0) {
                            z8 = false;
                            z3.d.x("Got added events in wrong order", z8, new Object[0]);
                            i8 = i9 + 1;
                            arrayList.add(new i(qVar, 1, -1, i9));
                            gVar2 = gVar6;
                            gVar3 = gVar;
                            it = it2;
                            y0Var2 = y0Var3;
                        }
                    } else {
                        gVar = gVar4;
                    }
                    z8 = true;
                    z3.d.x("Got added events in wrong order", z8, new Object[0]);
                    i8 = i9 + 1;
                    arrayList.add(new i(qVar, 1, -1, i9));
                    gVar2 = gVar6;
                    gVar3 = gVar;
                    it = it2;
                    y0Var2 = y0Var3;
                }
                y0Var = y0Var2;
            } else {
                y0Var = y0Var2;
                a2.k kVar3 = w0Var.c;
                for (x1.k kVar4 : list) {
                    if (kVar4.f3457a != x1.j.f3450f) {
                        a2.g gVar7 = kVar4.f3458b;
                        a2.n nVar2 = (a2.n) gVar7;
                        ?? qVar2 = new q(firebaseFirestore, nVar2.f45b, gVar7, z9, gVar2.c.f(nVar2.f45b));
                        x1.j jVar = kVar4.f3457a;
                        int ordinal = jVar.ordinal();
                        if (ordinal != 0) {
                            if (ordinal != 1) {
                                if (ordinal != 2 && ordinal != 3) {
                                    throw new IllegalArgumentException("Unknown view change type: " + jVar);
                                }
                                i5 = 2;
                            } else {
                                i5 = 1;
                            }
                        } else {
                            i5 = 3;
                        }
                        if (i5 != 1) {
                            r1.d dVar = kVar3.c;
                            a2.i iVar = ((a2.n) gVar7).f45b;
                            a2.g gVar8 = (a2.g) dVar.g(iVar);
                            if (gVar8 == null) {
                                i6 = -1;
                            } else {
                                i6 = kVar3.f42d.c.k(gVar8);
                            }
                            if (i6 >= 0) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            z3.d.x("Index for document not found", z6, new Object[0]);
                            kVar3 = kVar3.f(iVar);
                        } else {
                            i6 = -1;
                        }
                        if (i5 != 3) {
                            kVar3.getClass();
                            a2.i iVar2 = ((a2.n) gVar7).f45b;
                            a2.k f6 = kVar3.f(iVar2);
                            r1.d l5 = f6.c.l(iVar2, gVar7);
                            r1.g f7 = f6.f42d.f(gVar7);
                            kVar = new a2.k(l5, f7);
                            a2.g gVar9 = (a2.g) l5.g(iVar2);
                            if (gVar9 == null) {
                                i7 = -1;
                            } else {
                                i7 = f7.c.k(gVar9);
                            }
                            if (i7 >= 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            z3.d.x("Index for document not found", z5, new Object[0]);
                        } else {
                            kVar = kVar3;
                            i7 = -1;
                        }
                        arrayList.add(new i(qVar2, i5, i6, i7));
                        kVar3 = kVar;
                    }
                }
            }
            g1Var = this;
            g1Var.f3023f = Collections.unmodifiableList(arrayList);
            g1Var.f3024g = y0Var;
        }
        return g1Var.f3023f;
    }

    public final ArrayList g() {
        x1.w0 w0Var = this.f3021d;
        ArrayList arrayList = new ArrayList(w0Var.f3551b.c.size());
        Iterator it = w0Var.f3551b.f42d.iterator();
        while (true) {
            r1.f fVar = (r1.f) it;
            if (fVar.hasNext()) {
                a2.g gVar = (a2.g) fVar.next();
                a2.n nVar = (a2.n) gVar;
                arrayList.add(new q(this.f3022e, nVar.f45b, gVar, w0Var.f3553e, w0Var.f3554f.c.f(nVar.f45b)));
            } else {
                return arrayList;
            }
        }
    }

    public final int hashCode() {
        int hashCode = this.c.hashCode();
        int hashCode2 = this.f3021d.hashCode();
        return this.f3025h.hashCode() + ((hashCode2 + ((hashCode + (this.f3022e.hashCode() * 31)) * 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new f1(this, (r1.f) this.f3021d.f3551b.f42d.iterator());
    }
}
