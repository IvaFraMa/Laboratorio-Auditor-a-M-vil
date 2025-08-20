package k2;

import com.google.protobuf.l0;
/* loaded from: classes.dex */
public enum d implements l0 {
    f1868d("ORDER_UNSPECIFIED"),
    f1869e("ASCENDING"),
    f1870f("DESCENDING"),
    f1871g("UNRECOGNIZED");
    
    public final int c;

    d(String str) {
        this.c = r2;
    }

    @Override // com.google.protobuf.l0
    public final int a() {
        if (this != f1871g) {
            return this.c;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
