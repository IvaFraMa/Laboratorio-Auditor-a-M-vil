package a4;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import x3.h2;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: b  reason: collision with root package name */
    public final e5.k f175b;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f174a = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public c[] f177e = new c[8];

    /* renamed from: f  reason: collision with root package name */
    public int f178f = 7;

    /* renamed from: g  reason: collision with root package name */
    public int f179g = 0;

    /* renamed from: h  reason: collision with root package name */
    public int f180h = 0;
    public int c = 4096;

    /* renamed from: d  reason: collision with root package name */
    public int f176d = 4096;

    public d(g gVar) {
        this.f175b = new e5.k(gVar);
    }

    public final int a(int i5) {
        int i6;
        int i7 = 0;
        if (i5 > 0) {
            int length = this.f177e.length;
            while (true) {
                length--;
                i6 = this.f178f;
                if (length < i6 || i5 <= 0) {
                    break;
                }
                int i8 = this.f177e[length].c;
                i5 -= i8;
                this.f180h -= i8;
                this.f179g--;
                i7++;
            }
            c[] cVarArr = this.f177e;
            System.arraycopy(cVarArr, i6 + 1, cVarArr, i6 + 1 + i7, this.f179g);
            this.f178f += i7;
        }
        return i7;
    }

    public final e5.h b(int i5) {
        c cVar;
        if (i5 >= 0) {
            c[] cVarArr = f.f186b;
            if (i5 <= cVarArr.length - 1) {
                cVar = cVarArr[i5];
                return cVar.f172a;
            }
        }
        int length = this.f178f + 1 + (i5 - f.f186b.length);
        if (length >= 0) {
            c[] cVarArr2 = this.f177e;
            if (length < cVarArr2.length) {
                cVar = cVarArr2[length];
                return cVar.f172a;
            }
        }
        throw new IOException("Header index too large " + (i5 + 1));
    }

    public final void c(c cVar) {
        this.f174a.add(cVar);
        int i5 = this.f176d;
        int i6 = cVar.c;
        if (i6 > i5) {
            Arrays.fill(this.f177e, (Object) null);
            this.f178f = this.f177e.length - 1;
            this.f179g = 0;
            this.f180h = 0;
            return;
        }
        a((this.f180h + i6) - i5);
        int i7 = this.f179g + 1;
        c[] cVarArr = this.f177e;
        if (i7 > cVarArr.length) {
            c[] cVarArr2 = new c[cVarArr.length * 2];
            System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
            this.f178f = this.f177e.length - 1;
            this.f177e = cVarArr2;
        }
        int i8 = this.f178f;
        this.f178f = i8 - 1;
        this.f177e[i8] = cVar;
        this.f179g++;
        this.f180h += i6;
    }

    public final e5.h d() {
        boolean z5;
        e5.k kVar = this.f175b;
        byte M = kVar.M();
        int i5 = M & 255;
        if ((M & 128) == 128) {
            z5 = true;
        } else {
            z5 = false;
        }
        int e6 = e(i5, 127);
        if (z5) {
            l lVar = l.f204d;
            long j5 = e6;
            kVar.D(j5);
            byte[] p = kVar.f1204d.p(j5);
            lVar.getClass();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            h2 h2Var = lVar.f205a;
            h2 h2Var2 = h2Var;
            int i6 = 0;
            int i7 = 0;
            for (byte b6 : p) {
                i6 = (i6 << 8) | (b6 & 255);
                i7 += 8;
                while (i7 >= 8) {
                    h2Var2 = ((h2[]) h2Var2.f3770b)[(i6 >>> (i7 - 8)) & 255];
                    if (((h2[]) h2Var2.f3770b) == null) {
                        byteArrayOutputStream.write(h2Var2.c);
                        i7 -= h2Var2.f3771d;
                        h2Var2 = h2Var;
                    } else {
                        i7 -= 8;
                    }
                }
            }
            while (i7 > 0) {
                h2 h2Var3 = ((h2[]) h2Var2.f3770b)[(i6 << (8 - i7)) & 255];
                if (((h2[]) h2Var3.f3770b) != null || h2Var3.f3771d > i7) {
                    break;
                }
                byteArrayOutputStream.write(h2Var3.c);
                i7 -= h2Var3.f3771d;
                h2Var2 = h2Var;
            }
            return e5.h.f(byteArrayOutputStream.toByteArray());
        }
        return kVar.i(e6);
    }

    public final int e(int i5, int i6) {
        int i7 = i5 & i6;
        if (i7 < i6) {
            return i7;
        }
        int i8 = 0;
        while (true) {
            byte M = this.f175b.M();
            int i9 = M & 255;
            if ((M & 128) != 0) {
                i6 += (M & Byte.MAX_VALUE) << i8;
                i8 += 7;
            } else {
                return i6 + (i9 << i8);
            }
        }
    }
}
