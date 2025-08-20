package m2;
/* loaded from: classes.dex */
public final class h2 extends com.google.protobuf.g0 {
    public static final int ARRAY_VALUE_FIELD_NUMBER = 9;
    public static final int BOOLEAN_VALUE_FIELD_NUMBER = 1;
    public static final int BYTES_VALUE_FIELD_NUMBER = 18;
    private static final h2 DEFAULT_INSTANCE;
    public static final int DOUBLE_VALUE_FIELD_NUMBER = 3;
    public static final int GEO_POINT_VALUE_FIELD_NUMBER = 8;
    public static final int INTEGER_VALUE_FIELD_NUMBER = 2;
    public static final int MAP_VALUE_FIELD_NUMBER = 6;
    public static final int NULL_VALUE_FIELD_NUMBER = 11;
    private static volatile com.google.protobuf.o1 PARSER = null;
    public static final int REFERENCE_VALUE_FIELD_NUMBER = 5;
    public static final int STRING_VALUE_FIELD_NUMBER = 17;
    public static final int TIMESTAMP_VALUE_FIELD_NUMBER = 10;
    private int valueTypeCase_ = 0;
    private Object valueType_;

    static {
        h2 h2Var = new h2();
        DEFAULT_INSTANCE = h2Var;
        com.google.protobuf.g0.t(h2.class, h2Var);
    }

    public static void A(e eVar, h2 h2Var) {
        h2Var.getClass();
        eVar.getClass();
        h2Var.valueType_ = eVar;
        h2Var.valueTypeCase_ = 9;
    }

    public static void B(h2 h2Var, k0 k0Var) {
        h2Var.getClass();
        k0Var.getClass();
        h2Var.valueType_ = k0Var;
        h2Var.valueTypeCase_ = 6;
    }

    public static void C(h2 h2Var) {
        com.google.protobuf.n1 n1Var = com.google.protobuf.n1.f714d;
        h2Var.getClass();
        h2Var.valueType_ = Integer.valueOf(n1Var.a());
        h2Var.valueTypeCase_ = 11;
    }

    public static void D(h2 h2Var, boolean z5) {
        h2Var.valueTypeCase_ = 1;
        h2Var.valueType_ = Boolean.valueOf(z5);
    }

    public static void E(h2 h2Var, long j5) {
        h2Var.valueTypeCase_ = 2;
        h2Var.valueType_ = Long.valueOf(j5);
    }

    public static void F(h2 h2Var, double d6) {
        h2Var.valueTypeCase_ = 3;
        h2Var.valueType_ = Double.valueOf(d6);
    }

    public static h2 J() {
        return DEFAULT_INSTANCE;
    }

    public static g2 S() {
        return (g2) DEFAULT_INSTANCE.i();
    }

    public static void v(h2 h2Var, com.google.protobuf.f2 f2Var) {
        h2Var.getClass();
        h2Var.valueType_ = f2Var;
        h2Var.valueTypeCase_ = 10;
    }

    public static void w(h2 h2Var, String str) {
        h2Var.getClass();
        str.getClass();
        h2Var.valueTypeCase_ = 17;
        h2Var.valueType_ = str;
    }

    public static void x(h2 h2Var, com.google.protobuf.n nVar) {
        h2Var.getClass();
        nVar.getClass();
        h2Var.valueTypeCase_ = 18;
        h2Var.valueType_ = nVar;
    }

    public static void y(h2 h2Var, String str) {
        h2Var.getClass();
        str.getClass();
        h2Var.valueTypeCase_ = 5;
        h2Var.valueType_ = str;
    }

    public static void z(h2 h2Var, y2.b bVar) {
        h2Var.getClass();
        h2Var.valueType_ = bVar;
        h2Var.valueTypeCase_ = 8;
    }

    public final e G() {
        return this.valueTypeCase_ == 9 ? (e) this.valueType_ : e.y();
    }

    public final boolean H() {
        if (this.valueTypeCase_ == 1) {
            return ((Boolean) this.valueType_).booleanValue();
        }
        return false;
    }

    public final com.google.protobuf.n I() {
        return this.valueTypeCase_ == 18 ? (com.google.protobuf.n) this.valueType_ : com.google.protobuf.n.f712d;
    }

    public final double K() {
        if (this.valueTypeCase_ == 3) {
            return ((Double) this.valueType_).doubleValue();
        }
        return 0.0d;
    }

    public final y2.b L() {
        return this.valueTypeCase_ == 8 ? (y2.b) this.valueType_ : y2.b.x();
    }

    public final long M() {
        if (this.valueTypeCase_ == 2) {
            return ((Long) this.valueType_).longValue();
        }
        return 0L;
    }

    public final k0 N() {
        return this.valueTypeCase_ == 6 ? (k0) this.valueType_ : k0.w();
    }

    public final String O() {
        return this.valueTypeCase_ == 5 ? (String) this.valueType_ : "";
    }

    public final String P() {
        return this.valueTypeCase_ == 17 ? (String) this.valueType_ : "";
    }

    public final com.google.protobuf.f2 Q() {
        return this.valueTypeCase_ == 10 ? (com.google.protobuf.f2) this.valueType_ : com.google.protobuf.f2.x();
    }

    public final int R() {
        int i5 = this.valueTypeCase_;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 != 5) {
                            if (i5 != 6) {
                                if (i5 != 17) {
                                    if (i5 != 18) {
                                        switch (i5) {
                                            case 8:
                                                return 9;
                                            case ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                                                return 10;
                                            case TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                                                return 5;
                                            case 11:
                                                return 1;
                                            default:
                                                return 0;
                                        }
                                    }
                                    return 7;
                                }
                                return 6;
                            }
                            return 11;
                        }
                        return 8;
                    }
                    return 4;
                }
                return 3;
            }
            return 2;
        }
        return 12;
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u000b\u0001\u0000\u0001\u0012\u000b\u0000\u0000\u0000\u0001:\u0000\u00025\u0000\u00033\u0000\u0005Ȼ\u0000\u0006<\u0000\b<\u0000\t<\u0000\n<\u0000\u000b?\u0000\u0011Ȼ\u0000\u0012=\u0000", new Object[]{"valueType_", "valueTypeCase_", k0.class, y2.b.class, e.class, com.google.protobuf.f2.class});
                case 3:
                    return new h2();
                case 4:
                    return new com.google.protobuf.e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (h2.class) {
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
