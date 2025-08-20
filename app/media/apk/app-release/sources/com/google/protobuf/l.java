package com.google.protobuf;

import java.util.Iterator;
/* loaded from: classes.dex */
public abstract class l extends n {
    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new h(this);
    }

    @Override // com.google.protobuf.n
    public final int m() {
        return 0;
    }

    @Override // com.google.protobuf.n
    public final boolean o() {
        return true;
    }

    public abstract boolean x(n nVar, int i5, int i6);
}
