package o0;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class s extends p0.a {
    public static final Parcelable.Creator<s> CREATOR = new y.a(7);
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final IBinder f2278d;

    /* renamed from: e  reason: collision with root package name */
    public final l0.a f2279e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f2280f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f2281g;

    public s(int i5, IBinder iBinder, l0.a aVar, boolean z5, boolean z6) {
        this.c = i5;
        this.f2278d = iBinder;
        this.f2279e = aVar;
        this.f2280f = z5;
        this.f2281g = z6;
    }

    public final boolean equals(Object obj) {
        Object aVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        if (this.f2279e.equals(sVar.f2279e)) {
            Object obj2 = null;
            IBinder iBinder = this.f2278d;
            if (iBinder == null) {
                aVar = null;
            } else {
                int i5 = a.f2194b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                if (queryLocalInterface instanceof h) {
                    aVar = (h) queryLocalInterface;
                } else {
                    aVar = new w0.a(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                }
            }
            IBinder iBinder2 = sVar.f2278d;
            if (iBinder2 != null) {
                int i6 = a.f2194b;
                IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                if (queryLocalInterface2 instanceof h) {
                    obj2 = (h) queryLocalInterface2;
                } else {
                    obj2 = new w0.a(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                }
            }
            if (x4.x.m(aVar, obj2)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.i0(parcel, 1, 4);
        parcel.writeInt(this.c);
        t0.a.X(parcel, 2, this.f2278d);
        t0.a.Z(parcel, 3, this.f2279e, i5);
        t0.a.i0(parcel, 4, 4);
        parcel.writeInt(this.f2280f ? 1 : 0);
        t0.a.i0(parcel, 5, 4);
        parcel.writeInt(this.f2281g ? 1 : 0);
        t0.a.h0(parcel, f02);
    }
}
