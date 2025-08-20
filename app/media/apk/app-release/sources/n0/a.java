package n0;

import androidx.lifecycle.l0;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final int f2032a;

    /* renamed from: b  reason: collision with root package name */
    public final l0 f2033b;
    public final m0.a c;

    /* renamed from: d  reason: collision with root package name */
    public final String f2034d;

    public a(l0 l0Var, String str) {
        o0.m mVar = o0.m.f2267b;
        this.f2033b = l0Var;
        this.c = mVar;
        this.f2034d = str;
        this.f2032a = Arrays.hashCode(new Object[]{l0Var, mVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return x4.x.m(this.f2033b, aVar.f2033b) && x4.x.m(this.c, aVar.c) && x4.x.m(this.f2034d, aVar.f2034d);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2032a;
    }
}
