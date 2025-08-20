package x2;

import com.google.protobuf.e;
import com.google.protobuf.f0;
import com.google.protobuf.g0;
import com.google.protobuf.n0;
import com.google.protobuf.o1;
import com.google.protobuf.r1;
import com.google.protobuf.s1;
import m2.b;
/* loaded from: classes.dex */
public final class a extends g0 {
    public static final int CODE_FIELD_NUMBER = 1;
    private static final a DEFAULT_INSTANCE;
    public static final int DETAILS_FIELD_NUMBER = 3;
    public static final int MESSAGE_FIELD_NUMBER = 2;
    private static volatile o1 PARSER;
    private int code_;
    private String message_ = "";
    private n0 details_ = r1.f765f;

    static {
        a aVar = new a();
        DEFAULT_INSTANCE = aVar;
        g0.t(a.class, aVar);
    }

    public static /* synthetic */ a v() {
        return DEFAULT_INSTANCE;
    }

    public static a x() {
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
                    return new s1(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u0004\u0002Ȉ\u0003\u001b", new Object[]{"code_", "message_", "details_", e.class});
                case 3:
                    return new a();
                case 4:
                    return new b(22);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (a.class) {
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

    public final int w() {
        return this.code_;
    }

    public final String y() {
        return this.message_;
    }
}
