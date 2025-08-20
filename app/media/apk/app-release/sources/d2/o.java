package d2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import v3.j1;
import v3.y1;
/* loaded from: classes.dex */
public final class o extends v3.f {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f964d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ r f965e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f966f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ Object f967g;

    public /* synthetic */ o(r rVar, Object obj, Object obj2, int i5) {
        this.f964d = i5;
        this.f965e = rVar;
        this.f966f = obj;
        this.f967g = obj2;
    }

    @Override // v3.f
    public final void j(j1 j1Var, y1 y1Var) {
        int i5 = this.f964d;
        Object obj = this.f966f;
        switch (i5) {
            case 0:
                try {
                    b bVar = (b) obj;
                    ((f4.c) bVar.c).a(new q.b(bVar, 20, y1Var));
                    return;
                } catch (Throwable th) {
                    this.f965e.f976a.c(th);
                    return;
                }
            default:
                q.w wVar = (q.w) obj;
                wVar.getClass();
                if (y1Var.e()) {
                    ((f1.i) wVar.c).d(Collections.emptyList());
                    return;
                }
                u1.j0 h5 = e2.s.h(y1Var);
                if (h5.c == u1.i0.f3041n) {
                    r rVar = ((l) wVar.f2503d).c;
                    rVar.f977b.o();
                    rVar.c.o();
                }
                ((f1.i) wVar.c).c(h5);
                return;
        }
    }

    @Override // v3.f
    public final void k(j1 j1Var) {
        switch (this.f964d) {
            case 0:
                try {
                    b bVar = (b) this.f966f;
                    ((f4.c) bVar.c).a(new q.b(bVar, 21, j1Var));
                    return;
                } catch (Throwable th) {
                    this.f965e.f976a.c(th);
                    return;
                }
            default:
                return;
        }
    }

    @Override // v3.f
    public final void l(Object obj) {
        a2.n h5;
        int i5 = this.f964d;
        Object obj2 = this.f967g;
        Object obj3 = this.f966f;
        switch (i5) {
            case 0:
                try {
                    b bVar = (b) obj3;
                    int i6 = bVar.f867b + 1;
                    ((f4.c) bVar.c).a(new u.a(i6, 2, bVar, obj));
                    bVar.f867b = i6;
                    ((v3.g[]) obj2)[0].c(1);
                    return;
                } catch (Throwable th) {
                    this.f965e.f976a.c(th);
                    return;
                }
            default:
                q.w wVar = (q.w) obj3;
                wVar.getClass();
                ((List) wVar.f2501a).add((m2.i) obj);
                if (((List) wVar.f2501a).size() == ((List) wVar.f2502b).size()) {
                    HashMap hashMap = new HashMap();
                    for (m2.i iVar : (List) wVar.f2501a) {
                        x xVar = ((l) wVar.f2503d).f942a;
                        xVar.getClass();
                        if (q.c0.b(iVar.A(), 1)) {
                            z3.d.x("Tried to deserialize a found document from a missing document.", q.c0.b(iVar.A(), 1), new Object[0]);
                            a2.i b6 = xVar.b(iVar.x().A());
                            a2.o e6 = a2.o.e(iVar.x().z());
                            a2.q f6 = x.f(iVar.x().B());
                            z3.d.x("Got a document response with no snapshot version", !f6.equals(a2.q.f52d), new Object[0]);
                            h5 = new a2.n(b6);
                            h5.a(f6, e6);
                        } else if (q.c0.b(iVar.A(), 2)) {
                            z3.d.x("Tried to deserialize a missing document from a found document.", q.c0.b(iVar.A(), 2), new Object[0]);
                            a2.i b7 = xVar.b(iVar.y());
                            a2.q f7 = x.f(iVar.z());
                            z3.d.x("Got a no document response with no snapshot version", !f7.equals(a2.q.f52d), new Object[0]);
                            h5 = a2.n.h(b7, f7);
                        } else {
                            throw new IllegalArgumentException("Unknown result case: ".concat(a2.l.A(iVar.A())));
                        }
                        hashMap.put(h5.f45b, h5);
                    }
                    ArrayList arrayList = new ArrayList();
                    for (a2.i iVar2 : (List) wVar.f2502b) {
                        arrayList.add((a2.n) hashMap.get(iVar2));
                    }
                    ((f1.i) wVar.c).d(arrayList);
                }
                ((v3.g) obj2).c(1);
                return;
        }
    }

    @Override // v3.f
    public final void m() {
    }
}
