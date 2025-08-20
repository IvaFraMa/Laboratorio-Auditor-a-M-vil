package s3;

import java.util.Arrays;
import java.util.Objects;
/* loaded from: classes.dex */
public final class h0 {

    /* renamed from: a  reason: collision with root package name */
    public byte[] f2719a;

    /* renamed from: b  reason: collision with root package name */
    public a1 f2720b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h0.class != obj.getClass()) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Arrays.equals(this.f2719a, h0Var.f2719a) && Objects.equals(this.f2720b, h0Var.f2720b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f2719a) + (Objects.hash(this.f2720b) * 31);
    }
}
