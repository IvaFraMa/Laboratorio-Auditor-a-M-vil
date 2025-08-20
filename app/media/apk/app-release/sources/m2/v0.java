package m2;
/* loaded from: classes.dex */
public final class v0 extends com.google.protobuf.g0 {
    private static final v0 DEFAULT_INSTANCE;
    public static final int FIELD_FIELD_NUMBER = 1;
    private static volatile com.google.protobuf.o1 PARSER;
    private int bitField0_;
    private k1 field_;

    /* JADX WARN: Type inference failed for: r0v0, types: [m2.v0, com.google.protobuf.g0] */
    static {
        ?? g0Var = new com.google.protobuf.g0();
        DEFAULT_INSTANCE = g0Var;
        com.google.protobuf.g0.t(v0.class, g0Var);
    }

    public static void v(v0 v0Var, k1 k1Var) {
        v0Var.getClass();
        v0Var.field_ = k1Var;
        v0Var.bitField0_ |= 1;
    }

    public static u0 w() {
        return (u0) DEFAULT_INSTANCE.i();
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "field_"});
                case 3:
                    return new com.google.protobuf.g0();
                case 4:
                    return new com.google.protobuf.e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (v0.class) {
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
