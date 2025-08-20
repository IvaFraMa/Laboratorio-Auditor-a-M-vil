package b1;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class w extends p0.a {
    public static final Parcelable.Creator<w> CREATOR = new y.a(16);
    public final v c;

    /* renamed from: d  reason: collision with root package name */
    public final double f394d;

    public w(v vVar, double d6) {
        if (d6 <= 0.0d) {
            throw new IllegalArgumentException("A style must be applied to some segments on a polyline.");
        }
        this.c = vVar;
        this.f394d = d6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.Z(parcel, 2, this.c, i5);
        t0.a.i0(parcel, 3, 8);
        parcel.writeDouble(this.f394d);
        t0.a.h0(parcel, f02);
    }
}
