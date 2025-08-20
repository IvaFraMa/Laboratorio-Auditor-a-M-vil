package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class s0 {

    /* renamed from: a  reason: collision with root package name */
    public Boolean f2846a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s0.class != obj.getClass()) {
            return false;
        }
        return this.f2846a.equals(((s0) obj).f2846a);
    }

    public final int hashCode() {
        return Objects.hash(this.f2846a);
    }
}
