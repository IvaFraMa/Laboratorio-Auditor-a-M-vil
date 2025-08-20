package k2;

import com.google.protobuf.l0;
/* loaded from: classes.dex */
public enum f implements l0 {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("QUERY_SCOPE_UNSPECIFIED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("COLLECTION"),
    f1873d("COLLECTION_GROUP"),
    f1874e("UNRECOGNIZED");
    
    public final int c;

    f(String str) {
        this.c = r2;
    }

    @Override // com.google.protobuf.l0
    public final int a() {
        if (this != f1874e) {
            return this.c;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
