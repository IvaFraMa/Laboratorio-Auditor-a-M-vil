package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class u0 {

    /* renamed from: a  reason: collision with root package name */
    public Double f2865a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u0.class != obj.getClass()) {
            return false;
        }
        return this.f2865a.equals(((u0) obj).f2865a);
    }

    public final int hashCode() {
        return Objects.hash(this.f2865a);
    }
}
