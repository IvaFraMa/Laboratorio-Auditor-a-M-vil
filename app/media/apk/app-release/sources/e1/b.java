package e1;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import b1.d0;
/* loaded from: classes.dex */
public final class b extends p0.a {
    public static final Parcelable.Creator<b> CREATOR = new d0(2);
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1051d;

    /* renamed from: e  reason: collision with root package name */
    public final Intent f1052e;

    public b(int i5, int i6, Intent intent) {
        this.c = i5;
        this.f1051d = i6;
        this.f1052e = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.i0(parcel, 1, 4);
        parcel.writeInt(this.c);
        t0.a.i0(parcel, 2, 4);
        parcel.writeInt(this.f1051d);
        t0.a.Z(parcel, 3, this.f1052e, i5);
        t0.a.h0(parcel, f02);
    }
}
