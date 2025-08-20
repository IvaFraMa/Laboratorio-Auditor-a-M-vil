package m2;

import java.util.Collections;
import java.util.Map;
/* loaded from: classes.dex */
public final class k0 extends com.google.protobuf.g0 {
    private static final k0 DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 1;
    private static volatile com.google.protobuf.o1 PARSER;
    private com.google.protobuf.d1 fields_ = com.google.protobuf.d1.f670d;

    static {
        k0 k0Var = new k0();
        DEFAULT_INSTANCE = k0Var;
        com.google.protobuf.g0.t(k0.class, k0Var);
    }

    public static i0 B() {
        return (i0) DEFAULT_INSTANCE.i();
    }

    public static com.google.protobuf.d1 v(k0 k0Var) {
        com.google.protobuf.d1 d1Var = k0Var.fields_;
        if (!d1Var.c) {
            k0Var.fields_ = d1Var.c();
        }
        return k0Var.fields_;
    }

    public static k0 w() {
        return DEFAULT_INSTANCE;
    }

    public final h2 A(String str) {
        str.getClass();
        com.google.protobuf.d1 d1Var = this.fields_;
        if (d1Var.containsKey(str)) {
            return (h2) d1Var.get(str);
        }
        throw new IllegalArgumentException();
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"fields_", j0.f2005a});
                case 3:
                    return new k0();
                case 4:
                    return new com.google.protobuf.e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (k0.class) {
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
        return this.fields_.size();
    }

    public final Map y() {
        return Collections.unmodifiableMap(this.fields_);
    }

    public final h2 z(String str) {
        str.getClass();
        com.google.protobuf.d1 d1Var = this.fields_;
        if (d1Var.containsKey(str)) {
            return (h2) d1Var.get(str);
        }
        return null;
    }
}
