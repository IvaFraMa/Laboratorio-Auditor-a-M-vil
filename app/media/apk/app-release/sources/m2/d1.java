package m2;
/* loaded from: classes.dex */
public enum d1 implements com.google.protobuf.l0 {
    f1982d("OPERATOR_UNSPECIFIED"),
    f1983e("AND"),
    f1984f("OR"),
    f1985g("UNRECOGNIZED");
    
    public final int c;

    d1(String str) {
        this.c = r2;
    }

    @Override // com.google.protobuf.l0
    public final int a() {
        if (this != f1985g) {
            return this.c;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
