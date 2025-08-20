package n0;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    public final a f2093a;

    /* renamed from: b  reason: collision with root package name */
    public final l0.c f2094b;

    public /* synthetic */ r(a aVar, l0.c cVar) {
        this.f2093a = aVar;
        this.f2094b = cVar;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof r)) {
            r rVar = (r) obj;
            if (x4.x.m(this.f2093a, rVar.f2093a) && x4.x.m(this.f2094b, rVar.f2094b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2093a, this.f2094b});
    }

    public final String toString() {
        f.e eVar = new f.e(this);
        eVar.l(this.f2093a, "key");
        eVar.l(this.f2094b, "feature");
        return eVar.toString();
    }
}
