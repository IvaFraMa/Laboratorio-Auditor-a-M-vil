package x3;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class a1 implements w3 {
    public final Executor c;

    /* renamed from: d  reason: collision with root package name */
    public final v3.d2 f3571d;

    /* renamed from: e  reason: collision with root package name */
    public y0 f3572e;

    /* renamed from: f  reason: collision with root package name */
    public y0 f3573f;

    /* renamed from: g  reason: collision with root package name */
    public Runnable f3574g;

    /* renamed from: h  reason: collision with root package name */
    public v3 f3575h;

    /* renamed from: j  reason: collision with root package name */
    public v3.y1 f3577j;

    /* renamed from: k  reason: collision with root package name */
    public v3.u0 f3578k;

    /* renamed from: l  reason: collision with root package name */
    public long f3579l;

    /* renamed from: a  reason: collision with root package name */
    public final v3.n0 f3569a = v3.n0.a(a1.class, null);

    /* renamed from: b  reason: collision with root package name */
    public final Object f3570b = new Object();

    /* renamed from: i  reason: collision with root package name */
    public Collection f3576i = new LinkedHashSet();

    public a1(Executor executor, v3.d2 d2Var) {
        this.c = executor;
        this.f3571d = d2Var;
    }

    @Override // x3.w3
    public final void a(v3.y1 y1Var) {
        Runnable runnable;
        synchronized (this.f3570b) {
            try {
                if (this.f3577j != null) {
                    return;
                }
                this.f3577j = y1Var;
                this.f3571d.b(new y1(this, 8, y1Var));
                if (!i() && (runnable = this.f3574g) != null) {
                    this.f3571d.b(runnable);
                    this.f3574g = null;
                }
                this.f3571d.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // v3.m0
    public final v3.n0 b() {
        return this.f3569a;
    }

    @Override // x3.w3
    public final void c(v3.y1 y1Var) {
        Collection<z0> collection;
        Runnable runnable;
        a(y1Var);
        synchronized (this.f3570b) {
            try {
                collection = this.f3576i;
                runnable = this.f3574g;
                this.f3574g = null;
                if (!collection.isEmpty()) {
                    this.f3576i = Collections.emptyList();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (runnable != null) {
            for (z0 z0Var : collection) {
                c1 t5 = z0Var.t(new k1(y1Var, j0.f3788d, z0Var.f4141l));
                if (t5 != null) {
                    t5.run();
                }
            }
            this.f3571d.execute(runnable);
        }
    }

    @Override // x3.w3
    public final Runnable d(v3 v3Var) {
        this.f3575h = v3Var;
        c3 c3Var = (c3) v3Var;
        this.f3572e = new y0(c3Var, 0);
        this.f3573f = new y0(c3Var, 1);
        this.f3574g = new y0(c3Var, 2);
        return null;
    }

    @Override // x3.l0
    public final i0 g(v3.n1 n1Var, v3.j1 j1Var, v3.e eVar, v3.l[] lVarArr) {
        i0 k1Var;
        try {
            q4 q4Var = new q4(n1Var, j1Var, eVar);
            v3.u0 u0Var = null;
            long j5 = -1;
            while (true) {
                synchronized (this.f3570b) {
                    v3.y1 y1Var = this.f3577j;
                    if (y1Var != null) {
                        k1Var = new k1(y1Var, j0.c, lVarArr);
                        break;
                    }
                    v3.u0 u0Var2 = this.f3578k;
                    if (u0Var2 == null) {
                        k1Var = h(q4Var, lVarArr);
                        break;
                    } else if (u0Var != null && j5 == this.f3579l) {
                        k1Var = h(q4Var, lVarArr);
                        break;
                    } else {
                        j5 = this.f3579l;
                        l0 f6 = t1.f(u0Var2.a(q4Var), Boolean.TRUE.equals(eVar.f3183h));
                        if (f6 != null) {
                            k1Var = f6.g(q4Var.c, q4Var.f3985b, q4Var.f3984a, lVarArr);
                            break;
                        }
                        u0Var = u0Var2;
                    }
                }
            }
            return k1Var;
        } finally {
            this.f3571d.a();
        }
    }

    public final z0 h(q4 q4Var, v3.l[] lVarArr) {
        int size;
        z0 z0Var = new z0(this, q4Var, lVarArr);
        this.f3576i.add(z0Var);
        synchronized (this.f3570b) {
            size = this.f3576i.size();
        }
        if (size == 1) {
            this.f3571d.b(this.f3572e);
        }
        for (v3.l lVar : lVarArr) {
            lVar.F();
        }
        return z0Var;
    }

    public final boolean i() {
        boolean z5;
        synchronized (this.f3570b) {
            z5 = !this.f3576i.isEmpty();
        }
        return z5;
    }

    public final void j(v3.u0 u0Var) {
        Runnable runnable;
        synchronized (this.f3570b) {
            this.f3578k = u0Var;
            this.f3579l++;
            if (u0Var != null && i()) {
                ArrayList arrayList = new ArrayList(this.f3576i);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    z0 z0Var = (z0) it.next();
                    v3.s0 a6 = u0Var.a(z0Var.f4139j);
                    v3.e eVar = z0Var.f4139j.f3984a;
                    l0 f6 = t1.f(a6, Boolean.TRUE.equals(eVar.f3183h));
                    if (f6 != null) {
                        Executor executor = this.c;
                        Executor executor2 = eVar.f3178b;
                        if (executor2 != null) {
                            executor = executor2;
                        }
                        v3.x xVar = z0Var.f4140k;
                        v3.x a7 = xVar.a();
                        try {
                            q4 q4Var = z0Var.f4139j;
                            i0 g5 = f6.g(q4Var.c, q4Var.f3985b, q4Var.f3984a, z0Var.f4141l);
                            xVar.c(a7);
                            c1 t5 = z0Var.t(g5);
                            if (t5 != null) {
                                executor.execute(t5);
                            }
                            arrayList2.add(z0Var);
                        } catch (Throwable th) {
                            xVar.c(a7);
                            throw th;
                        }
                    }
                }
                synchronized (this.f3570b) {
                    try {
                        if (!i()) {
                            return;
                        }
                        this.f3576i.removeAll(arrayList2);
                        if (this.f3576i.isEmpty()) {
                            this.f3576i = new LinkedHashSet();
                        }
                        if (!i()) {
                            this.f3571d.b(this.f3573f);
                            if (this.f3577j != null && (runnable = this.f3574g) != null) {
                                this.f3571d.b(runnable);
                                this.f3574g = null;
                            }
                        }
                        this.f3571d.a();
                    } finally {
                    }
                }
            }
        }
    }
}
