package x1;

import android.content.Context;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import z1.h1;
/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a  reason: collision with root package name */
    public final i f3386a;

    /* renamed from: b  reason: collision with root package name */
    public final h4.i f3387b;
    public final h4.i c;

    /* renamed from: d  reason: collision with root package name */
    public final e2.g f3388d;

    /* renamed from: e  reason: collision with root package name */
    public final f.e f3389e;

    /* renamed from: f  reason: collision with root package name */
    public v0.g f3390f;

    /* renamed from: g  reason: collision with root package name */
    public z1.r f3391g;

    /* renamed from: h  reason: collision with root package name */
    public d2.b0 f3392h;

    /* renamed from: i  reason: collision with root package name */
    public n0 f3393i;

    /* renamed from: j  reason: collision with root package name */
    public n f3394j;

    /* renamed from: k  reason: collision with root package name */
    public androidx.lifecycle.l0 f3395k;

    /* renamed from: l  reason: collision with root package name */
    public h1 f3396l;

    public a0(Context context, i iVar, h4.i iVar2, h4.i iVar3, e2.g gVar, d2.v vVar, f0 f0Var) {
        this.f3386a = iVar;
        this.f3387b = iVar2;
        this.c = iVar3;
        this.f3388d = gVar;
        this.f3389e = new f.e(new d2.x((a2.f) iVar.c));
        f1.i iVar4 = new f1.i();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        gVar.a(new r(this, iVar4, context, f0Var, vVar, 0));
        iVar2.x(new s(this, atomicBoolean, iVar4, gVar));
        iVar3.x(new o.c(9));
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [z1.j0, java.lang.Object] */
    public final void a(Context context, v1.f fVar, f0 f0Var, d2.v vVar) {
        z3.d.p(1, "FirestoreClient", "Initializing. user=%s", fVar.f3141a);
        e2.g gVar = this.f3388d;
        i iVar = this.f3386a;
        h4.i iVar2 = this.f3387b;
        h4.i iVar3 = this.c;
        g gVar2 = new g(context, gVar, iVar, fVar, iVar2, iVar3, vVar);
        o0.d dVar = f0Var.f3411b;
        dVar.getClass();
        dVar.f2204d = new d2.x((a2.f) iVar.c);
        dVar.c = new d2.u(gVar, context, iVar, new d2.n(iVar2, iVar3));
        a2.f fVar2 = (a2.f) iVar.c;
        d2.u uVar = (d2.u) dVar.c;
        z3.d.y(uVar, "grpcCallProvider not initialized yet", new Object[0]);
        dVar.f2203b = new d2.r(gVar, iVar2, iVar3, fVar2, vVar, uVar);
        d2.x xVar = (d2.x) dVar.f2204d;
        z3.d.y(xVar, "remoteSerializer not initialized yet", new Object[0]);
        d2.r rVar = (d2.r) dVar.f2203b;
        z3.d.y(rVar, "firestoreChannel not initialized yet", new Object[0]);
        dVar.f2205e = new d2.l(gVar, xVar, rVar);
        dVar.f2206f = new d2.h(context);
        v0.g c = f0Var.c(gVar2);
        f0Var.c = c;
        c.q();
        v0.g gVar3 = f0Var.c;
        z3.d.y(gVar3, "persistence not initialized yet", new Object[0]);
        ?? obj = new Object();
        obj.f4492d = false;
        f0Var.f3412d = new z1.r(gVar3, obj, fVar);
        a2.f fVar3 = (a2.f) iVar.c;
        o.a0 a0Var = new o.a0(f0Var);
        z1.r d6 = f0Var.d();
        d2.l lVar = (d2.l) f0Var.f3411b.f2205e;
        z3.d.y(lVar, "datastore not initialized yet", new Object[0]);
        d2.h hVar = (d2.h) f0Var.f3411b.f2206f;
        z3.d.y(hVar, "connectivityMonitor not initialized yet", new Object[0]);
        f0Var.f3414f = new d2.b0(fVar3, a0Var, d6, lVar, gVar, hVar);
        z1.r d7 = f0Var.d();
        d2.b0 b0Var = f0Var.f3414f;
        z3.d.y(b0Var, "remoteStore not initialized yet", new Object[0]);
        f0Var.f3413e = new n0(d7, b0Var, fVar, 100);
        f0Var.f3415g = new n(f0Var.e());
        z1.r rVar2 = f0Var.f3412d;
        rVar2.f4534a.i().run();
        z1.k kVar = new z1.k(rVar2, 0);
        v0.g gVar4 = rVar2.f4534a;
        gVar4.o("Start IndexManager", kVar);
        gVar4.o("Start MutationQueue", new z1.k(rVar2, 1));
        f0Var.f3414f.b();
        f0Var.f3417i = f0Var.a(gVar2);
        f0Var.f3416h = f0Var.b(gVar2);
        v0.g gVar5 = f0Var.c;
        z3.d.y(gVar5, "persistence not initialized yet", new Object[0]);
        this.f3390f = gVar5;
        this.f3396l = f0Var.f3417i;
        this.f3391g = f0Var.d();
        d2.b0 b0Var2 = f0Var.f3414f;
        z3.d.y(b0Var2, "remoteStore not initialized yet", new Object[0]);
        this.f3392h = b0Var2;
        this.f3393i = f0Var.e();
        n nVar = f0Var.f3415g;
        z3.d.y(nVar, "eventManager not initialized yet", new Object[0]);
        this.f3394j = nVar;
        z1.g gVar6 = f0Var.f3416h;
        h1 h1Var = this.f3396l;
        if (h1Var != null) {
            h1Var.a();
        }
        if (gVar6 != null) {
            androidx.lifecycle.l0 l0Var = gVar6.f4474a;
            this.f3395k = l0Var;
            l0Var.a();
        }
    }

    public final void b(final boolean z5) {
        d();
        this.f3388d.a(new Runnable() { // from class: x1.w
            @Override // java.lang.Runnable
            public final void run() {
                a0.this.f3391g.f4539g.f4492d = z5;
            }
        });
    }

    public final f1.p c() {
        f1.p a6;
        this.f3387b.u();
        this.c.u();
        e2.g gVar = this.f3388d;
        t tVar = new t(this, 0);
        e2.e eVar = gVar.f1075a;
        synchronized (eVar) {
            if (eVar.b()) {
                a6 = new f1.p();
                a6.p(null);
            } else {
                a6 = eVar.a(new e2.a(tVar, 1));
                eVar.f1062d = true;
            }
        }
        return a6;
    }

    public final void d() {
        if (!this.f3388d.f1075a.b()) {
            return;
        }
        throw new IllegalStateException("The client has already been terminated");
    }

    public final f1.p e(List list) {
        d();
        f1.i iVar = new f1.i();
        this.f3388d.a(new q.c(this, list, iVar, 6));
        return iVar.f1234a;
    }
}
