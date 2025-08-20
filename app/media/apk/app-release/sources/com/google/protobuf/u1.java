package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class u1 extends n {

    /* renamed from: k  reason: collision with root package name */
    public static final int[] f794k = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};

    /* renamed from: f  reason: collision with root package name */
    public final int f795f;

    /* renamed from: g  reason: collision with root package name */
    public final n f796g;

    /* renamed from: h  reason: collision with root package name */
    public final n f797h;

    /* renamed from: i  reason: collision with root package name */
    public final int f798i;

    /* renamed from: j  reason: collision with root package name */
    public final int f799j;

    public u1(n nVar, n nVar2) {
        this.f796g = nVar;
        this.f797h = nVar2;
        int size = nVar.size();
        this.f798i = size;
        this.f795f = nVar2.size() + size;
        this.f799j = Math.max(nVar.m(), nVar2.m()) + 1;
    }

    public static int x(int i5) {
        if (i5 >= 47) {
            return Integer.MAX_VALUE;
        }
        return f794k[i5];
    }

    @Override // com.google.protobuf.n
    public final boolean equals(Object obj) {
        boolean x5;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        int size = nVar.size();
        int i5 = this.f795f;
        if (i5 != size) {
            return false;
        }
        if (i5 == 0) {
            return true;
        }
        int i6 = this.c;
        int i7 = nVar.c;
        if (i6 != 0 && i7 != 0 && i6 != i7) {
            return false;
        }
        u1.f1 f1Var = new u1.f1(this, 0);
        l lVar = (l) f1Var.next();
        u1.f1 f1Var2 = new u1.f1(nVar, 0);
        l lVar2 = (l) f1Var2.next();
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            int size2 = lVar.size() - i8;
            int size3 = lVar2.size() - i9;
            int min = Math.min(size2, size3);
            if (i8 == 0) {
                x5 = lVar.x(lVar2, i9, min);
            } else {
                x5 = lVar2.x(lVar, i8, min);
            }
            if (!x5) {
                return false;
            }
            i10 += min;
            if (i10 >= i5) {
                if (i10 == i5) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (min == size2) {
                i8 = 0;
                lVar = (l) f1Var.next();
            } else {
                i8 += min;
                lVar = lVar;
            }
            if (min == size3) {
                lVar2 = (l) f1Var2.next();
                i9 = 0;
            } else {
                i9 += min;
            }
        }
    }

    @Override // com.google.protobuf.n
    public final ByteBuffer f() {
        return ByteBuffer.wrap(u()).asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.n
    public final byte h(int i5) {
        n.i(i5, this.f795f);
        return n(i5);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new t1(this);
    }

    @Override // com.google.protobuf.n
    public final void l(int i5, int i6, int i7, byte[] bArr) {
        int i8;
        int i9 = i5 + i7;
        n nVar = this.f796g;
        int i10 = this.f798i;
        if (i9 <= i10) {
            nVar.l(i5, i6, i7, bArr);
            return;
        }
        n nVar2 = this.f797h;
        if (i5 >= i10) {
            i8 = i5 - i10;
        } else {
            int i11 = i10 - i5;
            nVar.l(i5, i6, i11, bArr);
            i6 += i11;
            i7 -= i11;
            i8 = 0;
        }
        nVar2.l(i8, i6, i7, bArr);
    }

    @Override // com.google.protobuf.n
    public final int m() {
        return this.f799j;
    }

    @Override // com.google.protobuf.n
    public final byte n(int i5) {
        int i6 = this.f798i;
        return i5 < i6 ? this.f796g.n(i5) : this.f797h.n(i5 - i6);
    }

    @Override // com.google.protobuf.n
    public final boolean o() {
        return this.f795f >= x(this.f799j);
    }

    @Override // com.google.protobuf.n
    public final boolean p() {
        int s5 = this.f796g.s(0, 0, this.f798i);
        n nVar = this.f797h;
        return nVar.s(s5, 0, nVar.size()) == 0;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.google.protobuf.r0, java.io.InputStream] */
    @Override // com.google.protobuf.n
    public final r q() {
        ArrayList arrayList = new ArrayList();
        u1.f1 f1Var = new u1.f1(this, 0);
        while (f1Var.hasNext()) {
            arrayList.add(f1Var.b().f());
        }
        Iterator it = arrayList.iterator();
        boolean z5 = false;
        int i5 = 0;
        while (it.hasNext()) {
            ByteBuffer byteBuffer = (ByteBuffer) it.next();
            i5 += byteBuffer.remaining();
            if (byteBuffer.hasArray()) {
                z5 |= true;
            } else if (byteBuffer.isDirect()) {
                z5 |= true;
            } else {
                z5 |= true;
            }
        }
        if (z5) {
            return new p(arrayList, i5);
        }
        ?? inputStream = new InputStream();
        inputStream.c = arrayList.iterator();
        inputStream.f758e = 0;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ByteBuffer byteBuffer2 = (ByteBuffer) it2.next();
            inputStream.f758e++;
        }
        inputStream.f759f = -1;
        if (!inputStream.a()) {
            inputStream.f757d = o0.c;
            inputStream.f759f = 0;
            inputStream.f760g = 0;
            inputStream.f764k = 0L;
        }
        return new q(inputStream);
    }

    @Override // com.google.protobuf.n
    public final int r(int i5, int i6, int i7) {
        int i8;
        int i9 = i6 + i7;
        n nVar = this.f796g;
        int i10 = this.f798i;
        if (i9 <= i10) {
            return nVar.r(i5, i6, i7);
        }
        n nVar2 = this.f797h;
        if (i6 >= i10) {
            i8 = i6 - i10;
        } else {
            int i11 = i10 - i6;
            i5 = nVar.r(i5, i6, i11);
            i8 = 0;
            i7 -= i11;
        }
        return nVar2.r(i5, i8, i7);
    }

    @Override // com.google.protobuf.n
    public final int s(int i5, int i6, int i7) {
        int i8;
        int i9 = i6 + i7;
        n nVar = this.f796g;
        int i10 = this.f798i;
        if (i9 <= i10) {
            return nVar.s(i5, i6, i7);
        }
        n nVar2 = this.f797h;
        if (i6 >= i10) {
            i8 = i6 - i10;
        } else {
            int i11 = i10 - i6;
            i5 = nVar.s(i5, i6, i11);
            i8 = 0;
            i7 -= i11;
        }
        return nVar2.s(i5, i8, i7);
    }

    @Override // com.google.protobuf.n
    public final int size() {
        return this.f795f;
    }

    @Override // com.google.protobuf.n
    public final n t(int i5, int i6) {
        int i7 = this.f795f;
        int j5 = n.j(i5, i6, i7);
        if (j5 == 0) {
            return n.f712d;
        }
        if (j5 == i7) {
            return this;
        }
        n nVar = this.f796g;
        int i8 = this.f798i;
        if (i6 <= i8) {
            return nVar.t(i5, i6);
        }
        n nVar2 = this.f797h;
        if (i5 >= i8) {
            return nVar2.t(i5 - i8, i6 - i8);
        }
        return new u1(nVar.t(i5, nVar.size()), nVar2.t(0, i6 - i8));
    }

    @Override // com.google.protobuf.n
    public final String v(Charset charset) {
        return new String(u(), charset);
    }

    @Override // com.google.protobuf.n
    public final void w(a2 a2Var) {
        this.f796g.w(a2Var);
        this.f797h.w(a2Var);
    }
}
