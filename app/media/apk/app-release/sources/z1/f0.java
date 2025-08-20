package z1;

import java.util.HashMap;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class f0 implements i1 {
    public int c;

    /* renamed from: f  reason: collision with root package name */
    public final d0 f4469f;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f4465a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final f.e f4466b = new f.e(17);

    /* renamed from: d  reason: collision with root package name */
    public a2.q f4467d = a2.q.f52d;

    /* renamed from: e  reason: collision with root package name */
    public long f4468e = 0;

    public f0(d0 d0Var) {
        this.f4469f = d0Var;
    }

    @Override // z1.i1
    public final void a(j1 j1Var) {
        g(j1Var);
    }

    @Override // z1.i1
    public final void b(r1.g gVar, int i5) {
        f.e eVar = this.f4466b;
        eVar.getClass();
        Iterator it = gVar.iterator();
        while (true) {
            r1.f fVar = (r1.f) it;
            if (!fVar.hasNext()) {
                break;
            }
            d dVar = new d(i5, (a2.i) fVar.next());
            eVar.f1222b = ((r1.g) eVar.f1222b).h(dVar);
            eVar.c = ((r1.g) eVar.c).h(dVar);
        }
        l0 l0Var = this.f4469f.f4458k;
        Iterator it2 = gVar.iterator();
        while (true) {
            r1.f fVar2 = (r1.f) it2;
            if (fVar2.hasNext()) {
                l0Var.l((a2.i) fVar2.next());
            } else {
                return;
            }
        }
    }

    @Override // z1.i1
    public final r1.g c(int i5) {
        return this.f4466b.D(i5);
    }

    @Override // z1.i1
    public final a2.q d() {
        return this.f4467d;
    }

    @Override // z1.i1
    public final void e(r1.g gVar, int i5) {
        f.e eVar = this.f4466b;
        eVar.getClass();
        Iterator it = gVar.iterator();
        while (true) {
            r1.f fVar = (r1.f) it;
            if (!fVar.hasNext()) {
                break;
            }
            d dVar = new d(i5, (a2.i) fVar.next());
            eVar.f1222b = ((r1.g) eVar.f1222b).f(dVar);
            eVar.c = ((r1.g) eVar.c).f(dVar);
        }
        l0 l0Var = this.f4469f.f4458k;
        Iterator it2 = gVar.iterator();
        while (true) {
            r1.f fVar2 = (r1.f) it2;
            if (fVar2.hasNext()) {
                l0Var.v((a2.i) fVar2.next());
            } else {
                return;
            }
        }
    }

    @Override // z1.i1
    public final void f(a2.q qVar) {
        this.f4467d = qVar;
    }

    @Override // z1.i1
    public final void g(j1 j1Var) {
        this.f4465a.put(j1Var.f4493a, j1Var);
        int i5 = this.c;
        int i6 = j1Var.f4494b;
        if (i6 > i5) {
            this.c = i6;
        }
        long j5 = this.f4468e;
        long j6 = j1Var.c;
        if (j6 > j5) {
            this.f4468e = j6;
        }
    }

    @Override // z1.i1
    public final void h(int i5) {
        this.f4466b.E(i5);
    }

    @Override // z1.i1
    public final j1 i(x1.o0 o0Var) {
        return (j1) this.f4465a.get(o0Var);
    }

    @Override // z1.i1
    public final int j() {
        return this.c;
    }
}
