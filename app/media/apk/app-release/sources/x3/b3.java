package x3;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class b3 extends v3.f0 {

    /* renamed from: a  reason: collision with root package name */
    public final v3.l0 f3622a;

    /* renamed from: b  reason: collision with root package name */
    public final v3.g0 f3623b;
    public final Executor c;

    /* renamed from: d  reason: collision with root package name */
    public final v3.n1 f3624d;

    /* renamed from: e  reason: collision with root package name */
    public final v3.x f3625e;

    /* renamed from: f  reason: collision with root package name */
    public v3.e f3626f;

    /* renamed from: g  reason: collision with root package name */
    public v3.g f3627g;

    public b3(v3.l0 l0Var, g3 g3Var, Executor executor, v3.n1 n1Var, v3.e eVar) {
        this.f3622a = l0Var;
        this.f3623b = g3Var;
        this.f3624d = n1Var;
        Executor executor2 = eVar.f3178b;
        executor = executor2 != null ? executor2 : executor;
        this.c = executor;
        v3.d b6 = v3.e.b(eVar);
        b6.f3163b = executor;
        this.f3626f = new v3.e(b6);
        this.f3625e = v3.x.b();
    }

    @Override // v3.f0, v3.g
    public final void a(String str, Throwable th) {
        v3.g gVar = this.f3627g;
        if (gVar != null) {
            gVar.a(str, th);
        }
    }

    @Override // v3.f0, v3.g
    public final void e(v3.f fVar, v3.j1 j1Var) {
        v3.e eVar = this.f3626f;
        v3.n1 n1Var = this.f3624d;
        m2.d0.j(n1Var, "method");
        m2.d0.j(j1Var, "headers");
        m2.d0.j(eVar, "callOptions");
        androidx.lifecycle.l0 a6 = this.f3622a.a();
        v3.y1 y1Var = (v3.y1) a6.f280a;
        if (!y1Var.e()) {
            this.c.execute(new e0(this, fVar, t1.h(y1Var)));
            this.f3627g = n3.f3893k0;
            return;
        }
        a2.l.u(a6.c);
        u3 u3Var = (u3) a6.f281b;
        u3Var.getClass();
        s3 s3Var = (s3) u3Var.f4065b.get(n1Var.f3234b);
        if (s3Var == null) {
            s3Var = (s3) u3Var.c.get(n1Var.c);
        }
        if (s3Var == null) {
            s3Var = u3Var.f4064a;
        }
        if (s3Var != null) {
            this.f3626f = this.f3626f.c(s3.f4013g, s3Var);
        }
        v3.g o5 = this.f3623b.o(n1Var, this.f3626f);
        this.f3627g = o5;
        o5.e(fVar, j1Var);
    }

    @Override // v3.f0
    public final v3.g f() {
        return this.f3627g;
    }
}
