package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class q1 {

    /* renamed from: a  reason: collision with root package name */
    public Long f2830a;

    /* renamed from: b  reason: collision with root package name */
    public Long f2831b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q1.class != obj.getClass()) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return this.f2830a.equals(q1Var.f2830a) && this.f2831b.equals(q1Var.f2831b);
    }

    public final int hashCode() {
        return Objects.hash(this.f2830a, this.f2831b);
    }
}
