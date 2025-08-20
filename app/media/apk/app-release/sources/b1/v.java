package b1;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class v extends p0.a {
    public static final Parcelable.Creator<v> CREATOR = new y.a(15);
    public final float c;

    /* renamed from: d  reason: collision with root package name */
    public final int f390d;

    /* renamed from: e  reason: collision with root package name */
    public final int f391e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f392f;

    /* renamed from: g  reason: collision with root package name */
    public final u f393g;

    public v(float f6, int i5, int i6, boolean z5, u uVar) {
        this.c = f6;
        this.f390d = i5;
        this.f391e = i6;
        this.f392f = z5;
        this.f393g = uVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.i0(parcel, 2, 4);
        parcel.writeFloat(this.c);
        t0.a.i0(parcel, 3, 4);
        parcel.writeInt(this.f390d);
        t0.a.i0(parcel, 4, 4);
        parcel.writeInt(this.f391e);
        t0.a.i0(parcel, 5, 4);
        parcel.writeInt(this.f392f ? 1 : 0);
        t0.a.Z(parcel, 6, this.f393g, i5);
        t0.a.h0(parcel, f02);
    }
}
