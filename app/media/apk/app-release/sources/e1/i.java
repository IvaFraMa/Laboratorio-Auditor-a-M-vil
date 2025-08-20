package e1;

import android.os.Parcel;
import android.os.Parcelable;
import b1.d0;
import o0.s;
/* loaded from: classes.dex */
public final class i extends p0.a {
    public static final Parcelable.Creator<i> CREATOR = new d0(5);
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final l0.a f1055d;

    /* renamed from: e  reason: collision with root package name */
    public final s f1056e;

    public i(int i5, l0.a aVar, s sVar) {
        this.c = i5;
        this.f1055d = aVar;
        this.f1056e = sVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.i0(parcel, 1, 4);
        parcel.writeInt(this.c);
        t0.a.Z(parcel, 2, this.f1055d, i5);
        t0.a.Z(parcel, 3, this.f1056e, i5);
        t0.a.h0(parcel, f02);
    }
}
