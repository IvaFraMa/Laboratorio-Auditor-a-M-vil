package com.google.protobuf;

import java.util.NoSuchElementException;
/* loaded from: classes.dex */
public final class h extends i {
    public int c = 0;

    /* renamed from: d  reason: collision with root package name */
    public final int f678d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ n f679e;

    public h(n nVar) {
        this.f679e = nVar;
        this.f678d = nVar.size();
    }

    @Override // com.google.protobuf.i
    public final byte a() {
        int i5 = this.c;
        if (i5 < this.f678d) {
            this.c = i5 + 1;
            return this.f679e.n(i5);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c < this.f678d;
    }
}
