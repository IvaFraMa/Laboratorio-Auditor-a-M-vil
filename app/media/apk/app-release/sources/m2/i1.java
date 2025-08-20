package m2;
/* loaded from: classes.dex */
public final class i1 extends com.google.protobuf.g0 {
    private static final i1 DEFAULT_INSTANCE;
    public static final int FIELD_FIELD_NUMBER = 1;
    public static final int OP_FIELD_NUMBER = 2;
    private static volatile com.google.protobuf.o1 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 3;
    private int bitField0_;
    private k1 field_;
    private int op_;
    private h2 value_;

    /* JADX WARN: Type inference failed for: r0v0, types: [m2.i1, com.google.protobuf.g0] */
    static {
        ?? g0Var = new com.google.protobuf.g0();
        DEFAULT_INSTANCE = g0Var;
        com.google.protobuf.g0.t(i1.class, g0Var);
    }

    public static g1 C() {
        return (g1) DEFAULT_INSTANCE.i();
    }

    public static void v(i1 i1Var, k1 k1Var) {
        i1Var.getClass();
        i1Var.field_ = k1Var;
        i1Var.bitField0_ |= 1;
    }

    public static void w(i1 i1Var, h1 h1Var) {
        i1Var.getClass();
        i1Var.op_ = h1Var.a();
    }

    public static void x(i1 i1Var, h2 h2Var) {
        i1Var.getClass();
        h2Var.getClass();
        i1Var.value_ = h2Var;
        i1Var.bitField0_ |= 2;
    }

    public static i1 y() {
        return DEFAULT_INSTANCE;
    }

    public final h1 A() {
        h1 b6 = h1.b(this.op_);
        return b6 == null ? h1.f2004o : b6;
    }

    public final h2 B() {
        h2 h2Var = this.value_;
        return h2Var == null ? h2.J() : h2Var;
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003ဉ\u0001", new Object[]{"bitField0_", "field_", "op_", "value_"});
                case 3:
                    return new com.google.protobuf.g0();
                case 4:
                    return new com.google.protobuf.e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (i1.class) {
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

    public final k1 z() {
        k1 k1Var = this.field_;
        return k1Var == null ? k1.w() : k1Var;
    }
}
