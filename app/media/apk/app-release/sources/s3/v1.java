package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class v1 {

    /* renamed from: a  reason: collision with root package name */
    public Boolean f2878a;

    /* renamed from: b  reason: collision with root package name */
    public Boolean f2879b;
    public Double c;

    /* renamed from: d  reason: collision with root package name */
    public Double f2880d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v1.class != obj.getClass()) {
            return false;
        }
        v1 v1Var = (v1) obj;
        return this.f2878a.equals(v1Var.f2878a) && this.f2879b.equals(v1Var.f2879b) && this.c.equals(v1Var.c) && this.f2880d.equals(v1Var.f2880d);
    }

    public final int hashCode() {
        return Objects.hash(this.f2878a, this.f2879b, this.c, this.f2880d);
    }
}
