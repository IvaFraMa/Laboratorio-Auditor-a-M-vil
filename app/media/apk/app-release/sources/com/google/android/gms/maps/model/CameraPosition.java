package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import f.e;
import java.util.Arrays;
import p0.a;
/* loaded from: classes.dex */
public final class CameraPosition extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<CameraPosition> CREATOR = new y.a(14);
    public final LatLng c;

    /* renamed from: d  reason: collision with root package name */
    public final float f626d;

    /* renamed from: e  reason: collision with root package name */
    public final float f627e;

    /* renamed from: f  reason: collision with root package name */
    public final float f628f;

    public CameraPosition(LatLng latLng, float f6, float f7, float f8) {
        boolean z5;
        if (latLng != null) {
            if (f7 >= 0.0f && f7 <= 90.0f) {
                z5 = true;
            } else {
                z5 = false;
            }
            Object[] objArr = {Float.valueOf(f7)};
            if (z5) {
                this.c = latLng;
                this.f626d = f6;
                this.f627e = f7 + 0.0f;
                this.f628f = (((double) f8) <= 0.0d ? (f8 % 360.0f) + 360.0f : f8) % 360.0f;
                return;
            }
            throw new IllegalArgumentException(String.format("Tilt needs to be between 0 and 90 inclusive: %s", objArr));
        }
        throw new NullPointerException("camera target must not be null.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CameraPosition) {
            CameraPosition cameraPosition = (CameraPosition) obj;
            return this.c.equals(cameraPosition.c) && Float.floatToIntBits(this.f626d) == Float.floatToIntBits(cameraPosition.f626d) && Float.floatToIntBits(this.f627e) == Float.floatToIntBits(cameraPosition.f627e) && Float.floatToIntBits(this.f628f) == Float.floatToIntBits(cameraPosition.f628f);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.c, Float.valueOf(this.f626d), Float.valueOf(this.f627e), Float.valueOf(this.f628f)});
    }

    public final String toString() {
        e eVar = new e(this);
        eVar.l(this.c, "target");
        eVar.l(Float.valueOf(this.f626d), "zoom");
        eVar.l(Float.valueOf(this.f627e), "tilt");
        eVar.l(Float.valueOf(this.f628f), "bearing");
        return eVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.Z(parcel, 2, this.c, i5);
        t0.a.i0(parcel, 3, 4);
        parcel.writeFloat(this.f626d);
        t0.a.i0(parcel, 4, 4);
        parcel.writeFloat(this.f627e);
        t0.a.i0(parcel, 5, 4);
        parcel.writeFloat(this.f628f);
        t0.a.h0(parcel, f02);
    }
}
