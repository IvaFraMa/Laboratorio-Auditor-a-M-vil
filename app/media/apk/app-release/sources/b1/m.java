package b1;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class m extends p0.a {
    public static final Parcelable.Creator<m> CREATOR = new y.a(25);
    public final String c;

    public m(String str) {
        if (str != null) {
            this.c = str;
            return;
        }
        throw new NullPointerException("json must not be null");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.a0(parcel, 2, this.c);
        t0.a.h0(parcel, f02);
    }
}
