package a2;
/* loaded from: classes.dex */
public final class f implements Comparable {
    public final String c;

    /* renamed from: d  reason: collision with root package name */
    public final String f35d;

    public f(String str, String str2) {
        this.c = str;
        this.f35d = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        f fVar = (f) obj;
        int compareTo = this.c.compareTo(fVar.c);
        if (compareTo == 0) {
            return this.f35d.compareTo(fVar.f35d);
        }
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        return this.c.equals(fVar.c) && this.f35d.equals(fVar.f35d);
    }

    public final int hashCode() {
        return this.f35d.hashCode() + (this.c.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DatabaseId(");
        sb.append(this.c);
        sb.append(", ");
        return l.o(sb, this.f35d, ")");
    }
}
