package c2;

import com.google.protobuf.e0;
import com.google.protobuf.f0;
import com.google.protobuf.f2;
import com.google.protobuf.g0;
import com.google.protobuf.n;
import com.google.protobuf.n0;
import com.google.protobuf.o1;
import com.google.protobuf.r;
import com.google.protobuf.r1;
import com.google.protobuf.s1;
import com.google.protobuf.x;
import m2.k2;
/* loaded from: classes.dex */
public final class k extends g0 {
    public static final int BASE_WRITES_FIELD_NUMBER = 4;
    public static final int BATCH_ID_FIELD_NUMBER = 1;
    private static final k DEFAULT_INSTANCE;
    public static final int LOCAL_WRITE_TIME_FIELD_NUMBER = 3;
    private static volatile o1 PARSER = null;
    public static final int WRITES_FIELD_NUMBER = 2;
    private n0 baseWrites_;
    private int batchId_;
    private int bitField0_;
    private f2 localWriteTime_;
    private n0 writes_;

    static {
        k kVar = new k();
        DEFAULT_INSTANCE = kVar;
        g0.t(k.class, kVar);
    }

    public k() {
        r1 r1Var = r1.f765f;
        this.writes_ = r1Var;
        this.baseWrites_ = r1Var;
    }

    public static j F() {
        return (j) DEFAULT_INSTANCE.i();
    }

    public static k G(n nVar) {
        k kVar = DEFAULT_INSTANCE;
        x a6 = x.a();
        r q3 = nVar.q();
        g0 s5 = g0.s(kVar, q3, a6);
        q3.a(0);
        g0.f(s5);
        g0.f(s5);
        return (k) s5;
    }

    public static k H(byte[] bArr) {
        return (k) g0.r(DEFAULT_INSTANCE, bArr);
    }

    public static void v(k kVar, int i5) {
        kVar.batchId_ = i5;
    }

    public static void w(k kVar, k2 k2Var) {
        kVar.getClass();
        n0 n0Var = kVar.baseWrites_;
        if (!((com.google.protobuf.c) n0Var).c) {
            kVar.baseWrites_ = g0.p(n0Var);
        }
        kVar.baseWrites_.add(k2Var);
    }

    public static void x(k kVar, k2 k2Var) {
        kVar.getClass();
        n0 n0Var = kVar.writes_;
        if (!((com.google.protobuf.c) n0Var).c) {
            kVar.writes_ = g0.p(n0Var);
        }
        kVar.writes_.add(k2Var);
    }

    public static void y(k kVar, f2 f2Var) {
        kVar.getClass();
        kVar.localWriteTime_ = f2Var;
        kVar.bitField0_ |= 1;
    }

    public final int A() {
        return this.baseWrites_.size();
    }

    public final int B() {
        return this.batchId_;
    }

    public final f2 C() {
        f2 f2Var = this.localWriteTime_;
        return f2Var == null ? f2.x() : f2Var;
    }

    public final k2 D(int i5) {
        return (k2) this.writes_.get(i5);
    }

    public final int E() {
        return this.writes_.size();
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
                    return new s1(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001\u0004\u0002\u001b\u0003ဉ\u0000\u0004\u001b", new Object[]{"bitField0_", "batchId_", "writes_", k2.class, "localWriteTime_", "baseWrites_", k2.class});
                case 3:
                    return new k();
                case 4:
                    return new e0(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    o1 o1Var = PARSER;
                    if (o1Var == null) {
                        synchronized (k.class) {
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

    public final k2 z(int i5) {
        return (k2) this.baseWrites_.get(i5);
    }
}
