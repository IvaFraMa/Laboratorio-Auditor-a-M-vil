package b1;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class x extends p0.a {
    public static final Parcelable.Creator<x> CREATOR = new y.a(17);
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final int f395d;

    /* renamed from: e  reason: collision with root package name */
    public final byte[] f396e;

    public x(byte[] bArr, int i5, int i6) {
        this.c = i5;
        this.f395d = i6;
        this.f396e = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.i0(parcel, 2, 4);
        parcel.writeInt(this.c);
        t0.a.i0(parcel, 3, 4);
        parcel.writeInt(this.f395d);
        byte[] bArr = this.f396e;
        if (bArr != null) {
            int f03 = t0.a.f0(parcel, 4);
            parcel.writeByteArray(bArr);
            t0.a.h0(parcel, f03);
        }
        t0.a.h0(parcel, f02);
    }
}
