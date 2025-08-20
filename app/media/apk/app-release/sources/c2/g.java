package c2;

import com.google.protobuf.e0;
import com.google.protobuf.f0;
import com.google.protobuf.f2;
import com.google.protobuf.g0;
import com.google.protobuf.n;
import com.google.protobuf.o1;
import com.google.protobuf.s1;
import m2.x1;
import m2.z1;
/* loaded from: classes.dex */
public final class g extends g0 {
    private static final g DEFAULT_INSTANCE;
    public static final int DOCUMENTS_FIELD_NUMBER = 6;
    public static final int LAST_LIMBO_FREE_SNAPSHOT_VERSION_FIELD_NUMBER = 7;
    public static final int LAST_LISTEN_SEQUENCE_NUMBER_FIELD_NUMBER = 4;
    private static volatile o1 PARSER = null;
    public static final int QUERY_FIELD_NUMBER = 5;
    public static final int RESUME_TOKEN_FIELD_NUMBER = 3;
    public static final int SNAPSHOT_VERSION_FIELD_NUMBER = 2;
    public static final int TARGET_ID_FIELD_NUMBER = 1;
    private int bitField0_;
    private f2 lastLimboFreeSnapshotVersion_;
    private long lastListenSequenceNumber_;
    private f2 snapshotVersion_;
    private int targetId_;
    private Object targetType_;
    private int targetTypeCase_ = 0;
    private n resumeToken_ = n.f712d;

    static {
        g gVar = new g();
        DEFAULT_INSTANCE = gVar;
        g0.t(g.class, gVar);
    }

    public static void A(g gVar, f2 f2Var) {
        gVar.getClass();
        gVar.snapshotVersion_ = f2Var;
        gVar.bitField0_ |= 1;
    }

    public static void B(g gVar, n nVar) {
        gVar.getClass();
        nVar.getClass();
        gVar.resumeToken_ = nVar;
    }

    public static void C(g gVar, long j5) {
        gVar.lastListenSequenceNumber_ = j5;
    }

    public static e L() {
        return (e) DEFAULT_INSTANCE.i();
    }

    public static g M(byte[] bArr) {
        return (g) g0.r(DEFAULT_INSTANCE, bArr);
    }

    public static void v(g gVar, z1 z1Var) {
        gVar.getClass();
        gVar.targetType_ = z1Var;
        gVar.targetTypeCase_ = 5;
    }

    public static void w(g gVar, x1 x1Var) {
        gVar.getClass();
        gVar.targetType_ = x1Var;
        gVar.targetTypeCase_ = 6;
    }

    public static void x(g gVar, f2 f2Var) {
        gVar.getClass();
        gVar.lastLimboFreeSnapshotVersion_ = f2Var;
        gVar.bitField0_ |= 2;
    }

    public static void y(g gVar) {
        gVar.lastLimboFreeSnapshotVersion_ = null;
        gVar.bitField0_ &= -3;
    }

    public static void z(g gVar, int i5) {
        gVar.targetId_ = i5;
    }

    public final x1 D() {
        return this.targetTypeCase_ == 6 ? (x1) this.targetType_ : x1.w();
    }

    public final f2 E() {
        f2 f2Var = this.lastLimboFreeSnapshotVersion_;
        return f2Var == null ? f2.x() : f2Var;
    }

    public final long F() {
        return this.lastListenSequenceNumber_;
    }

    public final z1 G() {
        return this.targetTypeCase_ == 5 ? (z1) this.targetType_ : z1.x();
    }

    public final n H() {
        return this.resumeToken_;
    }

    public final f2 I() {
        f2 f2Var = this.snapshotVersion_;
        return f2Var == null ? f2.x() : f2Var;
    }

    public final int J() {
        return this.targetId_;
    }

    public final f K() {
        int i5 = this.targetTypeCase_;
        if (i5 != 0) {
            if (i5 != 5) {
                if (i5 != 6) {
                    return null;
                }
                return f.f485d;
            }
            return f.c;
        }
        return f.f486e;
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
                    return new s1(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u0004\u0002ဉ\u0000\u0003\n\u0004\u0002\u0005<\u0000\u0006<\u0000\u0007ဉ\u0001", new Object[]{"targetType_", "targetTypeCase_", "bitField0_", "targetId_", "snapshotVersion_", "resumeToken_", "lastListenSequenceNumber_", z1.class, x1.class, "lastLimboFreeSnapshotVersion_"});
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
}
