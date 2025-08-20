package m2;

import java.util.ArrayList;
/* loaded from: classes.dex */
public final class e1 extends com.google.protobuf.g0 {
    private static final e1 DEFAULT_INSTANCE;
    public static final int FILTERS_FIELD_NUMBER = 2;
    public static final int OP_FIELD_NUMBER = 1;
    private static volatile com.google.protobuf.o1 PARSER;
    private com.google.protobuf.n0 filters_ = com.google.protobuf.r1.f765f;
    private int op_;

    static {
        e1 e1Var = new e1();
        DEFAULT_INSTANCE = e1Var;
        com.google.protobuf.g0.t(e1.class, e1Var);
    }

    public static c1 A() {
        return (c1) DEFAULT_INSTANCE.i();
    }

    public static void v(e1 e1Var, d1 d1Var) {
        e1Var.getClass();
        e1Var.op_ = d1Var.a();
    }

    public static void w(e1 e1Var, ArrayList arrayList) {
        com.google.protobuf.n0 n0Var = e1Var.filters_;
        if (!((com.google.protobuf.c) n0Var).c) {
            e1Var.filters_ = com.google.protobuf.g0.p(n0Var);
        }
        com.google.protobuf.b.b(arrayList, e1Var.filters_);
    }

    public static e1 x() {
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\f\u0002\u001b", new Object[]{"op_", "filters_", n1.class});
                case 3:
                    return new e1();
                case 4:
                    return new com.google.protobuf.e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (e1.class) {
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

    public final com.google.protobuf.n0 y() {
        return this.filters_;
    }

    public final d1 z() {
        int i5 = this.op_;
        d1 d1Var = i5 != 0 ? i5 != 1 ? i5 != 2 ? null : d1.f1984f : d1.f1983e : d1.f1982d;
        return d1Var == null ? d1.f1985g : d1Var;
    }
}
