package l0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class c extends p0.a {
    public static final Parcelable.Creator<c> CREATOR = new y.a(13);
    public final String c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1889d;

    /* renamed from: e  reason: collision with root package name */
    public final long f1890e;

    public c() {
        this.c = "CLIENT_TELEMETRY";
        this.f1890e = 1L;
        this.f1889d = -1;
    }

    public final long a() {
        long j5 = this.f1890e;
        return j5 == -1 ? this.f1889d : j5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            String str = this.c;
            if (((str != null && str.equals(cVar.c)) || (str == null && cVar.c == null)) && a() == cVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.c, Long.valueOf(a())});
    }

    public final String toString() {
        f.e eVar = new f.e(this);
        eVar.l(this.c, "name");
        eVar.l(Long.valueOf(a()), "version");
        return eVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.a0(parcel, 1, this.c);
        t0.a.i0(parcel, 2, 4);
        parcel.writeInt(this.f1889d);
        long a6 = a();
        t0.a.i0(parcel, 3, 8);
        parcel.writeLong(a6);
        t0.a.h0(parcel, f02);
    }

    public c(long j5, String str, int i5) {
        this.c = str;
        this.f1889d = i5;
        this.f1890e = j5;
    }
}
