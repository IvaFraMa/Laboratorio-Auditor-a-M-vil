package b2;

import java.util.HashSet;
import java.util.Set;
/* loaded from: classes.dex */
public final class f {

    /* renamed from: b  reason: collision with root package name */
    public static final f f405b = new f(new HashSet());

    /* renamed from: a  reason: collision with root package name */
    public final Set f406a;

    public f(Set set) {
        this.f406a = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        return this.f406a.equals(((f) obj).f406a);
    }

    public final int hashCode() {
        return this.f406a.hashCode();
    }

    public final String toString() {
        return "FieldMask{mask=" + this.f406a.toString() + "}";
    }
}
