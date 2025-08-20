package u1;
/* loaded from: classes.dex */
public final class m1 {

    /* renamed from: a  reason: collision with root package name */
    public final int f3065a;

    public m1(int i5) {
        this.f3065a = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && m1.class == obj.getClass() && this.f3065a == ((m1) obj).f3065a;
    }

    public final int hashCode() {
        return this.f3065a;
    }

    public final String toString() {
        return "TransactionOptions{maxAttempts=" + this.f3065a + '}';
    }
}
