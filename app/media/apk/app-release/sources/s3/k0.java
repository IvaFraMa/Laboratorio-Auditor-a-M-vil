package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class k0 {

    /* renamed from: a  reason: collision with root package name */
    public Double f2765a;

    /* renamed from: b  reason: collision with root package name */
    public g1 f2766b;
    public Double c;

    /* renamed from: d  reason: collision with root package name */
    public Double f2767d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k0.class != obj.getClass()) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.f2765a.equals(k0Var.f2765a) && this.f2766b.equals(k0Var.f2766b) && this.c.equals(k0Var.c) && this.f2767d.equals(k0Var.f2767d);
    }

    public final int hashCode() {
        return Objects.hash(this.f2765a, this.f2766b, this.c, this.f2767d);
    }
}
