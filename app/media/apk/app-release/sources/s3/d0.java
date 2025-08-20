package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: a  reason: collision with root package name */
    public Object f2674a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d0.class != obj.getClass()) {
            return false;
        }
        return this.f2674a.equals(((d0) obj).f2674a);
    }

    public final int hashCode() {
        return Objects.hash(this.f2674a);
    }
}
