package t3;

import java.util.Map;
import java.util.Objects;
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public Boolean f2942a;

    /* renamed from: b  reason: collision with root package name */
    public Boolean f2943b;
    public Map c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        return this.f2942a.equals(fVar.f2942a) && this.f2943b.equals(fVar.f2943b) && this.c.equals(fVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.f2942a, this.f2943b, this.c);
    }
}
