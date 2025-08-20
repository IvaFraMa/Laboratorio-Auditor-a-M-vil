package g4;
/* loaded from: classes.dex */
public final class b implements Comparable {

    /* renamed from: d  reason: collision with root package name */
    public static final b f1352d = new b();
    public final int c;

    /* JADX WARN: Type inference failed for: r0v0, types: [t4.c, t4.a] */
    /* JADX WARN: Type inference failed for: r0v3, types: [t4.c, t4.a] */
    /* JADX WARN: Type inference failed for: r0v5, types: [t4.c, t4.a] */
    public b() {
        if (new t4.a(0, 255, 1).f(1) && new t4.a(0, 255, 1).f(9) && new t4.a(0, 255, 1).f(24)) {
            this.c = 67864;
            return;
        }
        throw new IllegalArgumentException("Version components are out of range: 1.9.24".toString());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        b bVar = (b) obj;
        h4.i.g(bVar, "other");
        return this.c - bVar.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        b bVar = obj instanceof b ? (b) obj : null;
        return bVar != null && this.c == bVar.c;
    }

    public final int hashCode() {
        return this.c;
    }

    public final String toString() {
        return "1.9.24";
    }
}
