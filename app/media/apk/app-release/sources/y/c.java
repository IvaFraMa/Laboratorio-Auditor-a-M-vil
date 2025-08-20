package y;

import android.os.Parcel;
import android.util.SparseIntArray;
import g.l;
/* loaded from: classes.dex */
public final class c extends b {

    /* renamed from: d  reason: collision with root package name */
    public final SparseIntArray f4240d;

    /* renamed from: e  reason: collision with root package name */
    public final Parcel f4241e;

    /* renamed from: f  reason: collision with root package name */
    public final int f4242f;

    /* renamed from: g  reason: collision with root package name */
    public final int f4243g;

    /* renamed from: h  reason: collision with root package name */
    public final String f4244h;

    /* renamed from: i  reason: collision with root package name */
    public int f4245i;

    /* renamed from: j  reason: collision with root package name */
    public int f4246j;

    /* renamed from: k  reason: collision with root package name */
    public int f4247k;

    /* JADX WARN: Type inference failed for: r5v0, types: [g.l, g.b] */
    /* JADX WARN: Type inference failed for: r6v0, types: [g.l, g.b] */
    /* JADX WARN: Type inference failed for: r7v0, types: [g.l, g.b] */
    public c(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new l(), new l(), new l());
    }

    @Override // y.b
    public final c a() {
        Parcel parcel = this.f4241e;
        int dataPosition = parcel.dataPosition();
        int i5 = this.f4246j;
        if (i5 == this.f4242f) {
            i5 = this.f4243g;
        }
        return new c(parcel, dataPosition, i5, a2.l.o(new StringBuilder(), this.f4244h, "  "), this.f4238a, this.f4239b, this.c);
    }

    @Override // y.b
    public final boolean e(int i5) {
        while (this.f4246j < this.f4243g) {
            int i6 = this.f4247k;
            if (i6 == i5) {
                return true;
            }
            if (String.valueOf(i6).compareTo(String.valueOf(i5)) > 0) {
                return false;
            }
            int i7 = this.f4246j;
            Parcel parcel = this.f4241e;
            parcel.setDataPosition(i7);
            int readInt = parcel.readInt();
            this.f4247k = parcel.readInt();
            this.f4246j += readInt;
        }
        return this.f4247k == i5;
    }

    @Override // y.b
    public final void h(int i5) {
        int i6 = this.f4245i;
        SparseIntArray sparseIntArray = this.f4240d;
        Parcel parcel = this.f4241e;
        if (i6 >= 0) {
            int i7 = sparseIntArray.get(i6);
            int dataPosition = parcel.dataPosition();
            parcel.setDataPosition(i7);
            parcel.writeInt(dataPosition - i7);
            parcel.setDataPosition(dataPosition);
        }
        this.f4245i = i5;
        sparseIntArray.put(i5, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i5);
    }

    public c(Parcel parcel, int i5, int i6, String str, g.b bVar, g.b bVar2, g.b bVar3) {
        super(bVar, bVar2, bVar3);
        this.f4240d = new SparseIntArray();
        this.f4245i = -1;
        this.f4247k = -1;
        this.f4241e = parcel;
        this.f4242f = i5;
        this.f4243g = i6;
        this.f4246j = i5;
        this.f4244h = str;
    }
}
