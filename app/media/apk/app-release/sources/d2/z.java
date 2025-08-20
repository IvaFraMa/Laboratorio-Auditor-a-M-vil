package d2;

import java.util.ArrayDeque;
import java.util.HashSet;
import m2.l2;
import m2.n2;
import v3.v1;
import v3.y1;
/* loaded from: classes.dex */
public final class z implements d0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b0 f999a;

    public z(b0 b0Var) {
        this.f999a = b0Var;
    }

    @Override // d2.d0
    public final void a() {
        n0 n0Var = this.f999a.f877j;
        z3.d.x("Writing handshake requires an opened stream", n0Var.c(), new Object[0]);
        z3.d.x("Handshake already completed", !n0Var.f962u, new Object[0]);
        l2 z5 = n2.z();
        String str = n0Var.f961t.f997b;
        z5.d();
        n2.v((n2) z5.f671d, str);
        n0Var.i((n2) z5.b());
    }

    @Override // d2.d0
    public final void b(y1 y1Var) {
        b0 b0Var = this.f999a;
        b0Var.getClass();
        if (y1Var.e()) {
            z3.d.x("Write stream was stopped gracefully while still needed.", !b0Var.h(), new Object[0]);
        }
        boolean e6 = y1Var.e();
        n0 n0Var = b0Var.f877j;
        if (!e6) {
            ArrayDeque arrayDeque = b0Var.f879l;
            if (!arrayDeque.isEmpty()) {
                boolean z5 = n0Var.f962u;
                v1 v1Var = y1Var.f3326a;
                if (z5) {
                    z3.d.x("Handling write error with status OK.", true ^ y1Var.e(), new Object[0]);
                    HashSet hashSet = l.f941d;
                    if (l.a((u1.i0) u1.i0.f3042o.get(v1Var.c, u1.i0.f3033f)) && !v1Var.equals(v1.f3292o)) {
                        n0Var.b();
                        b0Var.f870b.d(((b2.i) arrayDeque.poll()).f411a, y1Var);
                        b0Var.c();
                    }
                } else {
                    z3.d.x("Handling write error with status OK.", !y1Var.e(), new Object[0]);
                    HashSet hashSet2 = l.f941d;
                    if (l.a((u1.i0) u1.i0.f3042o.get(v1Var.c, u1.i0.f3033f))) {
                        z3.d.p(1, "RemoteStore", "RemoteStore error before completed handshake; resetting stream token %s: %s", e2.s.j(n0Var.f963v), y1Var);
                        com.google.protobuf.m mVar = n0.f960w;
                        mVar.getClass();
                        n0Var.f963v = mVar;
                        z1.r rVar = b0Var.c;
                        rVar.getClass();
                        rVar.f4534a.o("Set stream token", new q.b(rVar, 18, mVar));
                    }
                }
            }
        }
        if (b0Var.h()) {
            z3.d.x("startWriteStream() called when shouldStartWriteStream() is false.", b0Var.h(), new Object[0]);
            n0Var.g();
        }
    }
}
