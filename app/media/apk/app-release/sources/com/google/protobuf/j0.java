package com.google.protobuf;
/* loaded from: classes.dex */
public final class j0 extends g0 {
    private static final j0 DEFAULT_INSTANCE;
    private static volatile o1 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private long value_;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.protobuf.j0, com.google.protobuf.g0] */
    static {
        ?? g0Var = new g0();
        DEFAULT_INSTANCE = g0Var;
        g0.t(j0.class, g0Var);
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
                    return new s1(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0002", new Object[]{"value_"});
                case 3:
                    return new g0();
                case 4:
                    return new m2.b(21);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (j0.class) {
                            try {
                                o1Var = PARSER;
                                if (o1Var == null) {
                                    o1Var = new f0(DEFAULT_INSTANCE);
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
