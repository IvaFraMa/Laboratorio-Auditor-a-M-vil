package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class o0 {

    /* renamed from: a  reason: collision with root package name */
    public g1 f2814a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o0.class != obj.getClass()) {
            return false;
        }
        return this.f2814a.equals(((o0) obj).f2814a);
    }

    public final int hashCode() {
        return Objects.hash(this.f2814a);
    }
}
