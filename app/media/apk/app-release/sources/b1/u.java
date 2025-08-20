package b1;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class u extends p0.a {
    public static final Parcelable.Creator<u> CREATOR = new d0(0);
    public final b c;

    public u(IBinder iBinder) {
        this.c = new b(u0.b.b(iBinder));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.X(parcel, 2, this.c.f311a.asBinder());
        t0.a.h0(parcel, f02);
    }
}
