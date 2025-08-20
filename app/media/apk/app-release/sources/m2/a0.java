package m2;
/* loaded from: classes.dex */
public final class a0 extends com.google.protobuf.g0 {
    public static final int APPEND_MISSING_ELEMENTS_FIELD_NUMBER = 6;
    private static final a0 DEFAULT_INSTANCE;
    public static final int FIELD_PATH_FIELD_NUMBER = 1;
    public static final int INCREMENT_FIELD_NUMBER = 3;
    public static final int MAXIMUM_FIELD_NUMBER = 4;
    public static final int MINIMUM_FIELD_NUMBER = 5;
    private static volatile com.google.protobuf.o1 PARSER = null;
    public static final int REMOVE_ALL_FROM_ARRAY_FIELD_NUMBER = 7;
    public static final int SET_TO_SERVER_VALUE_FIELD_NUMBER = 2;
    private Object transformType_;
    private int transformTypeCase_ = 0;
    private String fieldPath_ = "";

    static {
        a0 a0Var = new a0();
        DEFAULT_INSTANCE = a0Var;
        com.google.protobuf.g0.t(a0.class, a0Var);
    }

    public static y G() {
        return (y) DEFAULT_INSTANCE.i();
    }

    public static void v(a0 a0Var, e eVar) {
        a0Var.getClass();
        a0Var.transformType_ = eVar;
        a0Var.transformTypeCase_ = 6;
    }

    public static void w(a0 a0Var, String str) {
        a0Var.getClass();
        str.getClass();
        a0Var.fieldPath_ = str;
    }

    public static void x(a0 a0Var, e eVar) {
        a0Var.getClass();
        a0Var.transformType_ = eVar;
        a0Var.transformTypeCase_ = 7;
    }

    public static void y(a0 a0Var) {
        z zVar = z.f2025e;
        a0Var.getClass();
        a0Var.transformType_ = Integer.valueOf(zVar.a());
        a0Var.transformTypeCase_ = 2;
    }

    public static void z(a0 a0Var, h2 h2Var) {
        a0Var.getClass();
        h2Var.getClass();
        a0Var.transformType_ = h2Var;
        a0Var.transformTypeCase_ = 3;
    }

    public final e A() {
        return this.transformTypeCase_ == 6 ? (e) this.transformType_ : e.y();
    }

    public final String B() {
        return this.fieldPath_;
    }

    public final h2 C() {
        return this.transformTypeCase_ == 3 ? (h2) this.transformType_ : h2.J();
    }

    public final e D() {
        return this.transformTypeCase_ == 7 ? (e) this.transformType_ : e.y();
    }

    public final z E() {
        int i5 = this.transformTypeCase_;
        z zVar = z.f2024d;
        if (i5 == 2) {
            int intValue = ((Integer) this.transformType_).intValue();
            if (intValue != 0) {
                zVar = intValue != 1 ? null : z.f2025e;
            }
            return zVar == null ? z.f2026f : zVar;
        }
        return zVar;
    }

    public final int F() {
        int i5 = this.transformTypeCase_;
        if (i5 != 0) {
            switch (i5) {
                case 2:
                    return 1;
                case 3:
                    return 2;
                case 4:
                    return 3;
                case 5:
                    return 4;
                case 6:
                    return 5;
                case 7:
                    return 6;
                default:
                    return 0;
            }
        }
        return 7;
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001Ȉ\u0002?\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000", new Object[]{"transformType_", "transformTypeCase_", "fieldPath_", h2.class, h2.class, h2.class, e.class, e.class});
                case 3:
                    return new a0();
                case 4:
                    return new com.google.protobuf.e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (a0.class) {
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
