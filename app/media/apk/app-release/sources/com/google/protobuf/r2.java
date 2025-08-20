package com.google.protobuf;
/* loaded from: classes.dex */
public final class r2 extends IllegalArgumentException {
    public r2(int i5, int i6) {
        super("Unpaired surrogate at index " + i5 + " of " + i6);
    }
}
