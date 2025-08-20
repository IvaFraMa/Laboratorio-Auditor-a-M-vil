package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class r0 {

    /* renamed from: a  reason: collision with root package name */
    public Double f2832a;

    /* renamed from: b  reason: collision with root package name */
    public Double f2833b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r0.class != obj.getClass()) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return this.f2832a.equals(r0Var.f2832a) && this.f2833b.equals(r0Var.f2833b);
    }

    public final int hashCode() {
        return Objects.hash(this.f2832a, this.f2833b);
    }
}
