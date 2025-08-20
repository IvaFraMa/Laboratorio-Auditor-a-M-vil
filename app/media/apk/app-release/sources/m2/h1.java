package m2;
/* loaded from: classes.dex */
public enum h1 implements com.google.protobuf.l0 {
    f1993d("OPERATOR_UNSPECIFIED"),
    f1994e("LESS_THAN"),
    f1995f("LESS_THAN_OR_EQUAL"),
    f1996g("GREATER_THAN"),
    f1997h("GREATER_THAN_OR_EQUAL"),
    f1998i("EQUAL"),
    f1999j("NOT_EQUAL"),
    f2000k("ARRAY_CONTAINS"),
    f2001l("IN"),
    f2002m("ARRAY_CONTAINS_ANY"),
    f2003n("NOT_IN"),
    f2004o("UNRECOGNIZED");
    
    public final int c;

    h1(String str) {
        this.c = r2;
    }

    public static h1 b(int i5) {
        switch (i5) {
            case 0:
                return f1993d;
            case 1:
                return f1994e;
            case 2:
                return f1995f;
            case 3:
                return f1996g;
            case 4:
                return f1997h;
            case 5:
                return f1998i;
            case 6:
                return f1999j;
            case 7:
                return f2000k;
            case 8:
                return f2001l;
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                return f2002m;
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                return f2003n;
            default:
                return null;
        }
    }

    @Override // com.google.protobuf.l0
    public final int a() {
        if (this != f2004o) {
            return this.c;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
