package m2;
/* loaded from: classes.dex */
public final class t1 extends com.google.protobuf.g0 {
    private static final t1 DEFAULT_INSTANCE;
    public static final int FIELD_FIELD_NUMBER = 2;
    public static final int OP_FIELD_NUMBER = 1;
    private static volatile com.google.protobuf.o1 PARSER;
    private int op_;
    private int operandTypeCase_ = 0;
    private Object operandType_;

    static {
        t1 t1Var = new t1();
        DEFAULT_INSTANCE = t1Var;
        com.google.protobuf.g0.t(t1.class, t1Var);
    }

    public static r1 A() {
        return (r1) DEFAULT_INSTANCE.i();
    }

    public static void v(t1 t1Var, s1 s1Var) {
        t1Var.getClass();
        t1Var.op_ = s1Var.a();
    }

    public static void w(t1 t1Var, k1 k1Var) {
        t1Var.getClass();
        t1Var.operandType_ = k1Var;
        t1Var.operandTypeCase_ = 2;
    }

    public static t1 x() {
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002<\u0000", new Object[]{"operandType_", "operandTypeCase_", "op_", k1.class});
                case 3:
                    return new t1();
                case 4:
                    return new com.google.protobuf.e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (t1.class) {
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

    public final k1 y() {
        return this.operandTypeCase_ == 2 ? (k1) this.operandType_ : k1.w();
    }

    public final s1 z() {
        s1 b6 = s1.b(this.op_);
        return b6 == null ? s1.f2022i : b6;
    }
}
