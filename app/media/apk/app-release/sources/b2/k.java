package b2;

import a2.r;
import m2.g2;
import m2.h2;
/* loaded from: classes.dex */
public final class k implements p {

    /* renamed from: a  reason: collision with root package name */
    public final h2 f416a;

    public k(h2 h2Var) {
        boolean z5;
        if (!r.h(h2Var) && !r.g(h2Var)) {
            z5 = false;
        } else {
            z5 = true;
        }
        z3.d.x("NumericIncrementTransformOperation expects a NumberValue operand", z5, new Object[0]);
        this.f416a = h2Var;
    }

    @Override // b2.p
    public final h2 a(h2 h2Var, h2 h2Var2) {
        return h2Var2;
    }

    @Override // b2.p
    public final h2 b(l1.p pVar, h2 h2Var) {
        double K;
        g2 S;
        long M;
        h2 c = c(h2Var);
        if (r.h(c)) {
            h2 h2Var2 = this.f416a;
            if (r.h(h2Var2)) {
                long M2 = c.M();
                if (r.g(h2Var2)) {
                    M = (long) h2Var2.K();
                } else if (r.h(h2Var2)) {
                    M = h2Var2.M();
                } else {
                    z3.d.q("Expected 'operand' to be of Number type, but was " + h2Var2.getClass().getCanonicalName(), new Object[0]);
                    throw null;
                }
                long j5 = M2 + M;
                if (((M2 ^ j5) & (M ^ j5)) < 0) {
                    if (j5 >= 0) {
                        j5 = Long.MIN_VALUE;
                    } else {
                        j5 = Long.MAX_VALUE;
                    }
                }
                S = h2.S();
                S.h(j5);
                return (h2) S.b();
            }
        }
        if (r.h(c)) {
            K = c.M();
        } else {
            z3.d.x("Expected NumberValue to be of type DoubleValue, but was ", r.g(c), h2Var.getClass().getCanonicalName());
            K = c.K();
        }
        double d6 = d() + K;
        S = h2.S();
        S.g(d6);
        return (h2) S.b();
    }

    @Override // b2.p
    public final h2 c(h2 h2Var) {
        if (!r.h(h2Var) && !r.g(h2Var)) {
            g2 S = h2.S();
            S.h(0L);
            return (h2) S.b();
        }
        return h2Var;
    }

    public final double d() {
        h2 h2Var = this.f416a;
        if (r.g(h2Var)) {
            return h2Var.K();
        }
        if (r.h(h2Var)) {
            return h2Var.M();
        }
        z3.d.q("Expected 'operand' to be of Number type, but was " + h2Var.getClass().getCanonicalName(), new Object[0]);
        throw null;
    }
}
