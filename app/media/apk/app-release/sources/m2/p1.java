package m2;
/* loaded from: classes.dex */
public final class p1 extends com.google.protobuf.g0 {
    private static final p1 DEFAULT_INSTANCE;
    public static final int DIRECTION_FIELD_NUMBER = 2;
    public static final int FIELD_FIELD_NUMBER = 1;
    private static volatile com.google.protobuf.o1 PARSER;
    private int bitField0_;
    private int direction_;
    private k1 field_;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.protobuf.g0, m2.p1] */
    static {
        ?? g0Var = new com.google.protobuf.g0();
        DEFAULT_INSTANCE = g0Var;
        com.google.protobuf.g0.t(p1.class, g0Var);
    }

    public static void v(p1 p1Var, k1 k1Var) {
        p1Var.getClass();
        p1Var.field_ = k1Var;
        p1Var.bitField0_ |= 1;
    }

    public static void w(p1 p1Var, f1 f1Var) {
        p1Var.getClass();
        p1Var.direction_ = f1Var.a();
    }

    public static o1 z() {
        return (o1) DEFAULT_INSTANCE.i();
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f", new Object[]{"bitField0_", "field_", "direction_"});
                case 3:
                    return new com.google.protobuf.g0();
                case 4:
                    return new com.google.protobuf.e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (p1.class) {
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

    public final f1 x() {
        int i5 = this.direction_;
        f1 f1Var = i5 != 0 ? i5 != 1 ? i5 != 2 ? null : f1.f1990f : f1.f1989e : f1.f1988d;
        return f1Var == null ? f1.f1991g : f1Var;
    }

    public final k1 y() {
        k1 k1Var = this.field_;
        return k1Var == null ? k1.w() : k1Var;
    }
}
