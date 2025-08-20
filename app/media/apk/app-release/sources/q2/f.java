package q2;

import b1.n;
import com.google.android.gms.maps.model.LatLng;
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final n f2558a;

    /* renamed from: b  reason: collision with root package name */
    public LatLng f2559b;

    public f(n nVar) {
        this.f2558a = nVar;
        this.f2559b = nVar.b();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f2558a.equals(((f) obj).f2558a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2558a.hashCode();
    }
}
