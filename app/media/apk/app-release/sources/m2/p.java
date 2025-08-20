package m2;

import java.util.List;
/* loaded from: classes.dex */
public final class p extends com.google.protobuf.g0 {
    public static final int BEFORE_FIELD_NUMBER = 2;
    private static final p DEFAULT_INSTANCE;
    private static volatile com.google.protobuf.o1 PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
    private boolean before_;
    private com.google.protobuf.n0 values_ = com.google.protobuf.r1.f765f;

    static {
        p pVar = new p();
        DEFAULT_INSTANCE = pVar;
        com.google.protobuf.g0.t(p.class, pVar);
    }

    public static void v(p pVar, List list) {
        com.google.protobuf.n0 n0Var = pVar.values_;
        if (!((com.google.protobuf.c) n0Var).c) {
            pVar.values_ = com.google.protobuf.g0.p(n0Var);
        }
        com.google.protobuf.b.b(list, pVar.values_);
    }

    public static void w(p pVar, boolean z5) {
        pVar.before_ = z5;
    }

    public static p y() {
        return DEFAULT_INSTANCE;
    }

    public static o z() {
        return (o) DEFAULT_INSTANCE.i();
    }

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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0007", new Object[]{"values_", h2.class, "before_"});
                case 3:
                    return new p();
                case 4:
                    return new com.google.protobuf.e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (p.class) {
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

    public final boolean x() {
        return this.before_;
    }
}
