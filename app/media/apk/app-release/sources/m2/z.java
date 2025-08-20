package m2;
/* loaded from: classes.dex */
public enum z implements com.google.protobuf.l0 {
    f2024d("SERVER_VALUE_UNSPECIFIED"),
    f2025e("REQUEST_TIME"),
    f2026f("UNRECOGNIZED");
    
    public final int c;

    z(String str) {
        this.c = r2;
    }

    @Override // com.google.protobuf.l0
    public final int a() {
        if (this != f2026f) {
            return this.c;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
