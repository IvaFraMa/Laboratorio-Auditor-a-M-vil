package m2;
/* loaded from: classes.dex */
public final class n2 extends com.google.protobuf.g0 {
    public static final int DATABASE_FIELD_NUMBER = 1;
    private static final n2 DEFAULT_INSTANCE;
    public static final int LABELS_FIELD_NUMBER = 5;
    private static volatile com.google.protobuf.o1 PARSER = null;
    public static final int STREAM_ID_FIELD_NUMBER = 2;
    public static final int STREAM_TOKEN_FIELD_NUMBER = 4;
    public static final int WRITES_FIELD_NUMBER = 3;
    private com.google.protobuf.d1 labels_ = com.google.protobuf.d1.f670d;
    private String database_ = "";
    private String streamId_ = "";
    private com.google.protobuf.n0 writes_ = com.google.protobuf.r1.f765f;
    private com.google.protobuf.n streamToken_ = com.google.protobuf.n.f712d;

    static {
        n2 n2Var = new n2();
        DEFAULT_INSTANCE = n2Var;
        com.google.protobuf.g0.t(n2.class, n2Var);
    }

    public static void v(n2 n2Var, String str) {
        n2Var.getClass();
        str.getClass();
        n2Var.database_ = str;
    }

    public static void w(n2 n2Var, com.google.protobuf.n nVar) {
        n2Var.getClass();
        nVar.getClass();
        n2Var.streamToken_ = nVar;
    }

    public static void x(n2 n2Var, k2 k2Var) {
        n2Var.getClass();
        com.google.protobuf.n0 n0Var = n2Var.writes_;
        if (!((com.google.protobuf.c) n0Var).c) {
            n2Var.writes_ = com.google.protobuf.g0.p(n0Var);
        }
        n2Var.writes_.add(k2Var);
    }

    public static n2 y() {
        return DEFAULT_INSTANCE;
    }

    public static l2 z() {
        return (l2) DEFAULT_INSTANCE.i();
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0001\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003\u001b\u0004\n\u00052", new Object[]{"database_", "streamId_", "writes_", k2.class, "streamToken_", "labels_", m2.f2015a});
                case 3:
                    return new n2();
                case 4:
                    return new com.google.protobuf.e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (n2.class) {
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
