package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class z0 {

    /* renamed from: a  reason: collision with root package name */
    public String f2907a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z0.class != obj.getClass()) {
            return false;
        }
        return this.f2907a.equals(((z0) obj).f2907a);
    }

    public final int hashCode() {
        return Objects.hash(this.f2907a);
    }
}
