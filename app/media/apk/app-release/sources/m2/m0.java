package m2;
/* loaded from: classes.dex */
public final class m0 extends com.google.protobuf.g0 {
    private static final m0 DEFAULT_INSTANCE;
    public static final int EXISTS_FIELD_NUMBER = 1;
    private static volatile com.google.protobuf.o1 PARSER = null;
    public static final int UPDATE_TIME_FIELD_NUMBER = 2;
    private int conditionTypeCase_ = 0;
    private Object conditionType_;

    static {
        m0 m0Var = new m0();
        DEFAULT_INSTANCE = m0Var;
        com.google.protobuf.g0.t(m0.class, m0Var);
    }

    public static l0 B() {
        return (l0) DEFAULT_INSTANCE.i();
    }

    public static void v(m0 m0Var, boolean z5) {
        m0Var.conditionTypeCase_ = 1;
        m0Var.conditionType_ = Boolean.valueOf(z5);
    }

    public static void w(m0 m0Var, com.google.protobuf.f2 f2Var) {
        m0Var.getClass();
        m0Var.conditionType_ = f2Var;
        m0Var.conditionTypeCase_ = 2;
    }

    public static m0 y() {
        return DEFAULT_INSTANCE;
    }

    public final com.google.protobuf.f2 A() {
        return this.conditionTypeCase_ == 2 ? (com.google.protobuf.f2) this.conditionType_ : com.google.protobuf.f2.x();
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001:\u0000\u0002<\u0000", new Object[]{"conditionType_", "conditionTypeCase_", com.google.protobuf.f2.class});
                case 3:
                    return new m0();
                case 4:
                    return new com.google.protobuf.e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (m0.class) {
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

    public final int x() {
        int i5 = this.conditionTypeCase_;
        if (i5 != 0) {
            if (i5 != 1) {
                return i5 != 2 ? 0 : 2;
            }
            return 1;
        }
        return 3;
    }

    public final boolean z() {
        if (this.conditionTypeCase_ == 1) {
            return ((Boolean) this.conditionType_).booleanValue();
        }
        return false;
    }
}
