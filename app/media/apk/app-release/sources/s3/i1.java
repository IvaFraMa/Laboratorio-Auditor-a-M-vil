package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class i1 {

    /* renamed from: a  reason: collision with root package name */
    public g1 f2756a;

    /* renamed from: b  reason: collision with root package name */
    public g1 f2757b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i1.class != obj.getClass()) {
            return false;
        }
        i1 i1Var = (i1) obj;
        return this.f2756a.equals(i1Var.f2756a) && this.f2757b.equals(i1Var.f2757b);
    }

    public final int hashCode() {
        return Objects.hash(this.f2756a, this.f2757b);
    }
}
