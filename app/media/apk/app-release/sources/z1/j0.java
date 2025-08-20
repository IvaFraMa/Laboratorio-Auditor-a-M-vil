package z1;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public final class j0 {

    /* renamed from: a  reason: collision with root package name */
    public j f4490a;

    /* renamed from: b  reason: collision with root package name */
    public h f4491b;
    public boolean c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f4492d;

    public static r1.g b(x1.i0 i0Var, r1.d dVar) {
        r1.g gVar = new r1.g(Collections.emptyList(), i0Var.a());
        Iterator it = dVar.iterator();
        while (it.hasNext()) {
            a2.g gVar2 = (a2.g) ((Map.Entry) it.next()).getValue();
            if (i0Var.g(gVar2)) {
                gVar = gVar.f(gVar2);
            }
        }
        return gVar;
    }

    public static boolean c(x1.i0 i0Var, int i5, r1.g gVar, a2.q qVar) {
        boolean z5;
        Object j5;
        if (i0Var.f3444h != -1) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            return false;
        }
        r1.d dVar = gVar.c;
        if (i5 != dVar.size()) {
            return true;
        }
        if (i0Var.f3445i == 1) {
            j5 = dVar.i();
        } else {
            j5 = dVar.j();
        }
        a2.g gVar2 = (a2.g) j5;
        if (gVar2 == null) {
            return false;
        }
        a2.n nVar = (a2.n) gVar2;
        if (!nVar.c() && !q.c0.b(nVar.f49g, 2) && nVar.f46d.c.compareTo(qVar.c) <= 0) {
            return false;
        }
        return true;
    }

    public final r1.d a(r1.g gVar, x1.i0 i0Var, a2.b bVar) {
        r1.d d6 = this.f4490a.d(i0Var, bVar, null);
        Iterator it = gVar.iterator();
        while (true) {
            r1.f fVar = (r1.f) it;
            if (fVar.hasNext()) {
                a2.g gVar2 = (a2.g) fVar.next();
                d6 = d6.l(((a2.n) gVar2).f45b, gVar2);
            } else {
                return d6;
            }
        }
    }

    public final r1.d d(x1.i0 i0Var) {
        boolean z5;
        if (i0Var.h()) {
            return null;
        }
        x1.o0 i5 = i0Var.i();
        int i6 = this.f4491b.i(i5);
        boolean z6 = true;
        if (q.c0.b(i6, 1)) {
            return null;
        }
        if (i0Var.f3444h != -1) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5 || !q.c0.b(i6, 2)) {
            List l5 = this.f4491b.l(i5);
            if (l5 == null) {
                z6 = false;
            }
            z3.d.x("index manager must return results for partial and full indexes.", z6, new Object[0]);
            r1.d b6 = this.f4490a.b(l5);
            a2.b b7 = this.f4491b.b(i5);
            r1.g b8 = b(i0Var, b6);
            if (!c(i0Var, l5.size(), b8, b7.c)) {
                return a(b8, i0Var, b7);
            }
        }
        return d(i0Var.f(-1L));
    }
}
