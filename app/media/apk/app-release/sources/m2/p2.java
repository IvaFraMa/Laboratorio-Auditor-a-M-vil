package m2;
/* loaded from: classes.dex */
public final class p2 extends com.google.protobuf.g0 {
    private static final p2 DEFAULT_INSTANCE;
    private static volatile com.google.protobuf.o1 PARSER = null;
    public static final int TRANSFORM_RESULTS_FIELD_NUMBER = 2;
    public static final int UPDATE_TIME_FIELD_NUMBER = 1;
    private int bitField0_;
    private com.google.protobuf.n0 transformResults_ = com.google.protobuf.r1.f765f;
    private com.google.protobuf.f2 updateTime_;

    static {
        p2 p2Var = new p2();
        DEFAULT_INSTANCE = p2Var;
        com.google.protobuf.g0.t(p2.class, p2Var);
    }

    public static /* synthetic */ p2 v() {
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b", new Object[]{"bitField0_", "updateTime_", "transformResults_", h2.class});
                case 3:
                    return new p2();
                case 4:
                    return new b(19);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (p2.class) {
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

    public final h2 w(int i5) {
        return (h2) this.transformResults_.get(i5);
    }

    public final int x() {
        return this.transformResults_.size();
    }

    public final com.google.protobuf.f2 y() {
        com.google.protobuf.f2 f2Var = this.updateTime_;
        return f2Var == null ? com.google.protobuf.f2.x() : f2Var;
    }
}
