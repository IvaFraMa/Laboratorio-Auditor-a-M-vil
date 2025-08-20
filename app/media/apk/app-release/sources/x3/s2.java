package x3;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final class s2 {

    /* renamed from: l  reason: collision with root package name */
    public static final long f4002l = TimeUnit.SECONDS.toNanos(10);

    /* renamed from: a  reason: collision with root package name */
    public final ScheduledExecutorService f4003a;

    /* renamed from: b  reason: collision with root package name */
    public final g1.i f4004b;
    public final r2 c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f4005d;

    /* renamed from: e  reason: collision with root package name */
    public int f4006e;

    /* renamed from: f  reason: collision with root package name */
    public ScheduledFuture f4007f;

    /* renamed from: g  reason: collision with root package name */
    public ScheduledFuture f4008g;

    /* renamed from: h  reason: collision with root package name */
    public final t2 f4009h;

    /* renamed from: i  reason: collision with root package name */
    public final t2 f4010i;

    /* renamed from: j  reason: collision with root package name */
    public final long f4011j;

    /* renamed from: k  reason: collision with root package name */
    public final long f4012k;

    static {
        TimeUnit.MILLISECONDS.toNanos(10L);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, g1.i] */
    public s2(r2 r2Var, ScheduledExecutorService scheduledExecutorService, long j5, long j6, boolean z5) {
        ?? obj = new Object();
        this.f4006e = 1;
        this.f4009h = new t2(new p2(this, 0));
        this.f4010i = new t2(new p2(this, 1));
        this.c = r2Var;
        m2.d0.j(scheduledExecutorService, "scheduler");
        this.f4003a = scheduledExecutorService;
        this.f4004b = obj;
        this.f4011j = j5;
        this.f4012k = j6;
        this.f4005d = z5;
        obj.f1349a = false;
        obj.b();
    }

    public final synchronized void a() {
        try {
            g1.i iVar = this.f4004b;
            boolean z5 = false;
            iVar.f1349a = false;
            iVar.b();
            int i5 = this.f4006e;
            if (i5 == 2) {
                this.f4006e = 3;
            } else if (i5 == 4 || i5 == 5) {
                ScheduledFuture scheduledFuture = this.f4007f;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                if (this.f4006e == 5) {
                    this.f4006e = 1;
                    return;
                }
                this.f4006e = 2;
                if (this.f4008g == null) {
                    z5 = true;
                }
                m2.d0.n("There should be no outstanding pingFuture", z5);
                this.f4008g = this.f4003a.schedule(this.f4010i, this.f4011j, TimeUnit.NANOSECONDS);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        try {
            int i5 = this.f4006e;
            if (i5 == 1) {
                this.f4006e = 2;
                if (this.f4008g == null) {
                    ScheduledExecutorService scheduledExecutorService = this.f4003a;
                    t2 t2Var = this.f4010i;
                    long j5 = this.f4011j;
                    g1.i iVar = this.f4004b;
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    this.f4008g = scheduledExecutorService.schedule(t2Var, j5 - iVar.a(timeUnit), timeUnit);
                }
            } else if (i5 == 5) {
                this.f4006e = 4;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
        if (this.f4005d) {
            b();
        }
    }
}
