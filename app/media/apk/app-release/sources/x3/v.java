package x3;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class v implements p5 {

    /* renamed from: f  reason: collision with root package name */
    public static final Logger f4071f = Logger.getLogger(v.class.getName());

    /* renamed from: a  reason: collision with root package name */
    public final ScheduledExecutorService f4072a;

    /* renamed from: b  reason: collision with root package name */
    public final v3.d2 f4073b;
    public final v3.x0 c;

    /* renamed from: d  reason: collision with root package name */
    public j1 f4074d;

    /* renamed from: e  reason: collision with root package name */
    public s3.h1 f4075e;

    public v(v3.x0 x0Var, ScheduledExecutorService scheduledExecutorService, v3.d2 d2Var) {
        this.c = x0Var;
        this.f4072a = scheduledExecutorService;
        this.f4073b = d2Var;
    }

    public final void a(v0 v0Var) {
        this.f4073b.d();
        if (this.f4074d == null) {
            this.c.getClass();
            this.f4074d = v3.x0.g();
        }
        s3.h1 h1Var = this.f4075e;
        if (h1Var == null || !h1Var.d()) {
            long a6 = this.f4074d.a();
            this.f4075e = this.f4073b.c(v0Var, a6, TimeUnit.NANOSECONDS, this.f4072a);
            f4071f.log(Level.FINE, "Scheduling DNS resolution backoff for {0}ns", Long.valueOf(a6));
        }
    }
}
