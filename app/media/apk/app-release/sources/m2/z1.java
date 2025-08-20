package m2;
/* loaded from: classes.dex */
public final class z1 extends com.google.protobuf.g0 {
    private static final z1 DEFAULT_INSTANCE;
    public static final int PARENT_FIELD_NUMBER = 1;
    private static volatile com.google.protobuf.o1 PARSER = null;
    public static final int STRUCTURED_QUERY_FIELD_NUMBER = 2;
    private Object queryType_;
    private int queryTypeCase_ = 0;
    private String parent_ = "";

    static {
        z1 z1Var = new z1();
        DEFAULT_INSTANCE = z1Var;
        com.google.protobuf.g0.t(z1.class, z1Var);
    }

    public static y1 A() {
        return (y1) DEFAULT_INSTANCE.i();
    }

    public static void v(z1 z1Var, u1 u1Var) {
        z1Var.getClass();
        z1Var.queryType_ = u1Var;
        z1Var.queryTypeCase_ = 2;
    }

    public static void w(z1 z1Var, String str) {
        z1Var.getClass();
        str.getClass();
        z1Var.parent_ = str;
    }

    public static z1 x() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.g0
    public final Object j(int i5) {
        if (i5 != 0) {
            switch (i5 - 1) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002<\u0000", new Object[]{"queryType_", "queryTypeCase_", "parent_", u1.class});
                case 3:
                    return new z1();
                case 4:
                    return new com.google.protobuf.e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (z1.class) {
                            try {
                                o1Var = PARSER;
                                if (o1Var == null) {
                                    o1Var = new com.google.protobuf.f0(DEFAULT_INSTANCE);
                                    PARSER = o1Var;
                                }
                            } finally {
                            }
                        }
                    }
                    return o1Var;
                default:
                    throw new UnsupportedOperationException();
            }
        }
        throw null;
    }

    public final String y() {
        return this.parent_;
    }

    public final u1 z() {
        return this.queryTypeCase_ == 2 ? (u1) this.queryType_ : u1.B();
    }
}
