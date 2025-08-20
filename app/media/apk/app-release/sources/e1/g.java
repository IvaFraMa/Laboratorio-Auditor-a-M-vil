package e1;

import android.os.Parcel;
import android.os.Parcelable;
import b1.d0;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class g extends p0.a {
    public static final Parcelable.Creator<g> CREATOR = new d0(3);
    public final List c;

    /* renamed from: d  reason: collision with root package name */
    public final String f1053d;

    public g(String str, ArrayList arrayList) {
        this.c = arrayList;
        this.f1053d = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        List<String> list = this.c;
        if (list != null) {
            int f03 = t0.a.f0(parcel, 1);
            parcel.writeStringList(list);
            t0.a.h0(parcel, f03);
        }
        t0.a.a0(parcel, 2, this.f1053d);
        t0.a.h0(parcel, f02);
    }
}
