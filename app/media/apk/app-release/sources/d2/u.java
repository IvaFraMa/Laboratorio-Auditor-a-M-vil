package d2;

import android.content.Context;
import v3.a1;
import v3.n1;
import z1.w0;
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a  reason: collision with root package name */
    public f1.p f985a = x4.x.b(e2.m.c, new s(0, this));

    /* renamed from: b  reason: collision with root package name */
    public final e2.g f986b;
    public v3.e c;

    /* renamed from: d  reason: collision with root package name */
    public w0 f987d;

    /* renamed from: e  reason: collision with root package name */
    public final Context f988e;

    /* renamed from: f  reason: collision with root package name */
    public final x1.i f989f;

    /* renamed from: g  reason: collision with root package name */
    public final v3.f f990g;

    public u(e2.g gVar, Context context, x1.i iVar, n nVar) {
        this.f986b = gVar;
        this.f988e = context;
        this.f989f = iVar;
        this.f990g = nVar;
    }

    public final f1.h a(n1 n1Var) {
        return this.f985a.h(this.f986b.f1075a, new p1.r(this, 9, n1Var));
    }

    public final void b(a1 a1Var) {
        v3.t v5 = a1Var.v();
        z3.d.p(1, "GrpcCallProvider", "Current gRPC connectivity state: " + v5, new Object[0]);
        if (this.f987d != null) {
            z3.d.m("GrpcCallProvider", "Clearing the connectivityAttemptTimer", new Object[0]);
            this.f987d.g();
            this.f987d = null;
        }
        if (v5 == v3.t.c) {
            z3.d.p(1, "GrpcCallProvider", "Setting the connectivityAttemptTimer", new Object[0]);
            this.f987d = this.f986b.b(e2.f.f1072k, 15000L, new t(this, a1Var, 1));
        }
        a1Var.w(v5, new t(this, a1Var, 2));
    }
}
