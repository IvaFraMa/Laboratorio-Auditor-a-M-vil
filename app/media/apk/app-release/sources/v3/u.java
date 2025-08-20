package v3;
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a  reason: collision with root package name */
    public final t f3279a;

    /* renamed from: b  reason: collision with root package name */
    public final y1 f3280b;

    public u(t tVar, y1 y1Var) {
        this.f3279a = tVar;
        m2.d0.j(y1Var, "status is null");
        this.f3280b = y1Var;
    }

    public static u a(t tVar) {
        m2.d0.d("state is TRANSIENT_ERROR. Use forError() instead", tVar != t.f3271e);
        return new u(tVar, y1.f3315e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u) {
            u uVar = (u) obj;
            return this.f3279a.equals(uVar.f3279a) && this.f3280b.equals(uVar.f3280b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3279a.hashCode() ^ this.f3280b.hashCode();
    }

    public final String toString() {
        y1 y1Var = this.f3280b;
        boolean e6 = y1Var.e();
        t tVar = this.f3279a;
        if (e6) {
            return tVar.toString();
        }
        return tVar + "(" + y1Var + ")";
    }
}
