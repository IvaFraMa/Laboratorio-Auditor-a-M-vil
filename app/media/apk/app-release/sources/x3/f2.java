package x3;

import java.io.InputStream;
/* loaded from: classes.dex */
public final class f2 implements i0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i0 f3707a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g2 f3708b;

    public f2(g2 g2Var, i0 i0Var) {
        this.f3708b = g2Var;
        this.f3707a = i0Var;
    }

    @Override // x3.g6
    public final void a(int i5) {
        this.f3707a.a(i5);
    }

    @Override // x3.i0
    public final void b(int i5) {
        this.f3707a.b(i5);
    }

    @Override // x3.g6
    public final void c(v3.o oVar) {
        this.f3707a.c(oVar);
    }

    @Override // x3.i0
    public final void d(int i5) {
        this.f3707a.d(i5);
    }

    @Override // x3.g6
    public final boolean e() {
        return this.f3707a.e();
    }

    @Override // x3.i0
    public final void f(v3.y1 y1Var) {
        this.f3707a.f(y1Var);
    }

    @Override // x3.g6
    public final void flush() {
        this.f3707a.flush();
    }

    @Override // x3.g6
    public final void g(InputStream inputStream) {
        this.f3707a.g(inputStream);
    }

    @Override // x3.i0
    public final void h(String str) {
        this.f3707a.h(str);
    }

    @Override // x3.i0
    public final void i(v3.a0 a0Var) {
        this.f3707a.i(a0Var);
    }

    @Override // x3.i0
    public final void j(v3.y yVar) {
        this.f3707a.j(yVar);
    }

    @Override // x3.i0
    public final void k(k0 k0Var) {
        z zVar = this.f3708b.f3720b;
        zVar.f4137b.a();
        ((r4) zVar.f4136a).a();
        this.f3707a.k(new e2(this, k0Var));
    }

    @Override // x3.g6
    public final void l() {
        this.f3707a.l();
    }

    @Override // x3.i0
    public final void m() {
        this.f3707a.m();
    }

    @Override // x3.i0
    public final void n(w wVar) {
        this.f3707a.n(wVar);
    }

    @Override // x3.i0
    public final void o(boolean z5) {
        this.f3707a.o(z5);
    }

    /* renamed from: p */
    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.b(this.f3707a, "delegate");
        return C.toString();
    }
}
