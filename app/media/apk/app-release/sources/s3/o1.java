package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class o1 {

    /* renamed from: a  reason: collision with root package name */
    public p1 f2815a;

    /* renamed from: b  reason: collision with root package name */
    public Double f2816b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o1.class != obj.getClass()) {
            return false;
        }
        o1 o1Var = (o1) obj;
        return this.f2815a.equals(o1Var.f2815a) && Objects.equals(this.f2816b, o1Var.f2816b);
    }

    public final int hashCode() {
        return Objects.hash(this.f2815a, this.f2816b);
    }
}
