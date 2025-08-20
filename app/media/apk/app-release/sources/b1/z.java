package b1;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class z extends p0.a {
    public static final Parcelable.Creator<z> CREATOR = new y.a(18);
    public y0.o c;

    /* renamed from: e  reason: collision with root package name */
    public float f399e;

    /* renamed from: d  reason: collision with root package name */
    public boolean f398d = true;

    /* renamed from: f  reason: collision with root package name */
    public boolean f400f = true;

    /* renamed from: g  reason: collision with root package name */
    public float f401g = 0.0f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        IBinder asBinder;
        int f02 = t0.a.f0(parcel, 20293);
        y0.o oVar = this.c;
        if (oVar == null) {
            asBinder = null;
        } else {
            asBinder = oVar.asBinder();
        }
        t0.a.X(parcel, 2, asBinder);
        boolean z5 = this.f398d;
        t0.a.i0(parcel, 3, 4);
        parcel.writeInt(z5 ? 1 : 0);
        float f6 = this.f399e;
        t0.a.i0(parcel, 4, 4);
        parcel.writeFloat(f6);
        boolean z6 = this.f400f;
        t0.a.i0(parcel, 5, 4);
        parcel.writeInt(z6 ? 1 : 0);
        float f7 = this.f401g;
        t0.a.i0(parcel, 6, 4);
        parcel.writeFloat(f7);
        t0.a.h0(parcel, f02);
    }
}
