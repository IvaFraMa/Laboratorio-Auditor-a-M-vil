package m2;
/* loaded from: classes.dex */
public final class k extends com.google.protobuf.g0 {
    public static final int BITS_FIELD_NUMBER = 1;
    private static final k DEFAULT_INSTANCE;
    public static final int HASH_COUNT_FIELD_NUMBER = 2;
    private static volatile com.google.protobuf.o1 PARSER;
    private int bitField0_;
    private j bits_;
    private int hashCount_;

    /* JADX WARN: Type inference failed for: r0v0, types: [m2.k, com.google.protobuf.g0] */
    static {
        ?? g0Var = new com.google.protobuf.g0();
        DEFAULT_INSTANCE = g0Var;
        com.google.protobuf.g0.t(k.class, g0Var);
    }

    public static k x() {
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0004", new Object[]{"bitField0_", "bits_", "hashCount_"});
                case 3:
                    return new com.google.protobuf.g0();
                case 4:
                    return new b(3);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (k.class) {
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

    public final j w() {
        j jVar = this.bits_;
        return jVar == null ? j.x() : jVar;
    }

    public final int y() {
        return this.hashCount_;
    }

    public final boolean z() {
        return (this.bitField0_ & 1) != 0;
    }
}
