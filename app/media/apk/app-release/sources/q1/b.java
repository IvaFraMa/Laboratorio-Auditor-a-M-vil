package q1;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import o.a0;
/* loaded from: classes.dex */
public final /* synthetic */ class b implements h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2517a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g f2518b;
    public final /* synthetic */ long c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TimeUnit f2519d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f2520e;

    public /* synthetic */ b(g gVar, Object obj, long j5, TimeUnit timeUnit, int i5) {
        this.f2517a = i5;
        this.f2518b = gVar;
        this.f2520e = obj;
        this.c = j5;
        this.f2519d = timeUnit;
    }

    @Override // q1.h
    public final ScheduledFuture a(a0 a0Var) {
        int i5 = this.f2517a;
        TimeUnit timeUnit = this.f2519d;
        long j5 = this.c;
        g gVar = this.f2518b;
        Object obj = this.f2520e;
        switch (i5) {
            case 0:
                gVar.getClass();
                return gVar.f2534d.schedule(new e(gVar, (Callable) obj, a0Var, 0), j5, timeUnit);
            default:
                gVar.getClass();
                return gVar.f2534d.schedule(new d(gVar, (Runnable) obj, a0Var, 2), j5, timeUnit);
        }
    }
}
