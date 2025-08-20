package x3;

import java.util.Iterator;
/* loaded from: classes.dex */
public final class j2 implements v3 {

    /* renamed from: a  reason: collision with root package name */
    public final p0 f3796a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3797b = false;
    public final /* synthetic */ l2 c;

    public j2(l2 l2Var, g2 g2Var) {
        this.c = l2Var;
        this.f3796a = g2Var;
    }

    @Override // x3.v3
    public final void a() {
        m2.d0.n("transportShutdown() must be called before transportTerminated().", this.f3797b);
        l2 l2Var = this.c;
        v3.f fVar = l2Var.f3843j;
        p0 p0Var = this.f3796a;
        fVar.i(2, "{0} Terminated", p0Var.b());
        v3.m0 m0Var = (v3.m0) l2Var.f3841h.c.remove(Long.valueOf(p0Var.b().c));
        d2 d2Var = new d2(l2Var, p0Var, false);
        v3.d2 d2Var2 = l2Var.f3845l;
        d2Var2.execute(d2Var);
        Iterator it = l2Var.f3844k.iterator();
        if (!it.hasNext()) {
            d2Var2.execute(new i2(this, 1));
            return;
        }
        a2.l.u(it.next());
        p0Var.f();
        throw null;
    }

    @Override // x3.v3
    public final void b(v3.y1 y1Var) {
        l2 l2Var = this.c;
        l2Var.f3843j.i(2, "{0} SHUTDOWN with {1}", this.f3796a.b(), l2.k(y1Var));
        this.f3797b = true;
        l2Var.f3845l.execute(new y1(this, 19, y1Var));
    }

    @Override // x3.v3
    public final void c() {
        l2 l2Var = this.c;
        l2Var.f3843j.h(2, "READY");
        l2Var.f3845l.execute(new i2(this, 0));
    }

    @Override // x3.v3
    public final v3.c d(v3.c cVar) {
        Iterator it = this.c.f3844k.iterator();
        if (!it.hasNext()) {
            return cVar;
        }
        a2.l.u(it.next());
        throw null;
    }

    @Override // x3.v3
    public final void e(boolean z5) {
        l2 l2Var = this.c;
        l2Var.getClass();
        l2Var.f3845l.execute(new d2(l2Var, this.f3796a, z5));
    }
}
