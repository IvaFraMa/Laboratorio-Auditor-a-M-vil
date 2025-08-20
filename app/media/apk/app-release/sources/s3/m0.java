package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class m0 {

    /* renamed from: a  reason: collision with root package name */
    public Object f2789a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m0.class != obj.getClass()) {
            return false;
        }
        return this.f2789a.equals(((m0) obj).f2789a);
    }

    public final int hashCode() {
        return Objects.hash(this.f2789a);
    }
}
