package b2;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final int f403a;

    /* renamed from: b  reason: collision with root package name */
    public final h f404b;

    public d(int i5, h hVar) {
        this.f403a = i5;
        this.f404b = hVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f403a == dVar.f403a && this.f404b.equals(dVar.f404b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f403a ^ 1000003) * 1000003) ^ this.f404b.hashCode();
    }

    public final String toString() {
        return "Overlay{largestBatchId=" + this.f403a + ", mutation=" + this.f404b + "}";
    }
}
