package z1;

import java.util.HashMap;
/* loaded from: classes.dex */
public final class d0 extends v0.g {

    /* renamed from: k  reason: collision with root package name */
    public l0 f4458k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f4459l;

    /* renamed from: d  reason: collision with root package name */
    public final o.k f4451d = new o.k(8);

    /* renamed from: e  reason: collision with root package name */
    public final HashMap f4452e = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    public final a0 f4454g = new a0();

    /* renamed from: h  reason: collision with root package name */
    public final f0 f4455h = new f0(this);

    /* renamed from: i  reason: collision with root package name */
    public final n0.k f4456i = new n0.k(1);

    /* renamed from: j  reason: collision with root package name */
    public final f.e f4457j = new f.e(15);

    /* renamed from: f  reason: collision with root package name */
    public final HashMap f4453f = new HashMap();

    @Override // v0.g
    public final a d() {
        return this.f4456i;
    }

    @Override // v0.g
    public final b e(v1.f fVar) {
        HashMap hashMap = this.f4453f;
        z zVar = (z) hashMap.get(fVar);
        if (zVar == null) {
            z zVar2 = new z();
            hashMap.put(fVar, zVar2);
            return zVar2;
        }
        return zVar;
    }

    @Override // v0.g
    public final e f() {
        return this.f4451d;
    }

    @Override // v0.g
    public final h g(v1.f fVar) {
        return this.f4454g;
    }

    @Override // v0.g
    public final g0 h(v1.f fVar, h hVar) {
        HashMap hashMap = this.f4452e;
        c0 c0Var = (c0) hashMap.get(fVar);
        if (c0Var == null) {
            c0 c0Var2 = new c0(this);
            hashMap.put(fVar, c0Var2);
            return c0Var2;
        }
        return c0Var;
    }

    @Override // v0.g
    public final h0 i() {
        return new v0.j(11, 0);
    }

    @Override // v0.g
    public final l0 j() {
        return this.f4458k;
    }

    @Override // v0.g
    public final m0 k() {
        return this.f4457j;
    }

    @Override // v0.g
    public final i1 l() {
        return this.f4455h;
    }

    @Override // v0.g
    public final boolean m() {
        return this.f4459l;
    }

    @Override // v0.g
    public final Object n(String str, e2.q qVar) {
        this.f4458k.u();
        try {
            return qVar.b();
        } finally {
            this.f4458k.r();
        }
    }

    @Override // v0.g
    public final void o(String str, Runnable runnable) {
        this.f4458k.u();
        try {
            runnable.run();
        } finally {
            this.f4458k.r();
        }
    }

    @Override // v0.g
    public final void p() {
        z3.d.x("MemoryPersistence shutdown without start", this.f4459l, new Object[0]);
        this.f4459l = false;
    }

    @Override // v0.g
    public final void q() {
        z3.d.x("MemoryPersistence double-started!", !this.f4459l, new Object[0]);
        this.f4459l = true;
    }
}
