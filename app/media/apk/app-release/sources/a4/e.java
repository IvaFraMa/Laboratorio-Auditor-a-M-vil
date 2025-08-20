package a4;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final e5.e f181a;
    public int c;

    /* renamed from: e  reason: collision with root package name */
    public int f184e;

    /* renamed from: b  reason: collision with root package name */
    public c[] f182b = new c[8];

    /* renamed from: d  reason: collision with root package name */
    public int f183d = 7;

    public e(e5.e eVar) {
        this.f181a = eVar;
    }

    public final void a(c cVar) {
        int i5;
        int i6 = cVar.c;
        if (i6 > 4096) {
            Arrays.fill(this.f182b, (Object) null);
            this.f183d = this.f182b.length - 1;
            this.c = 0;
            this.f184e = 0;
            return;
        }
        int i7 = (this.f184e + i6) - 4096;
        if (i7 > 0) {
            int length = this.f182b.length - 1;
            int i8 = 0;
            while (true) {
                i5 = this.f183d;
                if (length < i5 || i7 <= 0) {
                    break;
                }
                int i9 = this.f182b[length].c;
                i7 -= i9;
                this.f184e -= i9;
                this.c--;
                i8++;
                length--;
            }
            c[] cVarArr = this.f182b;
            int i10 = i5 + 1;
            System.arraycopy(cVarArr, i10, cVarArr, i10 + i8, this.c);
            this.f183d += i8;
        }
        int i11 = this.c + 1;
        c[] cVarArr2 = this.f182b;
        if (i11 > cVarArr2.length) {
            c[] cVarArr3 = new c[cVarArr2.length * 2];
            System.arraycopy(cVarArr2, 0, cVarArr3, cVarArr2.length, cVarArr2.length);
            this.f183d = this.f182b.length - 1;
            this.f182b = cVarArr3;
        }
        int i12 = this.f183d;
        this.f183d = i12 - 1;
        this.f182b[i12] = cVar;
        this.c++;
        this.f184e += i6;
    }

    public final void b(e5.h hVar) {
        c(hVar.b(), 127, 0);
        e5.e eVar = this.f181a;
        eVar.getClass();
        hVar.l(eVar, hVar.b());
    }

    public final void c(int i5, int i6, int i7) {
        e5.e eVar = this.f181a;
        if (i5 < i6) {
            eVar.R(i5 | i7);
            return;
        }
        eVar.R(i7 | i6);
        int i8 = i5 - i6;
        while (i8 >= 128) {
            eVar.R(128 | (i8 & 127));
            i8 >>>= 7;
        }
        eVar.R(i8);
    }
}
