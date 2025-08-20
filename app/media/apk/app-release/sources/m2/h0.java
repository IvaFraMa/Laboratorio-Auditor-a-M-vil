package m2;
/* loaded from: classes.dex */
public final class h0 extends com.google.protobuf.g0 {
    private static final h0 DEFAULT_INSTANCE;
    public static final int DOCUMENT_CHANGE_FIELD_NUMBER = 3;
    public static final int DOCUMENT_DELETE_FIELD_NUMBER = 4;
    public static final int DOCUMENT_REMOVE_FIELD_NUMBER = 6;
    public static final int FILTER_FIELD_NUMBER = 5;
    private static volatile com.google.protobuf.o1 PARSER = null;
    public static final int TARGET_CHANGE_FIELD_NUMBER = 2;
    private int responseTypeCase_ = 0;
    private Object responseType_;

    static {
        h0 h0Var = new h0();
        DEFAULT_INSTANCE = h0Var;
        com.google.protobuf.g0.t(h0.class, h0Var);
    }

    public static /* synthetic */ h0 v() {
        return DEFAULT_INSTANCE;
    }

    public static h0 w() {
        return DEFAULT_INSTANCE;
    }

    public final c0 A() {
        return this.responseTypeCase_ == 5 ? (c0) this.responseType_ : c0.x();
    }

    public final int B() {
        int i5 = this.responseTypeCase_;
        if (i5 != 0) {
            if (i5 != 2) {
                if (i5 != 3) {
                    if (i5 != 4) {
                        if (i5 != 5) {
                            return i5 != 6 ? 0 : 4;
                        }
                        return 5;
                    }
                    return 3;
                }
                return 2;
            }
            return 1;
        }
        return 6;
    }

    public final c2 C() {
        return this.responseTypeCase_ == 2 ? (c2) this.responseType_ : c2.x();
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0005\u0001\u0000\u0002\u0006\u0005\u0000\u0000\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"responseType_", "responseTypeCase_", c2.class, t.class, u.class, c0.class, x.class});
                case 3:
                    return new h0();
                case 4:
                    return new b(10);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (h0.class) {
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

    public final t x() {
        return this.responseTypeCase_ == 3 ? (t) this.responseType_ : t.w();
    }

    public final u y() {
        return this.responseTypeCase_ == 4 ? (u) this.responseType_ : u.w();
    }

    public final x z() {
        return this.responseTypeCase_ == 6 ? (x) this.responseType_ : x.w();
    }
}
