package s3;

import java.util.List;
import java.util.Objects;
/* loaded from: classes.dex */
public final class y0 {

    /* renamed from: a  reason: collision with root package name */
    public String f2902a;

    /* renamed from: b  reason: collision with root package name */
    public g1 f2903b;
    public i1 c;

    /* renamed from: d  reason: collision with root package name */
    public List f2904d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y0.class != obj.getClass()) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return this.f2902a.equals(y0Var.f2902a) && this.f2903b.equals(y0Var.f2903b) && this.c.equals(y0Var.c) && this.f2904d.equals(y0Var.f2904d);
    }

    public final int hashCode() {
        return Objects.hash(this.f2902a, this.f2903b, this.c, this.f2904d);
    }
}
