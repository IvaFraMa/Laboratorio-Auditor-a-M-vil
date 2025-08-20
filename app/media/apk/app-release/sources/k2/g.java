package k2;

import com.google.protobuf.e0;
import com.google.protobuf.f0;
import com.google.protobuf.g0;
import com.google.protobuf.n0;
import com.google.protobuf.o1;
import com.google.protobuf.r1;
import com.google.protobuf.s1;
/* loaded from: classes.dex */
public final class g extends g0 {
    private static final g DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 3;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile o1 PARSER = null;
    public static final int QUERY_SCOPE_FIELD_NUMBER = 2;
    public static final int STATE_FIELD_NUMBER = 4;
    private int queryScope_;
    private int state_;
    private String name_ = "";
    private n0 fields_ = r1.f765f;

    static {
        g gVar = new g();
        DEFAULT_INSTANCE = gVar;
        g0.t(g.class, gVar);
    }

    public static void v(g gVar) {
        f fVar = f.f1873d;
        gVar.getClass();
        gVar.queryScope_ = fVar.a();
    }

    public static void w(g gVar, e eVar) {
        gVar.getClass();
        n0 n0Var = gVar.fields_;
        if (!((com.google.protobuf.c) n0Var).c) {
            gVar.fields_ = g0.p(n0Var);
        }
        gVar.fields_.add(eVar);
    }

    public static a y() {
        return (a) DEFAULT_INSTANCE.i();
    }

    public static g z(byte[] bArr) {
        return (g) g0.r(DEFAULT_INSTANCE, bArr);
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
                    return new s1(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002\f\u0003\u001b\u0004\f", new Object[]{"name_", "queryScope_", "fields_", e.class, "state_"});
                case 3:
                    return new g();
                case 4:
                    return new e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (g.class) {
                            try {
                                o1Var = PARSER;
                                if (o1Var == null) {
                                    o1Var = new f0(DEFAULT_INSTANCE);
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

    public final n0 x() {
        return this.fields_;
    }
}
