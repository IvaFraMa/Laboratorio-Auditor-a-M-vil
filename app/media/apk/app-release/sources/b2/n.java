package b2;

import com.google.protobuf.e2;
import com.google.protobuf.f2;
import m2.g2;
import m2.h2;
import m2.i0;
import m2.k0;
/* loaded from: classes.dex */
public final class n implements p {

    /* renamed from: a  reason: collision with root package name */
    public static final n f421a = new Object();

    @Override // b2.p
    public final h2 a(h2 h2Var, h2 h2Var2) {
        return h2Var2;
    }

    @Override // b2.p
    public final h2 b(l1.p pVar, h2 h2Var) {
        g2 S = h2.S();
        S.k("server_timestamp");
        g2 S2 = h2.S();
        e2 A = f2.A();
        A.f(pVar.c);
        A.d();
        f2.w((f2) A.f671d, pVar.f1943d);
        S2.l(A);
        i0 B = k0.B();
        B.f((h2) S.b(), "__type__");
        B.f((h2) S2.b(), "__local_write_time__");
        if (t0.a.I(h2Var)) {
            h2Var = t0.a.A(h2Var);
        }
        if (h2Var != null) {
            B.f(h2Var, "__previous_value__");
        }
        g2 S3 = h2.S();
        S3.i(B);
        return (h2) S3.b();
    }

    @Override // b2.p
    public final h2 c(h2 h2Var) {
        return null;
    }
}
