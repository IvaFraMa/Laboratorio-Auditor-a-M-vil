package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a  reason: collision with root package name */
    public String f2692a;

    /* renamed from: b  reason: collision with root package name */
    public Double f2693b;
    public a1 c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f0.class != obj.getClass()) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return this.f2692a.equals(f0Var.f2692a) && this.f2693b.equals(f0Var.f2693b) && Objects.equals(this.c, f0Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.f2692a, this.f2693b, this.c);
    }
}
