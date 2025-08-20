package com.google.protobuf;
/* loaded from: classes.dex */
public final class k extends m {

    /* renamed from: g  reason: collision with root package name */
    public final int f701g;

    /* renamed from: h  reason: collision with root package name */
    public final int f702h;

    public k(byte[] bArr, int i5, int i6) {
        super(bArr);
        n.j(i5, i5 + i6, bArr.length);
        this.f701g = i5;
        this.f702h = i6;
    }

    @Override // com.google.protobuf.m, com.google.protobuf.n
    public final byte h(int i5) {
        n.i(i5, this.f702h);
        return this.f708f[this.f701g + i5];
    }

    @Override // com.google.protobuf.m, com.google.protobuf.n
    public final void l(int i5, int i6, int i7, byte[] bArr) {
        System.arraycopy(this.f708f, this.f701g + i5, bArr, i6, i7);
    }

    @Override // com.google.protobuf.m, com.google.protobuf.n
    public final byte n(int i5) {
        return this.f708f[this.f701g + i5];
    }

    @Override // com.google.protobuf.m, com.google.protobuf.n
    public final int size() {
        return this.f702h;
    }

    @Override // com.google.protobuf.m
    public final int y() {
        return this.f701g;
    }
}
