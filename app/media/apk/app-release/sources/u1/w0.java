package u1;
/* loaded from: classes.dex */
public final class w0 implements v0 {

    /* renamed from: a  reason: collision with root package name */
    public x0 f3100a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w0.class != obj.getClass()) {
            return false;
        }
        return this.f3100a.equals(((w0) obj).f3100a);
    }

    public final int hashCode() {
        return this.f3100a.hashCode();
    }

    public final String toString() {
        return "MemoryCacheSettings{gcSettings=" + this.f3100a + "}";
    }
}
