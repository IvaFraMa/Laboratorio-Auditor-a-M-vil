package m2;
/* loaded from: classes.dex */
public final class w extends com.google.protobuf.g0 {
    private static final w DEFAULT_INSTANCE;
    public static final int FIELD_PATHS_FIELD_NUMBER = 1;
    private static volatile com.google.protobuf.o1 PARSER;
    private com.google.protobuf.n0 fieldPaths_ = com.google.protobuf.r1.f765f;

    static {
        w wVar = new w();
        DEFAULT_INSTANCE = wVar;
        com.google.protobuf.g0.t(w.class, wVar);
    }

    public static void v(w wVar, String str) {
        wVar.getClass();
        str.getClass();
        com.google.protobuf.n0 n0Var = wVar.fieldPaths_;
        if (!((com.google.protobuf.c) n0Var).c) {
            wVar.fieldPaths_ = com.google.protobuf.g0.p(n0Var);
        }
        wVar.fieldPaths_.add(str);
    }

    public static w w() {
        return DEFAULT_INSTANCE;
    }

    public static v z() {
        return (v) DEFAULT_INSTANCE.i();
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"fieldPaths_"});
                case 3:
                    return new w();
                case 4:
                    return new com.google.protobuf.e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (w.class) {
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

    public final String x(int i5) {
        return (String) this.fieldPaths_.get(i5);
    }

    public final int y() {
        return this.fieldPaths_.size();
    }
}
