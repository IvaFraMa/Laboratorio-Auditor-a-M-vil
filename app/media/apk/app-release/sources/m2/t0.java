package m2;
/* loaded from: classes.dex */
public final class t0 extends com.google.protobuf.g0 {
    private static final t0 DEFAULT_INSTANCE;
    private static volatile com.google.protobuf.o1 PARSER = null;
    public static final int UP_TO_FIELD_NUMBER = 1;
    private int bitField0_;
    private com.google.protobuf.j0 upTo_;

    /* JADX WARN: Type inference failed for: r0v0, types: [m2.t0, com.google.protobuf.g0] */
    static {
        ?? g0Var = new com.google.protobuf.g0();
        DEFAULT_INSTANCE = g0Var;
        com.google.protobuf.g0.t(t0.class, g0Var);
    }

    public static t0 w() {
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "upTo_"});
                case 3:
                    return new com.google.protobuf.g0();
                case 4:
                    return new b(12);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (t0.class) {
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
