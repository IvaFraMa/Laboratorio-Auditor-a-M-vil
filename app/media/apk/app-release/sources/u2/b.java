package u2;

import com.google.android.gms.maps.model.LatLng;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final double f3108a;

    public b(double d6) {
        this.f3108a = d6;
    }

    public final LatLng a(a aVar) {
        double d6 = aVar.f3106a;
        double d7 = this.f3108a;
        return new LatLng(90.0d - Math.toDegrees(Math.atan(Math.exp(((-(0.5d - (aVar.f3107b / d7))) * 2.0d) * 3.141592653589793d)) * 2.0d), ((d6 / d7) - 0.5d) * 360.0d);
    }

    public final a b(LatLng latLng) {
        double sin = Math.sin(Math.toRadians(latLng.c));
        double d6 = this.f3108a;
        return new a(((latLng.f629d / 360.0d) + 0.5d) * d6, (((Math.log((sin + 1.0d) / (1.0d - sin)) * 0.5d) / (-6.283185307179586d)) + 0.5d) * d6);
    }
}
