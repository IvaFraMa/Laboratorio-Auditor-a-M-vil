package b1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.List;
/* loaded from: classes.dex */
public final class f extends p0.a {
    public static final Parcelable.Creator<f> CREATOR = new y.a(21);
    public LatLng c;

    /* renamed from: d  reason: collision with root package name */
    public double f321d;

    /* renamed from: e  reason: collision with root package name */
    public float f322e;

    /* renamed from: f  reason: collision with root package name */
    public int f323f;

    /* renamed from: g  reason: collision with root package name */
    public int f324g;

    /* renamed from: h  reason: collision with root package name */
    public float f325h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f326i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f327j;

    /* renamed from: k  reason: collision with root package name */
    public List f328k;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.Z(parcel, 2, this.c, i5);
        double d6 = this.f321d;
        t0.a.i0(parcel, 3, 8);
        parcel.writeDouble(d6);
        float f6 = this.f322e;
        t0.a.i0(parcel, 4, 4);
        parcel.writeFloat(f6);
        int i6 = this.f323f;
        t0.a.i0(parcel, 5, 4);
        parcel.writeInt(i6);
        int i7 = this.f324g;
        t0.a.i0(parcel, 6, 4);
        parcel.writeInt(i7);
        float f7 = this.f325h;
        t0.a.i0(parcel, 7, 4);
        parcel.writeFloat(f7);
        boolean z5 = this.f326i;
        t0.a.i0(parcel, 8, 4);
        parcel.writeInt(z5 ? 1 : 0);
        boolean z6 = this.f327j;
        t0.a.i0(parcel, 9, 4);
        parcel.writeInt(z6 ? 1 : 0);
        t0.a.c0(parcel, 10, this.f328k);
        t0.a.h0(parcel, f02);
    }
}
