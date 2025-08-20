package x4;
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    public final Object f4202a;

    /* renamed from: b  reason: collision with root package name */
    public final p4.l f4203b;

    public n(Object obj, p4.l lVar) {
        this.f4202a = obj;
        this.f4203b = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            return h4.i.b(this.f4202a, nVar.f4202a) && h4.i.b(this.f4203b, nVar.f4203b);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f4202a;
        return this.f4203b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "CompletedWithCancellation(result=" + this.f4202a + ", onCancellation=" + this.f4203b + ')';
    }
}
