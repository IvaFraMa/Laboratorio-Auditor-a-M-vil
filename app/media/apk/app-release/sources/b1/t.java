package b1;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class t extends p0.a {
    public static final Parcelable.Creator<t> CREATOR = new y.a(29);
    public final List c;

    /* renamed from: d  reason: collision with root package name */
    public float f379d;

    /* renamed from: e  reason: collision with root package name */
    public int f380e;

    /* renamed from: f  reason: collision with root package name */
    public float f381f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f382g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f383h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f384i;

    /* renamed from: j  reason: collision with root package name */
    public d f385j;

    /* renamed from: k  reason: collision with root package name */
    public d f386k;

    /* renamed from: l  reason: collision with root package name */
    public int f387l;

    /* renamed from: m  reason: collision with root package name */
    public List f388m;

    /* renamed from: n  reason: collision with root package name */
    public final List f389n;

    public t() {
        this.f379d = 10.0f;
        this.f380e = -16777216;
        this.f381f = 0.0f;
        this.f382g = true;
        this.f383h = false;
        this.f384i = false;
        this.f385j = new c(0);
        this.f386k = new c(0);
        this.f387l = 0;
        this.f388m = null;
        this.f389n = new ArrayList();
        this.c = new ArrayList();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int f02 = t0.a.f0(parcel, 20293);
        t0.a.c0(parcel, 2, this.c);
        float f6 = this.f379d;
        t0.a.i0(parcel, 3, 4);
        parcel.writeFloat(f6);
        int i6 = this.f380e;
        t0.a.i0(parcel, 4, 4);
        parcel.writeInt(i6);
        float f7 = this.f381f;
        t0.a.i0(parcel, 5, 4);
        parcel.writeFloat(f7);
        boolean z5 = this.f382g;
        t0.a.i0(parcel, 6, 4);
        parcel.writeInt(z5 ? 1 : 0);
        boolean z6 = this.f383h;
        t0.a.i0(parcel, 7, 4);
        parcel.writeInt(z6 ? 1 : 0);
        boolean z7 = this.f384i;
        t0.a.i0(parcel, 8, 4);
        parcel.writeInt(z7 ? 1 : 0);
        t0.a.Z(parcel, 9, this.f385j.a(), i5);
        t0.a.Z(parcel, 10, this.f386k.a(), i5);
        int i7 = this.f387l;
        t0.a.i0(parcel, 11, 4);
        parcel.writeInt(i7);
        t0.a.c0(parcel, 12, this.f388m);
        List<w> list = this.f389n;
        ArrayList arrayList = new ArrayList(list.size());
        for (w wVar : list) {
            v vVar = wVar.c;
            float f8 = vVar.c;
            Pair pair = new Pair(Integer.valueOf(vVar.f390d), Integer.valueOf(vVar.f391e));
            arrayList.add(new w(new v(this.f379d, ((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), this.f382g, vVar.f393g), wVar.f394d));
        }
        t0.a.c0(parcel, 13, arrayList);
        t0.a.h0(parcel, f02);
    }

    public t(ArrayList arrayList, float f6, int i5, float f7, boolean z5, boolean z6, boolean z7, d dVar, d dVar2, int i6, ArrayList arrayList2, ArrayList arrayList3) {
        this.f379d = 10.0f;
        this.f380e = -16777216;
        this.f381f = 0.0f;
        this.f382g = true;
        this.f383h = false;
        this.f384i = false;
        this.f385j = new c(0);
        this.f386k = new c(0);
        this.f387l = 0;
        this.f388m = null;
        this.f389n = new ArrayList();
        this.c = arrayList;
        this.f379d = f6;
        this.f380e = i5;
        this.f381f = f7;
        this.f382g = z5;
        this.f383h = z6;
        this.f384i = z7;
        if (dVar != null) {
            this.f385j = dVar;
        }
        if (dVar2 != null) {
            this.f386k = dVar2;
        }
        this.f387l = i6;
        this.f388m = arrayList2;
        if (arrayList3 != null) {
            this.f389n = arrayList3;
        }
    }
}
