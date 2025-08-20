package m2;
/* loaded from: classes.dex */
public final class w0 extends com.google.protobuf.g0 {
    public static final int ALIAS_FIELD_NUMBER = 7;
    public static final int AVG_FIELD_NUMBER = 3;
    public static final int COUNT_FIELD_NUMBER = 1;
    private static final w0 DEFAULT_INSTANCE;
    private static volatile com.google.protobuf.o1 PARSER = null;
    public static final int SUM_FIELD_NUMBER = 2;
    private Object operator_;
    private int operatorCase_ = 0;
    private String alias_ = "";

    static {
        w0 w0Var = new w0();
        DEFAULT_INSTANCE = w0Var;
        com.google.protobuf.g0.t(w0.class, w0Var);
    }

    public static void v(w0 w0Var, t0 t0Var) {
        w0Var.getClass();
        t0Var.getClass();
        w0Var.operator_ = t0Var;
        w0Var.operatorCase_ = 1;
    }

    public static void w(w0 w0Var, v0 v0Var) {
        w0Var.getClass();
        w0Var.operator_ = v0Var;
        w0Var.operatorCase_ = 2;
    }

    public static void x(w0 w0Var, r0 r0Var) {
        w0Var.getClass();
        w0Var.operator_ = r0Var;
        w0Var.operatorCase_ = 3;
    }

    public static void y(w0 w0Var, String str) {
        w0Var.getClass();
        str.getClass();
        w0Var.alias_ = str;
    }

    public static s0 z() {
        return (s0) DEFAULT_INSTANCE.i();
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0007\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0007Ȉ", new Object[]{"operator_", "operatorCase_", t0.class, v0.class, r0.class, "alias_"});
                case 3:
                    return new w0();
                case 4:
                    return new com.google.protobuf.e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (w0.class) {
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
}
