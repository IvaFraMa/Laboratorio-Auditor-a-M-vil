package a2;
/* loaded from: classes.dex */
public final class b implements Comparable {

    /* renamed from: f  reason: collision with root package name */
    public static final b f28f = new b(q.f52d, i.b(), -1);

    /* renamed from: g  reason: collision with root package name */
    public static final z1.c f29g = new z1.c(8);
    public final q c;

    /* renamed from: d  reason: collision with root package name */
    public final i f30d;

    /* renamed from: e  reason: collision with root package name */
    public final int f31e;

    public b(q qVar, i iVar, int i5) {
        if (qVar != null) {
            this.c = qVar;
            if (iVar != null) {
                this.f30d = iVar;
                this.f31e = i5;
                return;
            }
            throw new NullPointerException("Null documentKey");
        }
        throw new NullPointerException("Null readTime");
    }

    public static b b(g gVar) {
        return new b(((n) gVar).f47e, ((n) gVar).f45b, -1);
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public final int compareTo(b bVar) {
        int compareTo = this.c.compareTo(bVar.c);
        if (compareTo == 0) {
            int compareTo2 = this.f30d.compareTo(bVar.f30d);
            if (compareTo2 == 0) {
                return Integer.compare(this.f31e, bVar.f31e);
            }
            return compareTo2;
        }
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.c.equals(bVar.c) && this.f30d.equals(bVar.f30d) && this.f31e == bVar.f31e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.c.c.hashCode() ^ 1000003) * 1000003) ^ this.f30d.c.hashCode()) * 1000003) ^ this.f31e;
    }

    public final String toString() {
        return "IndexOffset{readTime=" + this.c + ", documentKey=" + this.f30d + ", largestBatchId=" + this.f31e + "}";
    }
}
