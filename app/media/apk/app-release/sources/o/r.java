package o;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;
/* loaded from: classes.dex */
public class r extends q {
    public r(v vVar, WindowInsets windowInsets) {
        super(vVar, windowInsets);
    }

    @Override // o.u
    public v a() {
        WindowInsets consumeDisplayCutout;
        consumeDisplayCutout = this.c.consumeDisplayCutout();
        return v.a(consumeDisplayCutout, null);
    }

    @Override // o.u
    public a e() {
        DisplayCutout displayCutout;
        displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new a(displayCutout);
    }

    @Override // o.p, o.u
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            return Objects.equals(this.c, rVar.c) && Objects.equals(this.f2186e, rVar.f2186e);
        }
        return false;
    }

    @Override // o.u
    public int hashCode() {
        return this.c.hashCode();
    }
}
