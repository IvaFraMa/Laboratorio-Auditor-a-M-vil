package o0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
/* loaded from: classes.dex */
public final class l extends p0.a {
    public static final Parcelable.Creator<l> CREATOR = new y.a(4);
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public List f2266d;

    public l(int i5, List list) {
        this.c = i5;
        this.f2266d = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.i0(parcel, 1, 4);
        parcel.writeInt(this.c);
        t0.a.c0(parcel, 2, this.f2266d);
        t0.a.h0(parcel, f02);
    }
}
