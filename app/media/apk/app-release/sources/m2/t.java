package m2;
/* loaded from: classes.dex */
public final class t extends com.google.protobuf.g0 {
    private static final t DEFAULT_INSTANCE;
    public static final int DOCUMENT_FIELD_NUMBER = 1;
    private static volatile com.google.protobuf.o1 PARSER = null;
    public static final int REMOVED_TARGET_IDS_FIELD_NUMBER = 6;
    public static final int TARGET_IDS_FIELD_NUMBER = 5;
    private int bitField0_;
    private s document_;
    private com.google.protobuf.m0 removedTargetIds_;
    private com.google.protobuf.m0 targetIds_;
    private int targetIdsMemoizedSerializedSize = -1;
    private int removedTargetIdsMemoizedSerializedSize = -1;

    static {
        t tVar = new t();
        DEFAULT_INSTANCE = tVar;
        com.google.protobuf.g0.t(t.class, tVar);
    }

    public t() {
        com.google.protobuf.k0 k0Var = com.google.protobuf.k0.f703f;
        this.targetIds_ = k0Var;
        this.removedTargetIds_ = k0Var;
    }

    public static /* synthetic */ t v() {
        return DEFAULT_INSTANCE;
    }

    public static t w() {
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0006\u0003\u0000\u0002\u0000\u0001ဉ\u0000\u0005'\u0006'", new Object[]{"bitField0_", "document_", "targetIds_", "removedTargetIds_"});
                case 3:
                    return new t();
                case 4:
                    return new b(5);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (t.class) {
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
        s sVar = this.document_;
        return sVar == null ? s.y() : sVar;
    }

    public final com.google.protobuf.m0 y() {
        return this.removedTargetIds_;
    }

    public final com.google.protobuf.m0 z() {
        return this.targetIds_;
    }
}
