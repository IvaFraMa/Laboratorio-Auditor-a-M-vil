package s3;

import java.util.Objects;
/* loaded from: classes.dex */
public final class b1 {

    /* renamed from: a  reason: collision with root package name */
    public Double f2652a;

    /* renamed from: b  reason: collision with root package name */
    public Double f2653b;
    public Double c;

    /* renamed from: d  reason: collision with root package name */
    public Double f2654d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b1.class != obj.getClass()) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return this.f2652a.equals(b1Var.f2652a) && this.f2653b.equals(b1Var.f2653b) && this.c.equals(b1Var.c) && this.f2654d.equals(b1Var.f2654d);
    }

    public final int hashCode() {
        return Objects.hash(this.f2652a, this.f2653b, this.c, this.f2654d);
    }
}
