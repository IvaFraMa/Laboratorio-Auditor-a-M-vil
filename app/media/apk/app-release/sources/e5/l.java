package e5;
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f1206a;

    /* renamed from: b  reason: collision with root package name */
    public int f1207b;
    public int c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1208d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f1209e;

    /* renamed from: f  reason: collision with root package name */
    public l f1210f;

    /* renamed from: g  reason: collision with root package name */
    public l f1211g;

    public l() {
        this.f1206a = new byte[8192];
        this.f1209e = true;
        this.f1208d = false;
    }

    public final l a() {
        l lVar = this.f1210f;
        if (lVar == this) {
            lVar = null;
        }
        l lVar2 = this.f1211g;
        h4.i.d(lVar2);
        lVar2.f1210f = this.f1210f;
        l lVar3 = this.f1210f;
        h4.i.d(lVar3);
        lVar3.f1211g = this.f1211g;
        this.f1210f = null;
        this.f1211g = null;
        return lVar;
    }

    public final void b(l lVar) {
        lVar.f1211g = this;
        lVar.f1210f = this.f1210f;
        l lVar2 = this.f1210f;
        h4.i.d(lVar2);
        lVar2.f1211g = lVar;
        this.f1210f = lVar;
    }

    public final l c() {
        this.f1208d = true;
        return new l(this.f1206a, this.f1207b, this.c, true);
    }

    public final void d(l lVar, int i5) {
        if (lVar.f1209e) {
            int i6 = lVar.c;
            int i7 = i6 + i5;
            byte[] bArr = lVar.f1206a;
            if (i7 > 8192) {
                if (!lVar.f1208d) {
                    int i8 = lVar.f1207b;
                    if (i7 - i8 <= 8192) {
                        h4.h.Z(0, i8, i6, bArr, bArr);
                        lVar.c -= lVar.f1207b;
                        lVar.f1207b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            int i9 = lVar.c;
            int i10 = this.f1207b;
            h4.h.Z(i9, i10, i10 + i5, this.f1206a, bArr);
            lVar.c += i5;
            this.f1207b += i5;
            return;
        }
        throw new IllegalStateException("only owner can write".toString());
    }

    public l(byte[] bArr, int i5, int i6, boolean z5) {
        h4.i.g(bArr, "data");
        this.f1206a = bArr;
        this.f1207b = i5;
        this.c = i6;
        this.f1208d = z5;
        this.f1209e = false;
    }
}
