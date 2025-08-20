package t3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public Boolean f2937a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        return this.f2937a.equals(((a) obj).f2937a);
    }

    public final int hashCode() {
        return Objects.hash(this.f2937a);
    }
}
