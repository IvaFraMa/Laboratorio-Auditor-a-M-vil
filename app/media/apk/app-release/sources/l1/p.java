package l1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Date;
/* loaded from: classes.dex */
public final class p implements Comparable, Parcelable {
    public static final Parcelable.Creator<p> CREATOR = new Object();
    public final long c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1943d;

    public p(long j5, int i5) {
        o0.j.a(j5, i5);
        this.c = j5;
        this.f1943d = i5;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public final int compareTo(p pVar) {
        int compareTo;
        h4.i.g(pVar, "other");
        p4.l[] lVarArr = {n.f1941j, o.f1942j};
        for (int i5 = 0; i5 < 2; i5++) {
            p4.l lVar = lVarArr[i5];
            Comparable comparable = (Comparable) lVar.h(this);
            Comparable comparable2 = (Comparable) lVar.h(pVar);
            if (comparable == comparable2) {
                compareTo = 0;
            } else if (comparable == null) {
                compareTo = -1;
            } else if (comparable2 == null) {
                compareTo = 1;
            } else {
                compareTo = comparable.compareTo(comparable2);
            }
            if (compareTo != 0) {
                return compareTo;
            }
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return obj == this || ((obj instanceof p) && compareTo((p) obj) == 0);
    }

    public final int hashCode() {
        long j5 = this.c;
        return (((((int) j5) * 1369) + ((int) (j5 >> 32))) * 37) + this.f1943d;
    }

    public final String toString() {
        return "Timestamp(seconds=" + this.c + ", nanoseconds=" + this.f1943d + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        h4.i.g(parcel, "dest");
        parcel.writeLong(this.c);
        parcel.writeInt(this.f1943d);
    }

    public p(Date date) {
        g4.c cVar;
        h4.i.g(date, "date");
        long j5 = 1000;
        long time = date.getTime() / j5;
        int time2 = (int) ((date.getTime() % j5) * 1000000);
        if (time2 < 0) {
            cVar = new g4.c(Long.valueOf(time - 1), Integer.valueOf(time2 + 1000000000));
        } else {
            cVar = new g4.c(Long.valueOf(time), Integer.valueOf(time2));
        }
        long longValue = ((Number) cVar.c).longValue();
        int intValue = ((Number) cVar.f1353d).intValue();
        o0.j.a(longValue, intValue);
        this.c = longValue;
        this.f1943d = intValue;
    }
}
