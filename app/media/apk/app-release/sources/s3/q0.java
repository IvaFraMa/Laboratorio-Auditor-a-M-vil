package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class q0 {

    /* renamed from: a  reason: collision with root package name */
    public g1 f2828a;

    /* renamed from: b  reason: collision with root package name */
    public Double f2829b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q0.class != obj.getClass()) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return this.f2828a.equals(q0Var.f2828a) && this.f2829b.equals(q0Var.f2829b);
    }

    public final int hashCode() {
        return Objects.hash(this.f2828a, this.f2829b);
    }
}
