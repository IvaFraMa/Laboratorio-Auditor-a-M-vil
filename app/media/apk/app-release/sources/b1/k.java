package b1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
/* loaded from: classes.dex */
public final class k extends p0.a {
    public static final Parcelable.Creator<k> CREATOR = new y.a(22);
    public b c;

    /* renamed from: d  reason: collision with root package name */
    public LatLng f334d;

    /* renamed from: e  reason: collision with root package name */
    public float f335e;

    /* renamed from: f  reason: collision with root package name */
    public float f336f;

    /* renamed from: g  reason: collision with root package name */
    public LatLngBounds f337g;

    /* renamed from: h  reason: collision with root package name */
    public float f338h;

    /* renamed from: i  reason: collision with root package name */
    public float f339i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f340j;

    /* renamed from: k  reason: collision with root package name */
    public float f341k;

    /* renamed from: l  reason: collision with root package name */
    public float f342l;

    /* renamed from: m  reason: collision with root package name */
    public float f343m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f344n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.X(parcel, 2, this.c.f311a.asBinder());
        t0.a.Z(parcel, 3, this.f334d, i5);
        float f6 = this.f335e;
        t0.a.i0(parcel, 4, 4);
        parcel.writeFloat(f6);
        float f7 = this.f336f;
        t0.a.i0(parcel, 5, 4);
        parcel.writeFloat(f7);
        t0.a.Z(parcel, 6, this.f337g, i5);
        float f8 = this.f338h;
        t0.a.i0(parcel, 7, 4);
        parcel.writeFloat(f8);
        float f9 = this.f339i;
        t0.a.i0(parcel, 8, 4);
        parcel.writeFloat(f9);
        boolean z5 = this.f340j;
        t0.a.i0(parcel, 9, 4);
        parcel.writeInt(z5 ? 1 : 0);
        float f10 = this.f341k;
        t0.a.i0(parcel, 10, 4);
        parcel.writeFloat(f10);
        float f11 = this.f342l;
        t0.a.i0(parcel, 11, 4);
        parcel.writeFloat(f11);
        float f12 = this.f343m;
        t0.a.i0(parcel, 12, 4);
        parcel.writeFloat(f12);
        boolean z6 = this.f344n;
        t0.a.i0(parcel, 13, 4);
        parcel.writeInt(z6 ? 1 : 0);
        t0.a.h0(parcel, f02);
    }
}
