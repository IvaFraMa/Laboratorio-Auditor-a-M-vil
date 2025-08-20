package o0;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class i extends p0.a {
    public static final Parcelable.Creator<i> CREATOR = new y.a(5);
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2253d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2254e;

    /* renamed from: f  reason: collision with root package name */
    public final long f2255f;

    /* renamed from: g  reason: collision with root package name */
    public final long f2256g;

    /* renamed from: h  reason: collision with root package name */
    public final String f2257h;

    /* renamed from: i  reason: collision with root package name */
    public final String f2258i;

    /* renamed from: j  reason: collision with root package name */
    public final int f2259j;

    /* renamed from: k  reason: collision with root package name */
    public final int f2260k;

    public i(int i5, int i6, int i7, long j5, long j6, String str, String str2, int i8, int i9) {
        this.c = i5;
        this.f2253d = i6;
        this.f2254e = i7;
        this.f2255f = j5;
        this.f2256g = j6;
        this.f2257h = str;
        this.f2258i = str2;
        this.f2259j = i8;
        this.f2260k = i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.i0(parcel, 1, 4);
        parcel.writeInt(this.c);
        t0.a.i0(parcel, 2, 4);
        parcel.writeInt(this.f2253d);
        t0.a.i0(parcel, 3, 4);
        parcel.writeInt(this.f2254e);
        t0.a.i0(parcel, 4, 8);
        parcel.writeLong(this.f2255f);
        t0.a.i0(parcel, 5, 8);
        parcel.writeLong(this.f2256g);
        t0.a.a0(parcel, 6, this.f2257h);
        t0.a.a0(parcel, 7, this.f2258i);
        t0.a.i0(parcel, 8, 4);
        parcel.writeInt(this.f2259j);
        t0.a.i0(parcel, 9, 4);
        parcel.writeInt(this.f2260k);
        t0.a.h0(parcel, f02);
    }
}
