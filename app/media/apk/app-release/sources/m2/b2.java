package m2;
/* loaded from: classes.dex */
public enum b2 implements com.google.protobuf.l0 {
    f1967d("NO_CHANGE"),
    f1968e("ADD"),
    f1969f("REMOVE"),
    f1970g("CURRENT"),
    f1971h("RESET"),
    f1972i("UNRECOGNIZED");
    
    public final int c;

    b2(String str) {
        this.c = r2;
    }

    public static b2 b(int i5) {
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 != 4) {
                            return null;
                        }
                        return f1971h;
                    }
                    return f1970g;
                }
                return f1969f;
            }
            return f1968e;
        }
        return f1967d;
    }

    @Override // com.google.protobuf.l0
    public final int a() {
        if (this != f1972i) {
            return this.c;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
