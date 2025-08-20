package x3;

import java.util.Collection;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public final class k3 extends v3.g0 {

    /* renamed from: b  reason: collision with root package name */
    public final String f3816b;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ n3 f3817d;

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReference f3815a = new AtomicReference(n3.f3892j0);
    public final g3 c = new g3(this);

    public k3(n3 n3Var, String str) {
        this.f3817d = n3Var;
        m2.d0.j(str, "authority");
        this.f3816b = str;
    }

    @Override // v3.g0
    public final String i() {
        return this.f3816b;
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [v3.g, java.lang.Object] */
    @Override // v3.g0
    public final v3.g o(v3.n1 n1Var, v3.e eVar) {
        AtomicReference atomicReference = this.f3815a;
        Object obj = atomicReference.get();
        v2 v2Var = n3.f3892j0;
        if (obj != v2Var) {
            return t(n1Var, eVar);
        }
        n3 n3Var = this.f3817d;
        n3Var.f3908m.execute(new h3(this, 2));
        if (atomicReference.get() != v2Var) {
            return t(n1Var, eVar);
        }
        if (n3Var.G.get()) {
            return new Object();
        }
        j3 j3Var = new j3(this, v3.x.b(), n1Var, eVar);
        n3Var.f3908m.execute(new y1(this, 22, j3Var));
        return j3Var;
    }

    public final v3.g t(v3.n1 n1Var, v3.e eVar) {
        v3.l0 l0Var = (v3.l0) this.f3815a.get();
        g3 g3Var = this.c;
        if (l0Var == null) {
            return g3Var.o(n1Var, eVar);
        }
        if (l0Var instanceof t3) {
            u3 u3Var = ((t3) l0Var).f4044b;
            u3Var.getClass();
            s3 s3Var = (s3) u3Var.f4065b.get(n1Var.f3234b);
            if (s3Var == null) {
                s3Var = (s3) u3Var.c.get(n1Var.c);
            }
            if (s3Var == null) {
                s3Var = u3Var.f4064a;
            }
            if (s3Var != null) {
                eVar = eVar.c(s3.f4013g, s3Var);
            }
            return g3Var.o(n1Var, eVar);
        }
        return new b3(l0Var, g3Var, this.f3817d.f3903h, n1Var, eVar);
    }

    public final void u(v3.l0 l0Var) {
        Collection<j3> collection;
        AtomicReference atomicReference = this.f3815a;
        v3.l0 l0Var2 = (v3.l0) atomicReference.get();
        atomicReference.set(l0Var);
        if (l0Var2 == n3.f3892j0 && (collection = this.f3817d.B) != null) {
            for (j3 j3Var : collection) {
                j3Var.i();
            }
        }
    }
}
