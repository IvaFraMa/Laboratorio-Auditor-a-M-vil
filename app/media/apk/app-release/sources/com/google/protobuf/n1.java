package com.google.protobuf;
/* loaded from: classes.dex */
public enum n1 implements l0 {
    f714d("NULL_VALUE"),
    f715e("UNRECOGNIZED");
    
    public final int c;

    n1(String str) {
        this.c = r2;
    }

    @Override // com.google.protobuf.l0
    public final int a() {
        if (this != f715e) {
            return this.c;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
