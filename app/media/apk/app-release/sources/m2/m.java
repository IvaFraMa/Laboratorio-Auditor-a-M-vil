package m2;
/* loaded from: classes.dex */
public final class m extends com.google.protobuf.g0 {
    public static final int DATABASE_FIELD_NUMBER = 1;
    private static final m DEFAULT_INSTANCE;
    private static volatile com.google.protobuf.o1 PARSER = null;
    public static final int TRANSACTION_FIELD_NUMBER = 3;
    public static final int WRITES_FIELD_NUMBER = 2;
    private String database_ = "";
    private com.google.protobuf.n0 writes_ = com.google.protobuf.r1.f765f;
    private com.google.protobuf.n transaction_ = com.google.protobuf.n.f712d;

    static {
        m mVar = new m();
        DEFAULT_INSTANCE = mVar;
        com.google.protobuf.g0.t(m.class, mVar);
    }

    public static void v(m mVar, String str) {
        mVar.getClass();
        str.getClass();
        mVar.database_ = str;
    }

    public static void w(m mVar, k2 k2Var) {
        mVar.getClass();
        com.google.protobuf.n0 n0Var = mVar.writes_;
        if (!((com.google.protobuf.c) n0Var).c) {
            mVar.writes_ = com.google.protobuf.g0.p(n0Var);
        }
        mVar.writes_.add(k2Var);
    }

    public static m x() {
        return DEFAULT_INSTANCE;
    }

    public static l y() {
        return (l) DEFAULT_INSTANCE.i();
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\u001b\u0003\n", new Object[]{"database_", "writes_", k2.class, "transaction_"});
                case 3:
                    return new m();
                case 4:
                    return new com.google.protobuf.e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (m.class) {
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
