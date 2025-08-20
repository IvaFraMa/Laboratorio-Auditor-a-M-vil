package l2;

import com.google.protobuf.l0;
/* loaded from: classes.dex */
public enum b implements l0 {
    f1944d("FIRST"),
    f1945e("LAST"),
    f1946f("UNRECOGNIZED");
    
    public final int c;

    b(String str) {
        this.c = r2;
    }

    @Override // com.google.protobuf.l0
    public final int a() {
        if (this != f1946f) {
            return this.c;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
