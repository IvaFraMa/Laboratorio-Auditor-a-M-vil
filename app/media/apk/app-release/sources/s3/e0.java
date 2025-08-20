package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: a  reason: collision with root package name */
    public String f2677a;

    /* renamed from: b  reason: collision with root package name */
    public String f2678b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e0.class != obj.getClass()) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f2677a.equals(e0Var.f2677a) && Objects.equals(this.f2678b, e0Var.f2678b);
    }

    public final int hashCode() {
        return Objects.hash(this.f2677a, this.f2678b);
    }
}
