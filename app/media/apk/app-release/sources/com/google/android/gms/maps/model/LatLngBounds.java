package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import f.e;
import java.util.Arrays;
import p0.a;
/* loaded from: classes.dex */
public final class LatLngBounds extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new y.a(23);
    public final LatLng c;

    /* renamed from: d  reason: collision with root package name */
    public final LatLng f630d;

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        if (latLng != null) {
            if (latLng2 != null) {
                double d6 = latLng.c;
                double d7 = latLng2.c;
                Object[] objArr = {Double.valueOf(d6), Double.valueOf(d7)};
                if (d7 >= d6) {
                    this.c = latLng;
                    this.f630d = latLng2;
                    return;
                }
                throw new IllegalArgumentException(String.format("southern latitude exceeds northern latitude (%s > %s)", objArr));
            }
            throw new NullPointerException("northeast must not be null.");
        }
        throw new NullPointerException("southwest must not be null.");
    }

    public final boolean a(LatLng latLng) {
        if (latLng != null) {
            LatLng latLng2 = this.c;
            double d6 = latLng2.c;
            double d7 = latLng.c;
            if (d6 <= d7) {
                LatLng latLng3 = this.f630d;
                if (d7 <= latLng3.c) {
                    double d8 = latLng2.f629d;
                    double d9 = latLng3.f629d;
                    double d10 = latLng.f629d;
                    if (d8 <= d9) {
                        if (d8 <= d10 && d10 <= d9) {
                            return true;
                        }
                        return false;
                    } else if (d8 <= d10 || d10 <= d9) {
                        return true;
                    } else {
                        return false;
                    }
                }
                return false;
            }
            return false;
        }
        throw new NullPointerException("point must not be null.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LatLngBounds) {
            LatLngBounds latLngBounds = (LatLngBounds) obj;
            return this.c.equals(latLngBounds.c) && this.f630d.equals(latLngBounds.f630d);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.c, this.f630d});
    }

    public final String toString() {
        e eVar = new e(this);
        eVar.l(this.c, "southwest");
        eVar.l(this.f630d, "northeast");
        return eVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.Z(parcel, 2, this.c, i5);
        t0.a.Z(parcel, 3, this.f630d, i5);
        t0.a.h0(parcel, f02);
    }
}
