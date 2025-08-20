package d0;
/* loaded from: classes.dex */
public final class g implements e {

    /* renamed from: a  reason: collision with root package name */
    public final a0.b f841a;

    /* renamed from: b  reason: collision with root package name */
    public final f f842b;
    public final d c;

    public g(a0.b bVar, f fVar, d dVar) {
        this.f841a = bVar;
        this.f842b = fVar;
        this.c = dVar;
        if (bVar.b() == 0 && bVar.a() == 0) {
            throw new IllegalArgumentException("Bounds must be non zero".toString());
        }
        if (bVar.f2a != 0 && bVar.f3b != 0) {
            throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (h4.i.b(g.class, obj != null ? obj.getClass() : null)) {
            h4.i.e(obj, "null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
            g gVar = (g) obj;
            return h4.i.b(this.f841a, gVar.f841a) && h4.i.b(this.f842b, gVar.f842b) && h4.i.b(this.c, gVar.c);
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f842b.hashCode();
        return this.c.hashCode() + ((hashCode + (this.f841a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return g.class.getSimpleName() + " { " + this.f841a + ", type=" + this.f842b + ", state=" + this.c + " }";
    }
}
