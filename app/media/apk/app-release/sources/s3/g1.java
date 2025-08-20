package s3;

import java.util.ArrayList;
import java.util.Objects;
/* loaded from: classes.dex */
public final class g1 {

    /* renamed from: a  reason: collision with root package name */
    public Double f2715a;

    /* renamed from: b  reason: collision with root package name */
    public Double f2716b;

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(this.f2715a);
        arrayList.add(this.f2716b);
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g1.class != obj.getClass()) {
            return false;
        }
        g1 g1Var = (g1) obj;
        return this.f2715a.equals(g1Var.f2715a) && this.f2716b.equals(g1Var.f2716b);
    }

    public final int hashCode() {
        return Objects.hash(this.f2715a, this.f2716b);
    }
}
