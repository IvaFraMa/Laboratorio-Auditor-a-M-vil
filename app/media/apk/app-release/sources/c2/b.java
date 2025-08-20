package c2;

import com.google.protobuf.e0;
import com.google.protobuf.f0;
import com.google.protobuf.g0;
import com.google.protobuf.o1;
import com.google.protobuf.s1;
import m2.s;
/* loaded from: classes.dex */
public final class b extends g0 {
    private static final b DEFAULT_INSTANCE;
    public static final int DOCUMENT_FIELD_NUMBER = 2;
    public static final int HAS_COMMITTED_MUTATIONS_FIELD_NUMBER = 4;
    public static final int NO_DOCUMENT_FIELD_NUMBER = 1;
    private static volatile o1 PARSER = null;
    public static final int UNKNOWN_DOCUMENT_FIELD_NUMBER = 3;
    private int documentTypeCase_ = 0;
    private Object documentType_;
    private boolean hasCommittedMutations_;

    static {
        b bVar = new b();
        DEFAULT_INSTANCE = bVar;
        g0.t(b.class, bVar);
    }

    public static a E() {
        return (a) DEFAULT_INSTANCE.i();
    }

    public static b F(byte[] bArr) {
        return (b) g0.r(DEFAULT_INSTANCE, bArr);
    }

    public static void v(b bVar, boolean z5) {
        bVar.hasCommittedMutations_ = z5;
    }

    public static void w(b bVar, d dVar) {
        bVar.getClass();
        bVar.documentType_ = dVar;
        bVar.documentTypeCase_ = 1;
    }

    public static void x(b bVar, s sVar) {
        bVar.getClass();
        bVar.documentType_ = sVar;
        bVar.documentTypeCase_ = 2;
    }

    public static void y(b bVar, i iVar) {
        bVar.getClass();
        bVar.documentType_ = iVar;
        bVar.documentTypeCase_ = 3;
    }

    public final int A() {
        int i5 = this.documentTypeCase_;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 2) {
                    return i5 != 3 ? 0 : 3;
                }
                return 2;
            }
            return 1;
        }
        return 4;
    }

    public final boolean B() {
        return this.hasCommittedMutations_;
    }

    public final d C() {
        return this.documentTypeCase_ == 1 ? (d) this.documentType_ : d.x();
    }

    public final i D() {
        return this.documentTypeCase_ == 3 ? (i) this.documentType_ : i.x();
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
                    return new s1(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004\u0007", new Object[]{"documentType_", "documentTypeCase_", d.class, s.class, i.class, "hasCommittedMutations_"});
                case 3:
                    return new b();
                case 4:
                    return new e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (b.class) {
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

    public final s z() {
        return this.documentTypeCase_ == 2 ? (s) this.documentType_ : s.y();
    }
}
