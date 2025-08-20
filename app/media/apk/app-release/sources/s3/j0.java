package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class j0 {

    /* renamed from: a  reason: collision with root package name */
    public Double f2762a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j0.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f2762a, ((j0) obj).f2762a);
    }

    public final int hashCode() {
        return Objects.hash(this.f2762a);
    }
}
