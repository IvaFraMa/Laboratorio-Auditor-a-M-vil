package o0;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class k extends p0.a {
    public static final Parcelable.Creator<k> CREATOR = new y.a(8);
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f2262d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f2263e;

    /* renamed from: f  reason: collision with root package name */
    public final int f2264f;

    /* renamed from: g  reason: collision with root package name */
    public final int f2265g;

    public k(int i5, boolean z5, boolean z6, int i6, int i7) {
        this.c = i5;
        this.f2262d = z5;
        this.f2263e = z6;
        this.f2264f = i6;
        this.f2265g = i7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.i0(parcel, 1, 4);
        parcel.writeInt(this.c);
        t0.a.i0(parcel, 2, 4);
        parcel.writeInt(this.f2262d ? 1 : 0);
        t0.a.i0(parcel, 3, 4);
        parcel.writeInt(this.f2263e ? 1 : 0);
        t0.a.i0(parcel, 4, 4);
        parcel.writeInt(this.f2264f);
        t0.a.i0(parcel, 5, 4);
        parcel.writeInt(this.f2265g);
        t0.a.h0(parcel, f02);
    }
}
