package o0;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class c0 extends p0.a {
    public static final Parcelable.Creator<c0> CREATOR = new y.a(9);
    public Bundle c;

    /* renamed from: d  reason: collision with root package name */
    public l0.c[] f2199d;

    /* renamed from: e  reason: collision with root package name */
    public int f2200e;

    /* renamed from: f  reason: collision with root package name */
    public f f2201f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        Bundle bundle = this.c;
        if (bundle != null) {
            int f03 = t0.a.f0(parcel, 1);
            parcel.writeBundle(bundle);
            t0.a.h0(parcel, f03);
        }
        t0.a.b0(parcel, 2, this.f2199d, i5);
        t0.a.i0(parcel, 3, 4);
        parcel.writeInt(this.f2200e);
        t0.a.Z(parcel, 4, this.f2201f, i5);
        t0.a.h0(parcel, f02);
    }
}
