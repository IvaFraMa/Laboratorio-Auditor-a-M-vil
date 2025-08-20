package w1;

import q.c0;
import x1.o0;
/* loaded from: classes.dex */
public final class h implements c {

    /* renamed from: a  reason: collision with root package name */
    public final o0 f3366a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3367b;

    public h(o0 o0Var, int i5) {
        this.f3366a = o0Var;
        this.f3367b = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        return this.f3366a.equals(hVar.f3366a) && this.f3367b == hVar.f3367b;
    }

    public final int hashCode() {
        return c0.d(this.f3367b) + (this.f3366a.hashCode() * 31);
    }
}
