package b2;
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final a2.m f407a;

    /* renamed from: b  reason: collision with root package name */
    public final p f408b;

    public g(a2.m mVar, p pVar) {
        this.f407a = mVar;
        this.f408b = pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f407a.equals(gVar.f407a)) {
            return this.f408b.equals(gVar.f408b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f408b.hashCode() + (this.f407a.hashCode() * 31);
    }
}
