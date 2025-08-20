package v3;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class r extends f {

    /* renamed from: d  reason: collision with root package name */
    public final f f3255d;

    /* renamed from: e  reason: collision with root package name */
    public final f f3256e;

    public r(f fVar, f fVar2) {
        m2.d0.j(fVar, "creds1");
        this.f3255d = fVar;
        this.f3256e = fVar2;
    }

    @Override // v3.f
    public final void a(x3.k kVar, Executor executor, g0 g0Var) {
        this.f3255d.a(kVar, executor, new q(this, kVar, executor, g0Var, x.b()));
    }
}
