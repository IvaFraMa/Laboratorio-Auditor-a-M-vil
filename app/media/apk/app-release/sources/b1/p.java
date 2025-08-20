package b1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
/* loaded from: classes.dex */
public class p extends p0.a {
    public static final Parcelable.Creator<p> CREATOR = new y.a(27);
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final Float f366d;

    public p(int i5, Float f6) {
        boolean z5 = true;
        if (i5 != 1 && (f6 == null || f6.floatValue() < 0.0f)) {
            z5 = false;
        }
        t0.a.f("Invalid PatternItem: type=" + i5 + " length=" + f6, z5);
        this.c = i5;
        this.f366d = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            return this.c == pVar.c && x4.x.m(this.f366d, pVar.f366d);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.c), this.f366d});
    }

    public String toString() {
        return "[PatternItem: type=" + this.c + " length=" + this.f366d + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.i0(parcel, 2, 4);
        parcel.writeInt(this.c);
        t0.a.W(parcel, 3, this.f366d);
        t0.a.h0(parcel, f02);
    }
}
