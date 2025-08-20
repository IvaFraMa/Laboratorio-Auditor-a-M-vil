package v3;
/* loaded from: classes.dex */
public final class b2 implements Runnable {
    public final /* synthetic */ c2 c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Runnable f3152d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ long f3153e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ d2 f3154f;

    public b2(d2 d2Var, c2 c2Var, n0.e0 e0Var, long j5) {
        this.f3154f = d2Var;
        this.c = c2Var;
        this.f3152d = e0Var;
        this.f3153e = j5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3154f.execute(this.c);
    }

    public final String toString() {
        return this.f3152d.toString() + "(scheduled in SynchronizationContext with delay of " + this.f3153e + ")";
    }
}
