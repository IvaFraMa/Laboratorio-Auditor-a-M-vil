package w1;

import a2.q;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class g implements c {

    /* renamed from: a  reason: collision with root package name */
    public final a2.i f3363a;

    /* renamed from: b  reason: collision with root package name */
    public final q f3364b;
    public final boolean c;

    /* renamed from: d  reason: collision with root package name */
    public final List f3365d;

    public g(a2.i iVar, q qVar, boolean z5, ArrayList arrayList) {
        this.f3363a = iVar;
        this.f3364b = qVar;
        this.c = z5;
        this.f3365d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        if (this.c == gVar.c && this.f3363a.equals(gVar.f3363a) && this.f3364b.equals(gVar.f3364b)) {
            return this.f3365d.equals(gVar.f3365d);
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f3364b.c.hashCode();
        return this.f3365d.hashCode() + ((((hashCode + (this.f3363a.c.hashCode() * 31)) * 31) + (this.c ? 1 : 0)) * 31);
    }
}
