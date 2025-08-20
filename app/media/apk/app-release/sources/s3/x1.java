package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class x1 {

    /* renamed from: a  reason: collision with root package name */
    public Double f2898a;

    /* renamed from: b  reason: collision with root package name */
    public Double f2899b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x1.class != obj.getClass()) {
            return false;
        }
        x1 x1Var = (x1) obj;
        return Objects.equals(this.f2898a, x1Var.f2898a) && Objects.equals(this.f2899b, x1Var.f2899b);
    }

    public final int hashCode() {
        return Objects.hash(this.f2898a, this.f2899b);
    }
}
