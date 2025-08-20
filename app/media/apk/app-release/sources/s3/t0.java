package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class t0 {

    /* renamed from: a  reason: collision with root package name */
    public Double f2860a;

    /* renamed from: b  reason: collision with root package name */
    public a1 f2861b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t0.class != obj.getClass()) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.f2860a.equals(t0Var.f2860a) && Objects.equals(this.f2861b, t0Var.f2861b);
    }

    public final int hashCode() {
        return Objects.hash(this.f2860a, this.f2861b);
    }
}
