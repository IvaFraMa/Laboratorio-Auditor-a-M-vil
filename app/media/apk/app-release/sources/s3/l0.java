package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class l0 {

    /* renamed from: a  reason: collision with root package name */
    public i1 f2786a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l0.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f2786a, ((l0) obj).f2786a);
    }

    public final int hashCode() {
        return Objects.hash(this.f2786a);
    }
}
