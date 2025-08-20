package f4;

import z3.d;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final long f1275a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1276b;

    public /* synthetic */ c(long j5, Object obj) {
        this.f1276b = obj;
        this.f1275a = j5;
    }

    public final void a(Runnable runnable) {
        d2.c cVar = (d2.c) this.f1276b;
        cVar.f889f.d();
        if (cVar.f893j == this.f1275a) {
            runnable.run();
        } else {
            d.p(1, cVar.getClass().getSimpleName(), "stream callback skipped by CloseGuardedRunner.", new Object[0]);
        }
    }
}
