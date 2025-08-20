package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class p0 {

    /* renamed from: a  reason: collision with root package name */
    public i1 f2823a;

    /* renamed from: b  reason: collision with root package name */
    public Double f2824b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p0.class != obj.getClass()) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return this.f2823a.equals(p0Var.f2823a) && this.f2824b.equals(p0Var.f2824b);
    }

    public final int hashCode() {
        return Objects.hash(this.f2823a, this.f2824b);
    }
}
