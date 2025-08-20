package m2;

import java.util.List;
/* loaded from: classes.dex */
public final class e extends com.google.protobuf.g0 implements f {
    private static final e DEFAULT_INSTANCE;
    private static volatile com.google.protobuf.o1 PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
    private com.google.protobuf.n0 values_ = com.google.protobuf.r1.f765f;

    static {
        e eVar = new e();
        DEFAULT_INSTANCE = eVar;
        com.google.protobuf.g0.t(e.class, eVar);
    }

    public static d B() {
        return (d) DEFAULT_INSTANCE.i();
    }

    public static void v(e eVar, h2 h2Var) {
        eVar.getClass();
        h2Var.getClass();
        com.google.protobuf.n0 n0Var = eVar.values_;
        if (!((com.google.protobuf.c) n0Var).c) {
            eVar.values_ = com.google.protobuf.g0.p(n0Var);
        }
        eVar.values_.add(h2Var);
    }

    public static void w(e eVar, List list) {
        com.google.protobuf.n0 n0Var = eVar.values_;
        if (!((com.google.protobuf.c) n0Var).c) {
            eVar.values_ = com.google.protobuf.g0.p(n0Var);
        }
        com.google.protobuf.b.b(list, eVar.values_);
    }

    public static void x(e eVar, int i5) {
        com.google.protobuf.n0 n0Var = eVar.values_;
        if (!((com.google.protobuf.c) n0Var).c) {
            eVar.values_ = com.google.protobuf.g0.p(n0Var);
        }
        eVar.values_.remove(i5);
    }

    public static e y() {
        return DEFAULT_INSTANCE;
    }

    public final int A() {
        return this.values_.size();
    }

    @Override // m2.f
    public final List a() {
        return this.values_;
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"values_", h2.class});
                case 3:
                    return new e();
                case 4:
                    return new com.google.protobuf.e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (e.class) {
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

    public final h2 z(int i5) {
        return (h2) this.values_.get(i5);
    }
}
