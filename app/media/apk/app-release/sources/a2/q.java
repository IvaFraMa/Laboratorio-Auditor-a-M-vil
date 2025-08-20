package a2;
/* loaded from: classes.dex */
public final class q implements Comparable {

    /* renamed from: d  reason: collision with root package name */
    public static final q f52d = new q(new l1.p(0, 0));
    public final l1.p c;

    public q(l1.p pVar) {
        this.c = pVar;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public final int compareTo(q qVar) {
        return this.c.compareTo(qVar.c);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof q) && compareTo((q) obj) == 0;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SnapshotVersion(seconds=");
        l1.p pVar = this.c;
        sb.append(pVar.c);
        sb.append(", nanos=");
        sb.append(pVar.f1943d);
        sb.append(")");
        return sb.toString();
    }
}
