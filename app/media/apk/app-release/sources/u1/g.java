package u1;
/* loaded from: classes.dex */
public final class g implements Comparable {
    public final com.google.protobuf.n c;

    public g(com.google.protobuf.n nVar) {
        this.c = nVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return e2.s.c(this.c, ((g) obj).c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            if (this.c.equals(((g) obj).c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "Blob { bytes=" + e2.s.j(this.c) + " }";
    }
}
