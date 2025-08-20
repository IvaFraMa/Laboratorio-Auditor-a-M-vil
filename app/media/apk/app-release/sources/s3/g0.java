package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: a  reason: collision with root package name */
    public String f2711a;

    /* renamed from: b  reason: collision with root package name */
    public j1 f2712b;
    public Double c;

    /* renamed from: d  reason: collision with root package name */
    public Double f2713d;

    /* renamed from: e  reason: collision with root package name */
    public Double f2714e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g0.class != obj.getClass()) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f2711a.equals(g0Var.f2711a) && this.f2712b.equals(g0Var.f2712b) && this.c.equals(g0Var.c) && Objects.equals(this.f2713d, g0Var.f2713d) && Objects.equals(this.f2714e, g0Var.f2714e);
    }

    public final int hashCode() {
        return Objects.hash(this.f2711a, this.f2712b, this.c, this.f2713d, this.f2714e);
    }
}
