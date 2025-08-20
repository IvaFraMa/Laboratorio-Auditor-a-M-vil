package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class a1 {

    /* renamed from: a  reason: collision with root package name */
    public Double f2646a;

    /* renamed from: b  reason: collision with root package name */
    public Double f2647b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a1.class != obj.getClass()) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return this.f2646a.equals(a1Var.f2646a) && this.f2647b.equals(a1Var.f2647b);
    }

    public final int hashCode() {
        return Objects.hash(this.f2646a, this.f2647b);
    }
}
