package c2;

import com.google.protobuf.e0;
import com.google.protobuf.f0;
import com.google.protobuf.f2;
import com.google.protobuf.g0;
import com.google.protobuf.o1;
import com.google.protobuf.s1;
/* loaded from: classes.dex */
public final class i extends g0 {
    private static final i DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile o1 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 2;
    private int bitField0_;
    private String name_ = "";
    private f2 version_;

    static {
        i iVar = new i();
        DEFAULT_INSTANCE = iVar;
        g0.t(i.class, iVar);
    }

    public static h A() {
        return (h) DEFAULT_INSTANCE.i();
    }

    public static void v(i iVar, String str) {
        iVar.getClass();
        str.getClass();
        iVar.name_ = str;
    }

    public static void w(i iVar, f2 f2Var) {
        iVar.getClass();
        iVar.version_ = f2Var;
        iVar.bitField0_ |= 1;
    }

    public static i x() {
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
                    return new s1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"bitField0_", "name_", "version_"});
                case 3:
                    return new i();
                case 4:
                    return new e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (i.class) {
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
        return this.name_;
    }

    public final f2 z() {
        f2 f2Var = this.version_;
        return f2Var == null ? f2.x() : f2Var;
    }
}
