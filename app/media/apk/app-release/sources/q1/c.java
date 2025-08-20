package q1;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import o.a0;
/* loaded from: classes.dex */
public final /* synthetic */ class c implements h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2521a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g f2522b;
    public final /* synthetic */ Runnable c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f2523d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ long f2524e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ TimeUnit f2525f;

    public /* synthetic */ c(g gVar, Runnable runnable, long j5, long j6, TimeUnit timeUnit, int i5) {
        this.f2521a = i5;
        this.f2522b = gVar;
        this.c = runnable;
        this.f2523d = j5;
        this.f2524e = j6;
        this.f2525f = timeUnit;
    }

    @Override // q1.h
    public final ScheduledFuture a(a0 a0Var) {
        int i5 = this.f2521a;
        Runnable runnable = this.c;
        g gVar = this.f2522b;
        switch (i5) {
            case 0:
                return gVar.f2534d.scheduleWithFixedDelay(new d(gVar, runnable, a0Var, 1), this.f2523d, this.f2524e, this.f2525f);
            default:
                return gVar.f2534d.scheduleAtFixedRate(new d(gVar, runnable, a0Var, 0), this.f2523d, this.f2524e, this.f2525f);
        }
    }
}
