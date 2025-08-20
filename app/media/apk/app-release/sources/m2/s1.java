package m2;
/* loaded from: classes.dex */
public enum s1 implements com.google.protobuf.l0 {
    f2017d("OPERATOR_UNSPECIFIED"),
    f2018e("IS_NAN"),
    f2019f("IS_NULL"),
    f2020g("IS_NOT_NAN"),
    f2021h("IS_NOT_NULL"),
    f2022i("UNRECOGNIZED");
    
    public final int c;

    s1(String str) {
        this.c = r2;
    }

    public static s1 b(int i5) {
        if (i5 != 0) {
            if (i5 != 2) {
                if (i5 != 3) {
                    if (i5 != 4) {
                        if (i5 != 5) {
                            return null;
                        }
                        return f2021h;
                    }
                    return f2020g;
                }
                return f2019f;
            }
            return f2018e;
        }
        return f2017d;
    }

    @Override // com.google.protobuf.l0
    public final int a() {
        if (this != f2022i) {
            return this.c;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
