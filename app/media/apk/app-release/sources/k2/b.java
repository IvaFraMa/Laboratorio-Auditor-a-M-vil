package k2;

import com.google.protobuf.l0;
/* loaded from: classes.dex */
public enum b implements l0 {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("ARRAY_CONFIG_UNSPECIFIED"),
    f1865d("CONTAINS"),
    f1866e("UNRECOGNIZED");
    
    public final int c;

    b(String str) {
        this.c = r2;
    }

    @Override // com.google.protobuf.l0
    public final int a() {
        if (this != f1866e) {
            return this.c;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
