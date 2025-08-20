package m2;

import java.util.Collections;
import java.util.Map;
/* loaded from: classes.dex */
public final class s extends com.google.protobuf.g0 {
    public static final int CREATE_TIME_FIELD_NUMBER = 3;
    private static final s DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile com.google.protobuf.o1 PARSER = null;
    public static final int UPDATE_TIME_FIELD_NUMBER = 4;
    private int bitField0_;
    private com.google.protobuf.f2 createTime_;
    private com.google.protobuf.d1 fields_ = com.google.protobuf.d1.f670d;
    private String name_ = "";
    private com.google.protobuf.f2 updateTime_;

    static {
        s sVar = new s();
        DEFAULT_INSTANCE = sVar;
        com.google.protobuf.g0.t(s.class, sVar);
    }

    public static q C() {
        return (q) DEFAULT_INSTANCE.i();
    }

    public static void v(s sVar, String str) {
        sVar.getClass();
        str.getClass();
        sVar.name_ = str;
    }

    public static com.google.protobuf.d1 w(s sVar) {
        com.google.protobuf.d1 d1Var = sVar.fields_;
        if (!d1Var.c) {
            sVar.fields_ = d1Var.c();
        }
        return sVar.fields_;
    }

    public static void x(s sVar, com.google.protobuf.f2 f2Var) {
        sVar.getClass();
        sVar.updateTime_ = f2Var;
        sVar.bitField0_ |= 2;
    }

    public static s y() {
        return DEFAULT_INSTANCE;
    }

    public final String A() {
        return this.name_;
    }

    public final com.google.protobuf.f2 B() {
        com.google.protobuf.f2 f2Var = this.updateTime_;
        return f2Var == null ? com.google.protobuf.f2.x() : f2Var;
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
                    return new com.google.protobuf.s1(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0001\u0000\u0000\u0001Ȉ\u00022\u0003ဉ\u0000\u0004ဉ\u0001", new Object[]{"bitField0_", "name_", "fields_", r.f2016a, "createTime_", "updateTime_"});
                case 3:
                    return new s();
                case 4:
                    return new com.google.protobuf.e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    com.google.protobuf.o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (s.class) {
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

    public final Map z() {
        return Collections.unmodifiableMap(this.fields_);
    }
}
