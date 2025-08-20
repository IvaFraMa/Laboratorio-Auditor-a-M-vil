package x1;
/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f3426a;

    /* renamed from: b  reason: collision with root package name */
    public final a2.m f3427b;

    public g0(int i5, a2.m mVar) {
        this.f3426a = i5;
        this.f3427b = mVar;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f3426a == g0Var.f3426a && this.f3427b.equals(g0Var.f3427b);
    }

    public final int hashCode() {
        return this.f3427b.hashCode() + ((q.c0.d(this.f3426a) + 899) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3426a == 1 ? "" : "-");
        sb.append(this.f3427b.c());
        return sb.toString();
    }
}
