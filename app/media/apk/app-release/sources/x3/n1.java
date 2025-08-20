package x3;

import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public abstract class n1 extends v3.a1 {

    /* renamed from: a  reason: collision with root package name */
    public final v3.a1 f3885a;

    public n1(n3 n3Var) {
        this.f3885a = n3Var;
    }

    @Override // v3.g0
    public final String i() {
        return this.f3885a.i();
    }

    @Override // v3.g0
    public final v3.g o(v3.n1 n1Var, v3.e eVar) {
        return this.f3885a.o(n1Var, eVar);
    }

    @Override // v3.a1
    public final boolean t(long j5, TimeUnit timeUnit) {
        return this.f3885a.t(j5, timeUnit);
    }

    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.b(this.f3885a, "delegate");
        return C.toString();
    }

    @Override // v3.a1
    public final void u() {
        this.f3885a.u();
    }

    @Override // v3.a1
    public final v3.t v() {
        return this.f3885a.v();
    }

    @Override // v3.a1
    public final void w(v3.t tVar, d2.t tVar2) {
        this.f3885a.w(tVar, tVar2);
    }
}
