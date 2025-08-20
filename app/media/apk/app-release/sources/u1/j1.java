package u1;
/* loaded from: classes.dex */
public final class j1 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3046a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f3047b;

    public j1(boolean z5, boolean z6) {
        this.f3046a = z5;
        this.f3047b = z6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j1) {
            j1 j1Var = (j1) obj;
            return this.f3046a == j1Var.f3046a && this.f3047b == j1Var.f3047b;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f3046a ? 1 : 0) * 31) + (this.f3047b ? 1 : 0);
    }

    public final String toString() {
        return "SnapshotMetadata{hasPendingWrites=" + this.f3046a + ", isFromCache=" + this.f3047b + '}';
    }
}
