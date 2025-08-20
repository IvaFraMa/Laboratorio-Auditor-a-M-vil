package m2;
/* loaded from: classes.dex */
public final class k2 extends com.google.protobuf.g0 {
    public static final int CURRENT_DOCUMENT_FIELD_NUMBER = 4;
    private static final k2 DEFAULT_INSTANCE;
    public static final int DELETE_FIELD_NUMBER = 2;
    private static volatile com.google.protobuf.o1 PARSER = null;
    public static final int TRANSFORM_FIELD_NUMBER = 6;
    public static final int UPDATE_FIELD_NUMBER = 1;
    public static final int UPDATE_MASK_FIELD_NUMBER = 3;
    public static final int UPDATE_TRANSFORMS_FIELD_NUMBER = 7;
    public static final int VERIFY_FIELD_NUMBER = 5;
    private int bitField0_;
    private m0 currentDocument_;
    private Object operation_;
    private w updateMask_;
    private int operationCase_ = 0;
    private com.google.protobuf.n0 updateTransforms_ = com.google.protobuf.r1.f765f;

    static {
        k2 k2Var = new k2();
        DEFAULT_INSTANCE = k2Var;
        com.google.protobuf.g0.t(k2.class, k2Var);
    }

    public static void A(k2 k2Var, String str) {
        k2Var.getClass();
        str.getClass();
        k2Var.operationCase_ = 5;
        k2Var.operation_ = str;
    }

    public static i2 N() {
        return (i2) DEFAULT_INSTANCE.i();
    }

    public static i2 O(k2 k2Var) {
        com.google.protobuf.e0 i5 = DEFAULT_INSTANCE.i();
        if (!i5.c.equals(k2Var)) {
            i5.d();
            com.google.protobuf.e0.e(i5.f671d, k2Var);
        }
        return (i2) i5;
    }

    public static k2 P(byte[] bArr) {
        return (k2) com.google.protobuf.g0.r(DEFAULT_INSTANCE, bArr);
    }

    public static void v(k2 k2Var, w wVar) {
        k2Var.getClass();
        k2Var.updateMask_ = wVar;
        k2Var.bitField0_ |= 1;
    }

    public static void w(k2 k2Var, a0 a0Var) {
        k2Var.getClass();
        a0Var.getClass();
        com.google.protobuf.n0 n0Var = k2Var.updateTransforms_;
        if (!((com.google.protobuf.c) n0Var).c) {
            k2Var.updateTransforms_ = com.google.protobuf.g0.p(n0Var);
        }
        k2Var.updateTransforms_.add(a0Var);
    }

    public static void x(k2 k2Var, s sVar) {
        k2Var.getClass();
        k2Var.operation_ = sVar;
        k2Var.operationCase_ = 1;
    }

    public static void y(k2 k2Var, m0 m0Var) {
        k2Var.getClass();
        k2Var.currentDocument_ = m0Var;
        k2Var.bitField0_ |= 2;
    }

    public static void z(k2 k2Var, String str) {
        k2Var.getClass();
        str.getClass();
        k2Var.operationCase_ = 2;
        k2Var.operation_ = str;
    }

    public final m0 B() {
        m0 m0Var = this.currentDocument_;
        return m0Var == null ? m0.y() : m0Var;
    }

    public final String C() {
        return this.operationCase_ == 2 ? (String) this.operation_ : "";
    }

    public final j2 D() {
        int i5 = this.operationCase_;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 5) {
                        if (i5 != 6) {
                            return null;
                        }
                        return j2.f2008f;
                    }
                    return j2.f2007e;
                }
                return j2.f2006d;
            }
            return j2.c;
        }
        return j2.f2009g;
    }

    public final b0 E() {
        return this.operationCase_ == 6 ? (b0) this.operation_ : b0.w();
    }

    public final s F() {
        return this.operationCase_ == 1 ? (s) this.operation_ : s.y();
    }

    public final w G() {
        w wVar = this.updateMask_;
        return wVar == null ? w.w() : wVar;
    }

    public final com.google.protobuf.n0 H() {
        return this.updateTransforms_;
    }

    public final String I() {
        return this.operationCase_ == 5 ? (String) this.operation_ : "";
    }

    public final boolean J() {
        return (this.bitField0_ & 2) != 0;
    }

    public final boolean K() {
        return this.operationCase_ == 6;
    }

    public final boolean L() {
        return this.operationCase_ == 1;
    }

    public final boolean M() {
        return (this.bitField0_ & 1) != 0;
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001<\u0000\u0002Ȼ\u0000\u0003ဉ\u0000\u0004ဉ\u0001\u0005Ȼ\u0000\u0006<\u0000\u0007\u001b", new Object[]{"operation_", "operationCase_", "bitField0_", s.class, "updateMask_", "currentDocument_", b0.class, "updateTransforms_", a0.class});
                case 3:
                    return new k2();
                case 4:
                    return new com.google.protobuf.e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (k2.class) {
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
