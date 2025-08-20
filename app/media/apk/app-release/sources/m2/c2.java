package m2;
/* loaded from: classes.dex */
public final class c2 extends com.google.protobuf.g0 {
    public static final int CAUSE_FIELD_NUMBER = 3;
    private static final c2 DEFAULT_INSTANCE;
    private static volatile com.google.protobuf.o1 PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 6;
    public static final int RESUME_TOKEN_FIELD_NUMBER = 4;
    public static final int TARGET_CHANGE_TYPE_FIELD_NUMBER = 1;
    public static final int TARGET_IDS_FIELD_NUMBER = 2;
    private int bitField0_;
    private x2.a cause_;
    private com.google.protobuf.f2 readTime_;
    private int targetChangeType_;
    private int targetIdsMemoizedSerializedSize = -1;
    private com.google.protobuf.m0 targetIds_ = com.google.protobuf.k0.f703f;
    private com.google.protobuf.n resumeToken_ = com.google.protobuf.n.f712d;

    static {
        c2 c2Var = new c2();
        DEFAULT_INSTANCE = c2Var;
        com.google.protobuf.g0.t(c2.class, c2Var);
    }

    public static /* synthetic */ c2 v() {
        return DEFAULT_INSTANCE;
    }

    public static c2 x() {
        return DEFAULT_INSTANCE;
    }

    public final b2 A() {
        b2 b6 = b2.b(this.targetChangeType_);
        return b6 == null ? b2.f1972i : b6;
    }

    public final int B() {
        return ((com.google.protobuf.k0) this.targetIds_).f705e;
    }

    public final com.google.protobuf.m0 C() {
        return this.targetIds_;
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0001\u0000\u0001\f\u0002'\u0003ဉ\u0000\u0004\n\u0006ဉ\u0001", new Object[]{"bitField0_", "targetChangeType_", "targetIds_", "cause_", "resumeToken_", "readTime_"});
                case 3:
                    return new c2();
                case 4:
                    return new b(14);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (c2.class) {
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

    public final x2.a w() {
        x2.a aVar = this.cause_;
        return aVar == null ? x2.a.x() : aVar;
    }

    public final com.google.protobuf.f2 y() {
        com.google.protobuf.f2 f2Var = this.readTime_;
        return f2Var == null ? com.google.protobuf.f2.x() : f2Var;
    }

    public final com.google.protobuf.n z() {
        return this.resumeToken_;
    }
}
