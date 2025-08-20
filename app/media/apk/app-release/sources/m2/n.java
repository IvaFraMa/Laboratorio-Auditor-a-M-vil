package m2;
/* loaded from: classes.dex */
public final class n extends com.google.protobuf.g0 {
    public static final int COMMIT_TIME_FIELD_NUMBER = 2;
    private static final n DEFAULT_INSTANCE;
    private static volatile com.google.protobuf.o1 PARSER = null;
    public static final int WRITE_RESULTS_FIELD_NUMBER = 1;
    private int bitField0_;
    private com.google.protobuf.f2 commitTime_;
    private com.google.protobuf.n0 writeResults_ = com.google.protobuf.r1.f765f;

    static {
        n nVar = new n();
        DEFAULT_INSTANCE = nVar;
        com.google.protobuf.g0.t(n.class, nVar);
    }

    public static /* synthetic */ n v() {
        return DEFAULT_INSTANCE;
    }

    public static n x() {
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"bitField0_", "writeResults_", p2.class, "commitTime_"});
                case 3:
                    return new n();
                case 4:
                    return new b(4);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (n.class) {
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

    public final p2 y(int i5) {
        return (p2) this.writeResults_.get(i5);
    }

    public final int z() {
        return this.writeResults_.size();
    }
}
