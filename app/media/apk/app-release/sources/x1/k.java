package x1;
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public final j f3457a;

    /* renamed from: b  reason: collision with root package name */
    public final a2.g f3458b;

    public k(j jVar, a2.g gVar) {
        this.f3457a = jVar;
        this.f3458b = gVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            k kVar = (k) obj;
            return this.f3457a.equals(kVar.f3457a) && this.f3458b.equals(kVar.f3458b);
        }
        return false;
    }

    public final int hashCode() {
        a2.g gVar = this.f3458b;
        int hashCode = ((a2.n) gVar).f45b.c.hashCode();
        return ((a2.n) gVar).f48f.hashCode() + ((hashCode + ((this.f3457a.hashCode() + 1891) * 31)) * 31);
    }

    public final String toString() {
        return "DocumentViewChange(" + this.f3458b + "," + this.f3457a + ")";
    }
}
