package q4;
/* loaded from: classes.dex */
public final class i implements c {

    /* renamed from: a  reason: collision with root package name */
    public final Class f2596a;

    public i(Class cls) {
        h4.i.g(cls, "jClass");
        this.f2596a = cls;
    }

    @Override // q4.c
    public final Class a() {
        return this.f2596a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            if (h4.i.b(this.f2596a, ((i) obj).f2596a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f2596a.hashCode();
    }

    public final String toString() {
        return this.f2596a.toString() + " (Kotlin reflection is not available)";
    }
}
