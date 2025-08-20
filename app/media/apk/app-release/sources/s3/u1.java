package s3;

import java.util.Arrays;
import java.util.Objects;
/* loaded from: classes.dex */
public final class u1 {

    /* renamed from: a  reason: collision with root package name */
    public Long f2866a;

    /* renamed from: b  reason: collision with root package name */
    public Long f2867b;
    public byte[] c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u1.class != obj.getClass()) {
            return false;
        }
        u1 u1Var = (u1) obj;
        return this.f2866a.equals(u1Var.f2866a) && this.f2867b.equals(u1Var.f2867b) && Arrays.equals(this.c, u1Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + (Objects.hash(this.f2866a, this.f2867b) * 31);
    }
}
