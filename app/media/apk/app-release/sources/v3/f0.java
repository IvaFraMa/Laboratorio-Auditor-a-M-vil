package v3;
/* loaded from: classes.dex */
public abstract class f0 extends g {
    @Override // v3.g
    public void a(String str, Throwable th) {
        f().a(str, th);
    }

    @Override // v3.g
    public void b() {
        f().b();
    }

    @Override // v3.g
    public final void c(int i5) {
        f().c(i5);
    }

    @Override // v3.g
    public final void d(Object obj) {
        f().d(obj);
    }

    @Override // v3.g
    public void e(f fVar, j1 j1Var) {
        f().e(fVar, j1Var);
    }

    public abstract g f();

    /* renamed from: g */
    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.b(f(), "delegate");
        return C.toString();
    }
}
