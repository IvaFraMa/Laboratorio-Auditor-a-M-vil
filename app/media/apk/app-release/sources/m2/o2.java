package m2;
/* loaded from: classes.dex */
public final class o2 extends com.google.protobuf.g0 {
    public static final int COMMIT_TIME_FIELD_NUMBER = 4;
    private static final o2 DEFAULT_INSTANCE;
    private static volatile com.google.protobuf.o1 PARSER = null;
    public static final int STREAM_ID_FIELD_NUMBER = 1;
    public static final int STREAM_TOKEN_FIELD_NUMBER = 2;
    public static final int WRITE_RESULTS_FIELD_NUMBER = 3;
    private int bitField0_;
    private com.google.protobuf.f2 commitTime_;
    private String streamId_ = "";
    private com.google.protobuf.n streamToken_ = com.google.protobuf.n.f712d;
    private com.google.protobuf.n0 writeResults_ = com.google.protobuf.r1.f765f;

    static {
        o2 o2Var = new o2();
        DEFAULT_INSTANCE = o2Var;
        com.google.protobuf.g0.t(o2.class, o2Var);
    }

    public static /* synthetic */ o2 v() {
        return DEFAULT_INSTANCE;
    }

    public static o2 x() {
        return DEFAULT_INSTANCE;
    }

    public final int A() {
        return this.writeResults_.size();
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002\n\u0003\u001b\u0004ဉ\u0000", new Object[]{"bitField0_", "streamId_", "streamToken_", "writeResults_", p2.class, "commitTime_"});
                case 3:
                    return new o2();
                case 4:
                    return new b(18);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (o2.class) {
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

    public final com.google.protobuf.f2 w() {
        com.google.protobuf.f2 f2Var = this.commitTime_;
        return f2Var == null ? com.google.protobuf.f2.x() : f2Var;
    }

    public final com.google.protobuf.n y() {
        return this.streamToken_;
    }

    public final p2 z(int i5) {
        return (p2) this.writeResults_.get(i5);
    }
}
