package u1;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class t0 extends f1.h {

    /* renamed from: a  reason: collision with root package name */
    public final Object f3090a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public u0 f3091b = u0.f3094g;
    public final f1.i c;

    /* renamed from: d  reason: collision with root package name */
    public final f1.p f3092d;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayDeque f3093e;

    public t0() {
        f1.i iVar = new f1.i();
        this.c = iVar;
        this.f3092d = iVar.f1234a;
        this.f3093e = new ArrayDeque();
    }

    @Override // f1.h
    public final f1.p a(f1.o oVar, f1.c cVar) {
        f1.p pVar = this.f3092d;
        pVar.a(oVar, cVar);
        return pVar;
    }

    @Override // f1.h
    public final f1.p b(f1.d dVar) {
        f1.p pVar = this.f3092d;
        pVar.b(dVar);
        return pVar;
    }

    @Override // f1.h
    public final f1.p c(Executor executor, f1.d dVar) {
        f1.p pVar = this.f3092d;
        pVar.c(executor, dVar);
        return pVar;
    }

    @Override // f1.h
    public final f1.p d(Executor executor, f1.e eVar) {
        f1.p pVar = this.f3092d;
        pVar.d(executor, eVar);
        return pVar;
    }

    @Override // f1.h
    public final f1.p e(Executor executor, f1.f fVar) {
        f1.p pVar = this.f3092d;
        pVar.e(executor, fVar);
        return pVar;
    }

    @Override // f1.h
    public final f1.h f(Executor executor, f1.a aVar) {
        return this.f3092d.f(executor, aVar);
    }

    @Override // f1.h
    public final f1.p g(p1.a aVar) {
        f1.p pVar = this.f3092d;
        pVar.getClass();
        return (f1.p) pVar.f(f1.j.f1235a, aVar);
    }

    @Override // f1.h
    public final f1.h h(Executor executor, f1.a aVar) {
        return this.f3092d.h(executor, aVar);
    }

    @Override // f1.h
    public final Exception i() {
        return this.f3092d.i();
    }

    @Override // f1.h
    public final Object j() {
        return (u0) this.f3092d.j();
    }

    @Override // f1.h
    public final boolean k() {
        return this.f3092d.f1252d;
    }

    @Override // f1.h
    public final boolean l() {
        return this.f3092d.l();
    }

    @Override // f1.h
    public final boolean m() {
        return this.f3092d.m();
    }

    public final f1.p n(f1.e eVar) {
        f1.p pVar = this.f3092d;
        pVar.getClass();
        pVar.d(f1.j.f1235a, eVar);
        return pVar;
    }

    public final void o(j0 j0Var) {
        synchronized (this.f3090a) {
            try {
                u0 u0Var = this.f3091b;
                u0 u0Var2 = new u0(u0Var.f3095a, u0Var.f3096b, u0Var.c, u0Var.f3097d, j0Var, 1);
                this.f3091b = u0Var2;
                Iterator it = this.f3093e.iterator();
                while (it.hasNext()) {
                    s0 s0Var = (s0) it.next();
                    s0Var.getClass();
                    s0Var.f3086a.execute(new q.b(s0Var, 12, u0Var2));
                }
                this.f3093e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c.a(j0Var);
    }

    public final void p(u0 u0Var) {
        z3.d.x("Expected success, but was ".concat(o3.e0.p(u0Var.f3098e)), q.c0.b(u0Var.f3098e, 3), new Object[0]);
        synchronized (this.f3090a) {
            try {
                this.f3091b = u0Var;
                Iterator it = this.f3093e.iterator();
                while (it.hasNext()) {
                    s0 s0Var = (s0) it.next();
                    u0 u0Var2 = this.f3091b;
                    s0Var.getClass();
                    s0Var.f3086a.execute(new q.b(s0Var, 12, u0Var2));
                }
                this.f3093e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c.b(u0Var);
    }

    public final void q(u0 u0Var) {
        synchronized (this.f3090a) {
            try {
                this.f3091b = u0Var;
                Iterator it = this.f3093e.iterator();
                while (it.hasNext()) {
                    s0 s0Var = (s0) it.next();
                    s0Var.getClass();
                    s0Var.f3086a.execute(new q.b(s0Var, 12, u0Var));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
