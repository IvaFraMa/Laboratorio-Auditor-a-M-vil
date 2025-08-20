package d0;

import android.graphics.Rect;
import o.v;
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    public final a0.b f858a;

    /* renamed from: b  reason: collision with root package name */
    public final v f859b;

    public p(a0.b bVar, v vVar) {
        h4.i.g(vVar, "_windowInsetsCompat");
        this.f858a = bVar;
        this.f859b = vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (h4.i.b(p.class, obj != null ? obj.getClass() : null)) {
            h4.i.e(obj, "null cannot be cast to non-null type androidx.window.layout.WindowMetrics");
            p pVar = (p) obj;
            return h4.i.b(this.f858a, pVar.f858a) && h4.i.b(this.f859b, pVar.f859b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f859b.hashCode() + (this.f858a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics( bounds=" + this.f858a + ", windowInsetsCompat=" + this.f859b + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p(Rect rect, v vVar) {
        this(new a0.b(rect), vVar);
        h4.i.g(vVar, "insets");
    }
}
