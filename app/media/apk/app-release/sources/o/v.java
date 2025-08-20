package o;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
/* loaded from: classes.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    public final u f2191a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            int i5 = t.f2188l;
        } else {
            int i6 = u.f2189b;
        }
    }

    public v() {
        this.f2191a = new u(this);
    }

    public static v a(WindowInsets windowInsets, View view) {
        v j5;
        windowInsets.getClass();
        v vVar = new v(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            int i5 = i.f2168a;
            if (Build.VERSION.SDK_INT >= 23) {
                j5 = h.a(view);
            } else {
                j5 = g.j(view);
            }
            u uVar = vVar.f2191a;
            uVar.k(j5);
            uVar.d(view.getRootView());
        }
        return vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        return Objects.equals(this.f2191a, ((v) obj).f2191a);
    }

    public final int hashCode() {
        u uVar = this.f2191a;
        if (uVar == null) {
            return 0;
        }
        return uVar.hashCode();
    }

    public v(WindowInsets windowInsets) {
        int i5 = Build.VERSION.SDK_INT;
        this.f2191a = i5 >= 30 ? new t(this, windowInsets) : i5 >= 29 ? new s(this, windowInsets) : i5 >= 28 ? new r(this, windowInsets) : new q(this, windowInsets);
    }
}
