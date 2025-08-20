package m2;

import java.util.Collections;
import java.util.Map;
/* loaded from: classes.dex */
public final class c extends com.google.protobuf.g0 {
    public static final int AGGREGATE_FIELDS_FIELD_NUMBER = 2;
    private static final c DEFAULT_INSTANCE;
    private static volatile com.google.protobuf.o1 PARSER;
    private com.google.protobuf.d1 aggregateFields_ = com.google.protobuf.d1.f670d;

    static {
        c cVar = new c();
        DEFAULT_INSTANCE = cVar;
        com.google.protobuf.g0.t(c.class, cVar);
    }

    public static /* synthetic */ c v() {
        return DEFAULT_INSTANCE;
    }

    public static c x() {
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0001\u0000\u0000\u00022", new Object[]{"aggregateFields_", a.f1966a});
                case 3:
                    return new c();
                case 4:
                    return new b(0);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (c.class) {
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

    public final Map w() {
        return Collections.unmodifiableMap(this.aggregateFields_);
    }
}
