package b1;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    public double f345a;

    /* renamed from: b  reason: collision with root package name */
    public double f346b;
    public double c;

    /* renamed from: d  reason: collision with root package name */
    public double f347d;

    public final LatLngBounds a() {
        t0.a.l("no included points", !Double.isNaN(this.c));
        return new LatLngBounds(new LatLng(this.f345a, this.c), new LatLng(this.f346b, this.f347d));
    }

    public final void b(LatLng latLng) {
        if (latLng != null) {
            double d6 = this.f345a;
            double d7 = latLng.c;
            this.f345a = Math.min(d6, d7);
            this.f346b = Math.max(this.f346b, d7);
            boolean isNaN = Double.isNaN(this.c);
            double d8 = latLng.f629d;
            if (isNaN) {
                this.c = d8;
            } else {
                double d9 = this.c;
                double d10 = this.f347d;
                if (d9 <= d10) {
                    if (d9 <= d8 && d8 <= d10) {
                        return;
                    }
                } else if (d9 <= d8 || d8 <= d10) {
                    return;
                }
                if (((d9 - d8) + 360.0d) % 360.0d < ((d8 - d10) + 360.0d) % 360.0d) {
                    this.c = d8;
                    return;
                }
            }
            this.f347d = d8;
            return;
        }
        throw new NullPointerException("point must not be null");
    }
}
