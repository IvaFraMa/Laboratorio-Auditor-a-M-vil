package u1;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class n1 {

    /* renamed from: a  reason: collision with root package name */
    public final double[] f3074a;

    public n1(double[] dArr) {
        this.f3074a = (double[]) dArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n1.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f3074a, ((n1) obj).f3074a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f3074a);
    }
}
