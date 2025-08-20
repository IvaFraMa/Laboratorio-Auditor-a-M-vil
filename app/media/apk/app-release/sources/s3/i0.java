package s3;

import java.util.Arrays;
import java.util.Objects;
/* loaded from: classes.dex */
public final class i0 {

    /* renamed from: a  reason: collision with root package name */
    public byte[] f2752a;

    /* renamed from: b  reason: collision with root package name */
    public j1 f2753b;
    public Double c;

    /* renamed from: d  reason: collision with root package name */
    public Double f2754d;

    /* renamed from: e  reason: collision with root package name */
    public Double f2755e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i0.class != obj.getClass()) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return Arrays.equals(this.f2752a, i0Var.f2752a) && this.f2753b.equals(i0Var.f2753b) && this.c.equals(i0Var.c) && Objects.equals(this.f2754d, i0Var.f2754d) && Objects.equals(this.f2755e, i0Var.f2755e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f2752a) + (Objects.hash(this.f2753b, this.c, this.f2754d, this.f2755e) * 31);
    }
}
