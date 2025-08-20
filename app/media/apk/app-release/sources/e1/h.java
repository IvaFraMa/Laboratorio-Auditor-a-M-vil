package e1;

import android.os.Parcel;
import android.os.Parcelable;
import b1.d0;
import o0.r;
/* loaded from: classes.dex */
public final class h extends p0.a {
    public static final Parcelable.Creator<h> CREATOR = new d0(4);
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final r f1054d;

    public h(int i5, r rVar) {
        this.c = i5;
        this.f1054d = rVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.i0(parcel, 1, 4);
        parcel.writeInt(this.c);
        t0.a.Z(parcel, 2, this.f1054d, i5);
        t0.a.h0(parcel, f02);
    }
}
