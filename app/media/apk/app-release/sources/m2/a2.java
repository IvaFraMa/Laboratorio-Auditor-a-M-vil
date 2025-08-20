package m2;
/* loaded from: classes.dex */
public final class a2 extends com.google.protobuf.g0 {
    private static final a2 DEFAULT_INSTANCE;
    public static final int DOCUMENTS_FIELD_NUMBER = 3;
    public static final int EXPECTED_COUNT_FIELD_NUMBER = 12;
    public static final int ONCE_FIELD_NUMBER = 6;
    private static volatile com.google.protobuf.o1 PARSER = null;
    public static final int QUERY_FIELD_NUMBER = 2;
    public static final int READ_TIME_FIELD_NUMBER = 11;
    public static final int RESUME_TOKEN_FIELD_NUMBER = 4;
    public static final int TARGET_ID_FIELD_NUMBER = 5;
    private int bitField0_;
    private com.google.protobuf.i0 expectedCount_;
    private boolean once_;
    private Object resumeType_;
    private int targetId_;
    private Object targetType_;
    private int targetTypeCase_ = 0;
    private int resumeTypeCase_ = 0;

    static {
        a2 a2Var = new a2();
        DEFAULT_INSTANCE = a2Var;
        com.google.protobuf.g0.t(a2.class, a2Var);
    }

    public static void A(a2 a2Var, com.google.protobuf.i0 i0Var) {
        a2Var.getClass();
        a2Var.expectedCount_ = i0Var;
        a2Var.bitField0_ |= 1;
    }

    public static v1 B() {
        return (v1) DEFAULT_INSTANCE.i();
    }

    public static void v(a2 a2Var, z1 z1Var) {
        a2Var.getClass();
        a2Var.targetType_ = z1Var;
        a2Var.targetTypeCase_ = 2;
    }

    public static void w(a2 a2Var, x1 x1Var) {
        a2Var.getClass();
        a2Var.targetType_ = x1Var;
        a2Var.targetTypeCase_ = 3;
    }

    public static void x(a2 a2Var, com.google.protobuf.n nVar) {
        a2Var.getClass();
        nVar.getClass();
        a2Var.resumeTypeCase_ = 4;
        a2Var.resumeType_ = nVar;
    }

    public static void y(a2 a2Var, com.google.protobuf.f2 f2Var) {
        a2Var.getClass();
        a2Var.resumeType_ = f2Var;
        a2Var.resumeTypeCase_ = 11;
    }

    public static void z(a2 a2Var, int i5) {
        a2Var.targetId_ = i5;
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0007\u0002\u0001\u0002\f\u0007\u0000\u0000\u0000\u0002<\u0000\u0003<\u0000\u0004=\u0001\u0005\u0004\u0006\u0007\u000b<\u0001\fဉ\u0000", new Object[]{"targetType_", "targetTypeCase_", "resumeType_", "resumeTypeCase_", "bitField0_", z1.class, x1.class, "targetId_", "once_", com.google.protobuf.f2.class, "expectedCount_"});
                case 3:
                    return new a2();
                case 4:
                    return new com.google.protobuf.e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (a2.class) {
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
