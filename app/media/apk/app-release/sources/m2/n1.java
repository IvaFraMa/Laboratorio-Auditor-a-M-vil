package m2;
/* loaded from: classes.dex */
public final class n1 extends com.google.protobuf.g0 {
    public static final int COMPOSITE_FILTER_FIELD_NUMBER = 1;
    private static final n1 DEFAULT_INSTANCE;
    public static final int FIELD_FILTER_FIELD_NUMBER = 2;
    private static volatile com.google.protobuf.o1 PARSER = null;
    public static final int UNARY_FILTER_FIELD_NUMBER = 3;
    private int filterTypeCase_ = 0;
    private Object filterType_;

    static {
        n1 n1Var = new n1();
        DEFAULT_INSTANCE = n1Var;
        com.google.protobuf.g0.t(n1.class, n1Var);
    }

    public static l1 D() {
        return (l1) DEFAULT_INSTANCE.i();
    }

    public static void v(n1 n1Var, i1 i1Var) {
        n1Var.getClass();
        n1Var.filterType_ = i1Var;
        n1Var.filterTypeCase_ = 2;
    }

    public static void w(n1 n1Var, t1 t1Var) {
        n1Var.getClass();
        n1Var.filterType_ = t1Var;
        n1Var.filterTypeCase_ = 3;
    }

    public static void x(n1 n1Var, e1 e1Var) {
        n1Var.getClass();
        n1Var.filterType_ = e1Var;
        n1Var.filterTypeCase_ = 1;
    }

    public static n1 z() {
        return DEFAULT_INSTANCE;
    }

    public final i1 A() {
        return this.filterTypeCase_ == 2 ? (i1) this.filterType_ : i1.y();
    }

    public final m1 B() {
        int i5 = this.filterTypeCase_;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        return null;
                    }
                    return m1.f2012e;
                }
                return m1.f2011d;
            }
            return m1.c;
        }
        return m1.f2013f;
    }

    public final t1 C() {
        return this.filterTypeCase_ == 3 ? (t1) this.filterType_ : t1.x();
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"filterType_", "filterTypeCase_", e1.class, i1.class, t1.class});
                case 3:
                    return new n1();
                case 4:
                    return new com.google.protobuf.e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (n1.class) {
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

    public final e1 y() {
        return this.filterTypeCase_ == 1 ? (e1) this.filterType_ : e1.x();
    }
}
