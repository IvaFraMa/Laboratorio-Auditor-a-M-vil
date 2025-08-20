package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
/* loaded from: classes.dex */
public class m extends l {

    /* renamed from: f  reason: collision with root package name */
    public final byte[] f708f;

    public m(byte[] bArr) {
        bArr.getClass();
        this.f708f = bArr;
    }

    @Override // com.google.protobuf.n
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n) || size() != ((n) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            int i5 = this.c;
            int i6 = mVar.c;
            if (i5 != 0 && i6 != 0 && i5 != i6) {
                return false;
            }
            return x(mVar, 0, size());
        }
        return obj.equals(this);
    }

    @Override // com.google.protobuf.n
    public final ByteBuffer f() {
        return ByteBuffer.wrap(this.f708f, y(), size()).asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.n
    public byte h(int i5) {
        return this.f708f[i5];
    }

    @Override // com.google.protobuf.n
    public void l(int i5, int i6, int i7, byte[] bArr) {
        System.arraycopy(this.f708f, i5, bArr, i6, i7);
    }

    @Override // com.google.protobuf.n
    public byte n(int i5) {
        return this.f708f[i5];
    }

    @Override // com.google.protobuf.n
    public final boolean p() {
        int y5 = y();
        if (s2.f785a.W(0, y5, size() + y5, this.f708f) != 0) {
            return false;
        }
        return true;
    }

    @Override // com.google.protobuf.n
    public final r q() {
        return r.f(this.f708f, y(), size(), true);
    }

    @Override // com.google.protobuf.n
    public final int r(int i5, int i6, int i7) {
        int y5 = y() + i6;
        Charset charset = o0.f724a;
        for (int i8 = y5; i8 < y5 + i7; i8++) {
            i5 = (i5 * 31) + this.f708f[i8];
        }
        return i5;
    }

    @Override // com.google.protobuf.n
    public final int s(int i5, int i6, int i7) {
        int y5 = y() + i6;
        return s2.f785a.W(i5, y5, i7 + y5, this.f708f);
    }

    @Override // com.google.protobuf.n
    public int size() {
        return this.f708f.length;
    }

    @Override // com.google.protobuf.n
    public final n t(int i5, int i6) {
        int j5 = n.j(i5, i6, size());
        if (j5 == 0) {
            return n.f712d;
        }
        return new k(this.f708f, y() + i5, j5);
    }

    @Override // com.google.protobuf.n
    public final String v(Charset charset) {
        return new String(this.f708f, y(), size(), charset);
    }

    @Override // com.google.protobuf.n
    public final void w(a2 a2Var) {
        a2Var.S(this.f708f, y(), size());
    }

    @Override // com.google.protobuf.l
    public final boolean x(n nVar, int i5, int i6) {
        if (i6 > nVar.size()) {
            throw new IllegalArgumentException("Length too large: " + i6 + size());
        }
        int i7 = i5 + i6;
        if (i7 > nVar.size()) {
            throw new IllegalArgumentException("Ran off end of other: " + i5 + ", " + i6 + ", " + nVar.size());
        } else if (nVar instanceof m) {
            m mVar = (m) nVar;
            int y5 = y() + i6;
            int y6 = y();
            int y7 = mVar.y() + i5;
            while (y6 < y5) {
                if (this.f708f[y6] != mVar.f708f[y7]) {
                    return false;
                }
                y6++;
                y7++;
            }
            return true;
        } else {
            return nVar.t(i5, i7).equals(t(0, i6));
        }
    }

    public int y() {
        return 0;
    }
}
