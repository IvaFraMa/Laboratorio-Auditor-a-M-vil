package u1;

import java.util.List;
import java.util.Objects;
/* loaded from: classes.dex */
public final class a0 extends c0 {

    /* renamed from: a  reason: collision with root package name */
    public final List f2999a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3000b;

    public a0(List list, int i5) {
        this.f2999a = list;
        this.f3000b = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a0.class != obj.getClass()) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f3000b == a0Var.f3000b && Objects.equals(this.f2999a, a0Var.f2999a);
    }

    public final int hashCode() {
        List list = this.f2999a;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        int i5 = this.f3000b;
        return hashCode + (i5 != 0 ? q.c0.d(i5) : 0);
    }
}
