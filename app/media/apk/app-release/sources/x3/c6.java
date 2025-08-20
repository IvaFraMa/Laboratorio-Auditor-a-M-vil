package x3;

import java.util.IdentityHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final class c6 {

    /* renamed from: d  reason: collision with root package name */
    public static final c6 f3644d = new c6(new v3.x0(15));

    /* renamed from: a  reason: collision with root package name */
    public final IdentityHashMap f3645a = new IdentityHashMap();

    /* renamed from: b  reason: collision with root package name */
    public final v3.x0 f3646b;
    public ScheduledExecutorService c;

    public c6(v3.x0 x0Var) {
        this.f3646b = x0Var;
    }

    public static Object a(b6 b6Var) {
        Object obj;
        c6 c6Var = f3644d;
        synchronized (c6Var) {
            try {
                a6 a6Var = (a6) c6Var.f3645a.get(b6Var);
                if (a6Var == null) {
                    v3.x0 x0Var = (v3.x0) b6Var;
                    a6Var = new a6(x0Var.d());
                    c6Var.f3645a.put(x0Var, a6Var);
                }
                ScheduledFuture scheduledFuture = a6Var.c;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                    a6Var.c = null;
                }
                a6Var.f3609b++;
                obj = a6Var.f3608a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public static void b(b6 b6Var, Executor executor) {
        boolean z5;
        boolean z6;
        c6 c6Var = f3644d;
        synchronized (c6Var) {
            try {
                a6 a6Var = (a6) c6Var.f3645a.get(b6Var);
                if (a6Var != null) {
                    boolean z7 = false;
                    if (executor == a6Var.f3608a) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    m2.d0.d("Releasing the wrong instance", z5);
                    if (a6Var.f3609b > 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    m2.d0.n("Refcount has already reached zero", z6);
                    int i5 = a6Var.f3609b - 1;
                    a6Var.f3609b = i5;
                    if (i5 == 0) {
                        if (a6Var.c == null) {
                            z7 = true;
                        }
                        m2.d0.n("Destroy task already scheduled", z7);
                        if (c6Var.c == null) {
                            c6Var.f3646b.getClass();
                            c6Var.c = Executors.newSingleThreadScheduledExecutor(t1.e("grpc-shared-destroyer-%d"));
                        }
                        a6Var.c = c6Var.c.schedule(new t2(new a(c6Var, a6Var, b6Var, executor, 3)), 1L, TimeUnit.SECONDS);
                    }
                } else {
                    throw new IllegalArgumentException("No cached instance found for " + b6Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
