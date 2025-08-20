package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class n0 {

    /* renamed from: a  reason: collision with root package name */
    public k0 f2801a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n0.class != obj.getClass()) {
            return false;
        }
        return this.f2801a.equals(((n0) obj).f2801a);
    }

    public final int hashCode() {
        return Objects.hash(this.f2801a);
    }
}
