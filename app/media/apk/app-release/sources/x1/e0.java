package x1;
/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: a  reason: collision with root package name */
    public final d0 f3406a;

    /* renamed from: b  reason: collision with root package name */
    public final a2.i f3407b;

    public e0(d0 d0Var, a2.i iVar) {
        this.f3406a = d0Var;
        this.f3407b = iVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        if (!this.f3406a.equals(e0Var.f3406a) || !this.f3407b.equals(e0Var.f3407b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f3407b.c.hashCode() + ((this.f3406a.hashCode() + 2077) * 31);
    }
}
