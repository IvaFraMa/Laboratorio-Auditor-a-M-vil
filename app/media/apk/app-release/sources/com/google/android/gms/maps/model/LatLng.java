package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p0.a;
/* loaded from: classes.dex */
public final class LatLng extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<LatLng> CREATOR = new y.a(24);
    public final double c;

    /* renamed from: d  reason: collision with root package name */
    public final double f629d;

    public LatLng(double d6, double d7) {
        this.f629d = (d7 < -180.0d || d7 >= 180.0d) ? ((((d7 - 180.0d) % 360.0d) + 360.0d) % 360.0d) - 180.0d : d7;
        this.c = Math.max(-90.0d, Math.min(90.0d, d6));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LatLng) {
            LatLng latLng = (LatLng) obj;
            return Double.doubleToLongBits(this.c) == Double.doubleToLongBits(latLng.c) && Double.doubleToLongBits(this.f629d) == Double.doubleToLongBits(latLng.f629d);
        }
        return false;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.c);
        long j5 = doubleToLongBits ^ (doubleToLongBits >>> 32);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f629d);
        return ((((int) j5) + 31) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
    }

    public final String toString() {
        return "lat/lng: (" + this.c + "," + this.f629d + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.i0(parcel, 2, 8);
        parcel.writeDouble(this.c);
        t0.a.i0(parcel, 3, 8);
        parcel.writeDouble(this.f629d);
        t0.a.h0(parcel, f02);
    }
}
