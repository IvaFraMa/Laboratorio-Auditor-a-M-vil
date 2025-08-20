package u1;
/* loaded from: classes.dex */
public final class a1 implements v0 {

    /* renamed from: a  reason: collision with root package name */
    public final long f3001a;

    public a1(long j5) {
        this.f3001a = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && a1.class == obj.getClass() && this.f3001a == ((a1) obj).f3001a;
    }

    public final int hashCode() {
        long j5 = this.f3001a;
        return (int) (j5 ^ (j5 >>> 32));
    }

    public final String toString() {
        return "PersistentCacheSettings{sizeBytes=" + this.f3001a + '}';
    }
}
