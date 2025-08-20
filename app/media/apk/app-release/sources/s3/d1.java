package s3;

import java.util.Map;
import java.util.Objects;
/* loaded from: classes.dex */
public final class d1 {

    /* renamed from: a  reason: collision with root package name */
    public Map f2675a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d1.class != obj.getClass()) {
            return false;
        }
        return this.f2675a.equals(((d1) obj).f2675a);
    }

    public final int hashCode() {
        return Objects.hash(this.f2675a);
    }
}
