package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class e1 {

    /* renamed from: a  reason: collision with root package name */
    public String f2679a;

    /* renamed from: b  reason: collision with root package name */
    public String f2680b;
    public a1 c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e1.class != obj.getClass()) {
            return false;
        }
        e1 e1Var = (e1) obj;
        return Objects.equals(this.f2679a, e1Var.f2679a) && Objects.equals(this.f2680b, e1Var.f2680b) && this.c.equals(e1Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.f2679a, this.f2680b, this.c);
    }
}
