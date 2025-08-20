package e5;
/* loaded from: classes.dex */
public final class n extends h {

    /* renamed from: g  reason: collision with root package name */
    public final transient byte[][] f1214g;

    /* renamed from: h  reason: collision with root package name */
    public final transient int[] f1215h;

    public n(byte[][] bArr, int[] iArr) {
        super(h.f1198f.c);
        this.f1214g = bArr;
        this.f1215h = iArr;
    }

    @Override // e5.h
    public final String a() {
        throw null;
    }

    @Override // e5.h
    public final int b() {
        return this.f1215h[this.f1214g.length - 1];
    }

    @Override // e5.h
    public final String c() {
        return new h(j()).c();
    }

    @Override // e5.h
    public final byte[] d() {
        return j();
    }

    @Override // e5.h
    public final byte e(int i5) {
        byte[][] bArr = this.f1214g;
        int[] iArr = this.f1215h;
        h4.i.h(iArr[bArr.length - 1], i5, 1L);
        int N = t0.a.N(this, i5);
        return bArr[N][(i5 - (N == 0 ? 0 : iArr[N - 1])) + iArr[bArr.length + N]];
    }

    @Override // e5.h
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (hVar.b() == b() && h(hVar, b())) {
                return true;
            }
        }
        return false;
    }

    @Override // e5.h
    public final boolean g(int i5, int i6, int i7, byte[] bArr) {
        int i8;
        h4.i.g(bArr, "other");
        if (i5 < 0 || i5 > b() - i7 || i6 < 0 || i6 > bArr.length - i7) {
            return false;
        }
        int i9 = i7 + i5;
        int N = t0.a.N(this, i5);
        while (i5 < i9) {
            int[] iArr = this.f1215h;
            if (N == 0) {
                i8 = 0;
            } else {
                i8 = iArr[N - 1];
            }
            byte[][] bArr2 = this.f1214g;
            int i10 = iArr[bArr2.length + N];
            int min = Math.min(i9, (iArr[N] - i8) + i8) - i5;
            if (!h4.i.c((i5 - i8) + i10, i6, min, bArr2[N], bArr)) {
                return false;
            }
            i6 += min;
            i5 += min;
            N++;
        }
        return true;
    }

    @Override // e5.h
    public final boolean h(h hVar, int i5) {
        int i6;
        h4.i.g(hVar, "other");
        if (b() - i5 < 0) {
            return false;
        }
        int N = t0.a.N(this, 0);
        int i7 = 0;
        int i8 = 0;
        while (i7 < i5) {
            int[] iArr = this.f1215h;
            if (N == 0) {
                i6 = 0;
            } else {
                i6 = iArr[N - 1];
            }
            byte[][] bArr = this.f1214g;
            int i9 = iArr[bArr.length + N];
            int min = Math.min(i5, (iArr[N] - i6) + i6) - i7;
            if (!hVar.g(i8, (i7 - i6) + i9, min, bArr[N])) {
                return false;
            }
            i8 += min;
            i7 += min;
            N++;
        }
        return true;
    }

    @Override // e5.h
    public final int hashCode() {
        int i5 = this.f1199d;
        if (i5 == 0) {
            byte[][] bArr = this.f1214g;
            int length = bArr.length;
            int i6 = 0;
            int i7 = 1;
            int i8 = 0;
            while (i6 < length) {
                int[] iArr = this.f1215h;
                int i9 = iArr[length + i6];
                int i10 = iArr[i6];
                byte[] bArr2 = bArr[i6];
                int i11 = (i10 - i8) + i9;
                while (i9 < i11) {
                    i7 = (i7 * 31) + bArr2[i9];
                    i9++;
                }
                i6++;
                i8 = i10;
            }
            this.f1199d = i7;
            return i7;
        }
        return i5;
    }

    @Override // e5.h
    public final h i() {
        return new h(j()).i();
    }

    @Override // e5.h
    public final byte[] j() {
        byte[] bArr = new byte[b()];
        byte[][] bArr2 = this.f1214g;
        int length = bArr2.length;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < length) {
            int[] iArr = this.f1215h;
            int i8 = iArr[length + i5];
            int i9 = iArr[i5];
            int i10 = i9 - i6;
            h4.h.Z(i7, i8, i8 + i10, bArr2[i5], bArr);
            i7 += i10;
            i5++;
            i6 = i9;
        }
        return bArr;
    }

    @Override // e5.h
    public final void l(e eVar, int i5) {
        int i6;
        h4.i.g(eVar, "buffer");
        int N = t0.a.N(this, 0);
        int i7 = 0;
        while (i7 < i5) {
            int[] iArr = this.f1215h;
            if (N == 0) {
                i6 = 0;
            } else {
                i6 = iArr[N - 1];
            }
            byte[][] bArr = this.f1214g;
            int i8 = iArr[bArr.length + N];
            int min = Math.min(i5, (iArr[N] - i6) + i6) - i7;
            int i9 = (i7 - i6) + i8;
            l lVar = new l(bArr[N], i9, i9 + min, true);
            l lVar2 = eVar.c;
            if (lVar2 == null) {
                lVar.f1211g = lVar;
                lVar.f1210f = lVar;
                eVar.c = lVar;
            } else {
                l lVar3 = lVar2.f1211g;
                h4.i.d(lVar3);
                lVar3.b(lVar);
            }
            i7 += min;
            N++;
        }
        eVar.f1197d += i5;
    }

    @Override // e5.h
    public final String toString() {
        return new h(j()).toString();
    }
}
