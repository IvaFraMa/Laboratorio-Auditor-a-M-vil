package p2;

import com.google.android.gms.maps.model.LatLng;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import s3.s;
/* loaded from: classes.dex */
public final class b implements v2.a, o2.a {

    /* renamed from: a  reason: collision with root package name */
    public final o2.b f2423a;

    /* renamed from: b  reason: collision with root package name */
    public final u2.a f2424b;
    public final LatLng c;

    /* renamed from: d  reason: collision with root package name */
    public final Set f2425d;

    public b(s sVar) {
        this.f2423a = sVar;
        LatLng latLng = sVar.f2843a.c;
        this.c = latLng;
        double sin = Math.sin(Math.toRadians(latLng.c));
        this.f2424b = new u2.a(((latLng.f629d / 360.0d) + 0.5d) * 1.0d, (((Math.log((sin + 1.0d) / (1.0d - sin)) * 0.5d) / (-6.283185307179586d)) + 0.5d) * 1.0d);
        this.f2425d = Collections.singleton(sVar);
    }

    @Override // v2.a
    public final u2.a a() {
        return this.f2424b;
    }

    @Override // o2.a
    public final Collection b() {
        return this.f2425d;
    }

    @Override // o2.a
    public final int c() {
        return 1;
    }

    @Override // o2.a
    public final LatLng d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).f2423a.equals(this.f2423a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2423a.hashCode();
    }
}
