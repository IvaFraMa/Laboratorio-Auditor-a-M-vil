package b1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class b0 extends p0.a {
    public static final Parcelable.Creator<b0> CREATOR = new y.a(19);
    public final LatLng c;

    /* renamed from: d  reason: collision with root package name */
    public final LatLng f312d;

    /* renamed from: e  reason: collision with root package name */
    public final LatLng f313e;

    /* renamed from: f  reason: collision with root package name */
    public final LatLng f314f;

    /* renamed from: g  reason: collision with root package name */
    public final LatLngBounds f315g;

    public b0(LatLng latLng, LatLng latLng2, LatLng latLng3, LatLng latLng4, LatLngBounds latLngBounds) {
        this.c = latLng;
        this.f312d = latLng2;
        this.f313e = latLng3;
        this.f314f = latLng4;
        this.f315g = latLngBounds;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b0) {
            b0 b0Var = (b0) obj;
            return this.c.equals(b0Var.c) && this.f312d.equals(b0Var.f312d) && this.f313e.equals(b0Var.f313e) && this.f314f.equals(b0Var.f314f) && this.f315g.equals(b0Var.f315g);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.c, this.f312d, this.f313e, this.f314f, this.f315g});
    }

    public final String toString() {
        f.e eVar = new f.e(this);
        eVar.l(this.c, "nearLeft");
        eVar.l(this.f312d, "nearRight");
        eVar.l(this.f313e, "farLeft");
        eVar.l(this.f314f, "farRight");
        eVar.l(this.f315g, "latLngBounds");
        return eVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.Z(parcel, 2, this.c, i5);
        t0.a.Z(parcel, 3, this.f312d, i5);
        t0.a.Z(parcel, 4, this.f313e, i5);
        t0.a.Z(parcel, 5, this.f314f, i5);
        t0.a.Z(parcel, 6, this.f315g, i5);
        t0.a.h0(parcel, f02);
    }
}
