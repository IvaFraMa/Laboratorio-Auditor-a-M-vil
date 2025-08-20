package b1;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import java.util.Arrays;
/* loaded from: classes.dex */
public class d extends p0.a {
    public static final Parcelable.Creator<d> CREATOR = new y.a(20);
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final b f317d;

    /* renamed from: e  reason: collision with root package name */
    public final Float f318e;

    public d(int i5, b bVar, Float f6) {
        boolean z5;
        boolean z6 = f6 != null && f6.floatValue() > 0.0f;
        if (i5 == 3) {
            if (bVar == null || !z6) {
                i5 = 3;
                z5 = false;
                t0.a.f(String.format("Invalid Cap: type=%s bitmapDescriptor=%s bitmapRefWidth=%s", Integer.valueOf(i5), bVar, f6), z5);
                this.c = i5;
                this.f317d = bVar;
                this.f318e = f6;
            }
            i5 = 3;
        }
        z5 = true;
        t0.a.f(String.format("Invalid Cap: type=%s bitmapDescriptor=%s bitmapRefWidth=%s", Integer.valueOf(i5), bVar, f6), z5);
        this.c = i5;
        this.f317d = bVar;
        this.f318e = f6;
    }

    public final d a() {
        int i5 = this.c;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        Log.w("d", "Unknown Cap type: " + i5);
                        return this;
                    }
                    b bVar = this.f317d;
                    t0.a.l("bitmapDescriptor must not be null", bVar != null);
                    Float f6 = this.f318e;
                    t0.a.l("bitmapRefWidth must not be null", f6 != null);
                    return new g(bVar, f6.floatValue());
                }
                return new c(1);
            }
            return new c(2);
        }
        return new c(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            return this.c == dVar.c && x4.x.m(this.f317d, dVar.f317d) && x4.x.m(this.f318e, dVar.f318e);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.c), this.f317d, this.f318e});
    }

    public String toString() {
        return "[Cap: type=" + this.c + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        IBinder asBinder;
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.i0(parcel, 2, 4);
        parcel.writeInt(this.c);
        b bVar = this.f317d;
        if (bVar == null) {
            asBinder = null;
        } else {
            asBinder = bVar.f311a.asBinder();
        }
        t0.a.X(parcel, 3, asBinder);
        t0.a.W(parcel, 4, this.f318e);
        t0.a.h0(parcel, f02);
    }
}
