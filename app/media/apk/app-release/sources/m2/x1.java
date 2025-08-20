package m2;
/* loaded from: classes.dex */
public final class x1 extends com.google.protobuf.g0 {
    private static final x1 DEFAULT_INSTANCE;
    public static final int DOCUMENTS_FIELD_NUMBER = 2;
    private static volatile com.google.protobuf.o1 PARSER;
    private com.google.protobuf.n0 documents_ = com.google.protobuf.r1.f765f;

    static {
        x1 x1Var = new x1();
        DEFAULT_INSTANCE = x1Var;
        com.google.protobuf.g0.t(x1.class, x1Var);
    }

    public static void v(x1 x1Var, String str) {
        x1Var.getClass();
        str.getClass();
        com.google.protobuf.n0 n0Var = x1Var.documents_;
        if (!((com.google.protobuf.c) n0Var).c) {
            x1Var.documents_ = com.google.protobuf.g0.p(n0Var);
        }
        x1Var.documents_.add(str);
    }

    public static x1 w() {
        return DEFAULT_INSTANCE;
    }

    public static w1 z() {
        return (w1) DEFAULT_INSTANCE.i();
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0001\u0000\u0002Ț", new Object[]{"documents_"});
                case 3:
                    return new x1();
                case 4:
                    return new com.google.protobuf.e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (x1.class) {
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

    public final String x() {
        return (String) this.documents_.get(0);
    }

    public final int y() {
        return this.documents_.size();
    }
}
