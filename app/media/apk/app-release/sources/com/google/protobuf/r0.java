package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class r0 extends InputStream {
    public Iterator c;

    /* renamed from: d  reason: collision with root package name */
    public ByteBuffer f757d;

    /* renamed from: e  reason: collision with root package name */
    public int f758e;

    /* renamed from: f  reason: collision with root package name */
    public int f759f;

    /* renamed from: g  reason: collision with root package name */
    public int f760g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f761h;

    /* renamed from: i  reason: collision with root package name */
    public byte[] f762i;

    /* renamed from: j  reason: collision with root package name */
    public int f763j;

    /* renamed from: k  reason: collision with root package name */
    public long f764k;

    public final boolean a() {
        this.f759f++;
        Iterator it = this.c;
        if (!it.hasNext()) {
            return false;
        }
        ByteBuffer byteBuffer = (ByteBuffer) it.next();
        this.f757d = byteBuffer;
        this.f760g = byteBuffer.position();
        if (this.f757d.hasArray()) {
            this.f761h = true;
            this.f762i = this.f757d.array();
            this.f763j = this.f757d.arrayOffset();
        } else {
            this.f761h = false;
            this.f764k = p2.c.j(p2.f742g, this.f757d);
            this.f762i = null;
        }
        return true;
    }

    public final void b(int i5) {
        int i6 = this.f760g + i5;
        this.f760g = i6;
        if (i6 == this.f757d.limit()) {
            a();
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f759f == this.f758e) {
            return -1;
        }
        if (this.f761h) {
            int i5 = this.f762i[this.f760g + this.f763j] & 255;
            b(1);
            return i5;
        }
        int e6 = p2.c.e(this.f760g + this.f764k) & 255;
        b(1);
        return e6;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i5, int i6) {
        if (this.f759f == this.f758e) {
            return -1;
        }
        int limit = this.f757d.limit();
        int i7 = this.f760g;
        int i8 = limit - i7;
        if (i6 > i8) {
            i6 = i8;
        }
        if (this.f761h) {
            System.arraycopy(this.f762i, i7 + this.f763j, bArr, i5, i6);
            b(i6);
        } else {
            int position = this.f757d.position();
            this.f757d.position(this.f760g);
            this.f757d.get(bArr, i5, i6);
            this.f757d.position(position);
            b(i6);
        }
        return i6;
    }
}
