package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class v0 {

    /* renamed from: a  reason: collision with root package name */
    public w0 f2876a;

    /* renamed from: b  reason: collision with root package name */
    public d0 f2877b;
    public Double c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v0.class != obj.getClass()) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return this.f2876a.equals(v0Var.f2876a) && Objects.equals(this.f2877b, v0Var.f2877b) && Objects.equals(this.c, v0Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.f2876a, this.f2877b, this.c);
    }
}
