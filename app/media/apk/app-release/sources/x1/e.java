package x1;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class e implements u1.r {

    /* renamed from: a  reason: collision with root package name */
    public final Executor f3404a;

    /* renamed from: b  reason: collision with root package name */
    public final u1.r f3405b;
    public volatile boolean c = false;

    public e(Executor executor, u1.r rVar) {
        this.f3404a = executor;
        this.f3405b = rVar;
    }

    @Override // u1.r
    public final void a(Object obj, u1.j0 j0Var) {
        this.f3404a.execute(new q.c(this, obj, j0Var, 3));
    }
}
