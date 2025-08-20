package v3;
/* loaded from: classes.dex */
public abstract class d0 extends b1 {
    @Override // v3.b1
    public a1 a() {
        return d().a();
    }

    public abstract b1 d();

    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.b(d(), "delegate");
        return C.toString();
    }
}
