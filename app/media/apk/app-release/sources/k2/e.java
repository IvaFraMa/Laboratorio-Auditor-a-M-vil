package k2;

import com.google.protobuf.e0;
import com.google.protobuf.f0;
import com.google.protobuf.g0;
import com.google.protobuf.o1;
import com.google.protobuf.s1;
/* loaded from: classes.dex */
public final class e extends g0 {
    public static final int ARRAY_CONFIG_FIELD_NUMBER = 3;
    private static final e DEFAULT_INSTANCE;
    public static final int FIELD_PATH_FIELD_NUMBER = 1;
    public static final int ORDER_FIELD_NUMBER = 2;
    private static volatile o1 PARSER;
    private Object valueMode_;
    private int valueModeCase_ = 0;
    private String fieldPath_ = "";

    static {
        e eVar = new e();
        DEFAULT_INSTANCE = eVar;
        g0.t(e.class, eVar);
    }

    public static c B() {
        return (c) DEFAULT_INSTANCE.i();
    }

    public static void v(e eVar, String str) {
        eVar.getClass();
        str.getClass();
        eVar.fieldPath_ = str;
    }

    public static void w(e eVar, d dVar) {
        eVar.getClass();
        eVar.valueMode_ = Integer.valueOf(dVar.a());
        eVar.valueModeCase_ = 2;
    }

    public static void x(e eVar) {
        b bVar = b.f1865d;
        eVar.getClass();
        eVar.valueMode_ = Integer.valueOf(bVar.a());
        eVar.valueModeCase_ = 3;
    }

    public final int A() {
        int i5 = this.valueModeCase_;
        if (i5 != 0) {
            if (i5 != 2) {
                return i5 != 3 ? 0 : 2;
            }
            return 1;
        }
        return 3;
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
                    return new s1(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002?\u0000\u0003?\u0000", new Object[]{"valueMode_", "valueModeCase_", "fieldPath_"});
                case 3:
                    return new e();
                case 4:
                    return new e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (e.class) {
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

    public final String y() {
        return this.fieldPath_;
    }

    public final d z() {
        int i5 = this.valueModeCase_;
        d dVar = d.f1868d;
        if (i5 == 2) {
            int intValue = ((Integer) this.valueMode_).intValue();
            if (intValue != 0) {
                dVar = intValue != 1 ? intValue != 2 ? null : d.f1870f : d.f1869e;
            }
            return dVar == null ? d.f1871g : dVar;
        }
        return dVar;
    }
}
