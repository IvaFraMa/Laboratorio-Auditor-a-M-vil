package p2;

import com.google.android.gms.maps.model.LatLng;
import java.util.Collection;
import java.util.LinkedHashSet;
/* loaded from: classes.dex */
public final class f implements o2.a {

    /* renamed from: a  reason: collision with root package name */
    public final LatLng f2432a;

    /* renamed from: b  reason: collision with root package name */
    public final LinkedHashSet f2433b = new LinkedHashSet();

    public f(LatLng latLng) {
        this.f2432a = latLng;
    }

    @Override // o2.a
    public final Collection b() {
        return this.f2433b;
    }

    @Override // o2.a
    public final int c() {
        return this.f2433b.size();
    }

    @Override // o2.a
    public final LatLng d() {
        return this.f2432a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            return fVar.f2432a.equals(this.f2432a) && fVar.f2433b.equals(this.f2433b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2433b.hashCode() + this.f2432a.hashCode();
    }

    public final String toString() {
        return "StaticCluster{mCenter=" + this.f2432a + ", mItems.size=" + this.f2433b.size() + '}';
    }
}
