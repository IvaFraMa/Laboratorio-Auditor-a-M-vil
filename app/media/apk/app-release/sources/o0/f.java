package o0;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class f extends p0.a {
    public static final Parcelable.Creator<f> CREATOR = new y.a(10);
    public final k c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f2222d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f2223e;

    /* renamed from: f  reason: collision with root package name */
    public final int[] f2224f;

    /* renamed from: g  reason: collision with root package name */
    public final int f2225g;

    /* renamed from: h  reason: collision with root package name */
    public final int[] f2226h;

    public f(k kVar, boolean z5, boolean z6, int[] iArr, int i5, int[] iArr2) {
        this.c = kVar;
        this.f2222d = z5;
        this.f2223e = z6;
        this.f2224f = iArr;
        this.f2225g = i5;
        this.f2226h = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.Z(parcel, 1, this.c, i5);
        t0.a.i0(parcel, 2, 4);
        parcel.writeInt(this.f2222d ? 1 : 0);
        t0.a.i0(parcel, 3, 4);
        parcel.writeInt(this.f2223e ? 1 : 0);
        int[] iArr = this.f2224f;
        if (iArr != null) {
            int f03 = t0.a.f0(parcel, 4);
            parcel.writeIntArray(iArr);
            t0.a.h0(parcel, f03);
        }
        t0.a.i0(parcel, 5, 4);
        parcel.writeInt(this.f2225g);
        int[] iArr2 = this.f2226h;
        if (iArr2 != null) {
            int f04 = t0.a.f0(parcel, 6);
            parcel.writeIntArray(iArr2);
            t0.a.h0(parcel, f04);
        }
        t0.a.h0(parcel, f02);
    }
}
