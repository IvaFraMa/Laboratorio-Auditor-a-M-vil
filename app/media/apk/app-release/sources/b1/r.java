package b1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class r extends p0.a {
    public static final Parcelable.Creator<r> CREATOR = new y.a(28);
    public final List c;

    /* renamed from: d  reason: collision with root package name */
    public final List f368d;

    /* renamed from: e  reason: collision with root package name */
    public float f369e;

    /* renamed from: f  reason: collision with root package name */
    public int f370f;

    /* renamed from: g  reason: collision with root package name */
    public int f371g;

    /* renamed from: h  reason: collision with root package name */
    public float f372h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f373i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f374j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f375k;

    /* renamed from: l  reason: collision with root package name */
    public final int f376l;

    /* renamed from: m  reason: collision with root package name */
    public final List f377m;

    public r() {
        this.f369e = 10.0f;
        this.f370f = -16777216;
        this.f371g = 0;
        this.f372h = 0.0f;
        this.f373i = true;
        this.f374j = false;
        this.f375k = false;
        this.f376l = 0;
        this.f377m = null;
        this.c = new ArrayList();
        this.f368d = new ArrayList();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.c0(parcel, 2, this.c);
        List list = this.f368d;
        if (list != null) {
            int f03 = t0.a.f0(parcel, 3);
            parcel.writeList(list);
            t0.a.h0(parcel, f03);
        }
        float f6 = this.f369e;
        t0.a.i0(parcel, 4, 4);
        parcel.writeFloat(f6);
        int i6 = this.f370f;
        t0.a.i0(parcel, 5, 4);
        parcel.writeInt(i6);
        int i7 = this.f371g;
        t0.a.i0(parcel, 6, 4);
        parcel.writeInt(i7);
        float f7 = this.f372h;
        t0.a.i0(parcel, 7, 4);
        parcel.writeFloat(f7);
        boolean z5 = this.f373i;
        t0.a.i0(parcel, 8, 4);
        parcel.writeInt(z5 ? 1 : 0);
        boolean z6 = this.f374j;
        t0.a.i0(parcel, 9, 4);
        parcel.writeInt(z6 ? 1 : 0);
        boolean z7 = this.f375k;
        t0.a.i0(parcel, 10, 4);
        parcel.writeInt(z7 ? 1 : 0);
        t0.a.i0(parcel, 11, 4);
        parcel.writeInt(this.f376l);
        t0.a.c0(parcel, 12, this.f377m);
        t0.a.h0(parcel, f02);
    }

    public r(ArrayList arrayList, ArrayList arrayList2, float f6, int i5, int i6, float f7, boolean z5, boolean z6, boolean z7, int i7, ArrayList arrayList3) {
        this.c = arrayList;
        this.f368d = arrayList2;
        this.f369e = f6;
        this.f370f = i5;
        this.f371g = i6;
        this.f372h = f7;
        this.f373i = z5;
        this.f374j = z6;
        this.f375k = z7;
        this.f376l = i7;
        this.f377m = arrayList3;
    }
}
