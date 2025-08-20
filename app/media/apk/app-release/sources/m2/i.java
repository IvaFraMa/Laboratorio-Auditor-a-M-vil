package m2;
/* loaded from: classes.dex */
public final class i extends com.google.protobuf.g0 {
    private static final i DEFAULT_INSTANCE;
    public static final int FOUND_FIELD_NUMBER = 1;
    public static final int MISSING_FIELD_NUMBER = 2;
    private static volatile com.google.protobuf.o1 PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 4;
    public static final int TRANSACTION_FIELD_NUMBER = 3;
    private int bitField0_;
    private com.google.protobuf.f2 readTime_;
    private Object result_;
    private int resultCase_ = 0;
    private com.google.protobuf.n transaction_ = com.google.protobuf.n.f712d;

    static {
        i iVar = new i();
        DEFAULT_INSTANCE = iVar;
        com.google.protobuf.g0.t(i.class, iVar);
    }

    public static /* synthetic */ i v() {
        return DEFAULT_INSTANCE;
    }

    public static i w() {
        return DEFAULT_INSTANCE;
    }

    public final int A() {
        int i5 = this.resultCase_;
        if (i5 != 0) {
            if (i5 != 1) {
                return i5 != 2 ? 0 : 2;
            }
            return 1;
        }
        return 3;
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002Ȼ\u0000\u0003\n\u0004ဉ\u0000", new Object[]{"result_", "resultCase_", "bitField0_", s.class, "transaction_", "readTime_"});
                case 3:
                    return new i();
                case 4:
                    return new b(1);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (i.class) {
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

    public final s x() {
        return this.resultCase_ == 1 ? (s) this.result_ : s.y();
    }

    public final String y() {
        return this.resultCase_ == 2 ? (String) this.result_ : "";
    }

    public final com.google.protobuf.f2 z() {
        com.google.protobuf.f2 f2Var = this.readTime_;
        return f2Var == null ? com.google.protobuf.f2.x() : f2Var;
    }
}
