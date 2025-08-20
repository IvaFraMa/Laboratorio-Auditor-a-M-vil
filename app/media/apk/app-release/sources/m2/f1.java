package m2;
/* loaded from: classes.dex */
public enum f1 implements com.google.protobuf.l0 {
    f1988d("DIRECTION_UNSPECIFIED"),
    f1989e("ASCENDING"),
    f1990f("DESCENDING"),
    f1991g("UNRECOGNIZED");
    
    public final int c;

    f1(String str) {
        this.c = r2;
    }

    @Override // com.google.protobuf.l0
    public final int a() {
        if (this != f1991g) {
            return this.c;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
