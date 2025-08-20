package x3;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final class p2 implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ s2 f3948d;

    public /* synthetic */ p2(s2 s2Var, int i5) {
        this.c = i5;
        this.f3948d = s2Var;
    }

    private void a() {
        s2 s2Var;
        boolean z5;
        synchronized (this.f3948d) {
            s2Var = this.f3948d;
            if (s2Var.f4006e != 6) {
                s2Var.f4006e = 6;
                z5 = true;
            } else {
                z5 = false;
            }
        }
        if (z5) {
            r2 r2Var = s2Var.c;
            r2Var.getClass();
            r2Var.f3991a.c(v3.y1.f3324n.g("Keepalive failed. The connection is likely gone"));
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        switch (this.c) {
            case 0:
                a();
                return;
            default:
                synchronized (this.f3948d) {
                    try {
                        s2 s2Var = this.f3948d;
                        s2Var.f4008g = null;
                        int i5 = s2Var.f4006e;
                        if (i5 == 2) {
                            s2Var.f4006e = 4;
                            s2Var.f4007f = s2Var.f4003a.schedule(s2Var.f4009h, s2Var.f4012k, TimeUnit.NANOSECONDS);
                            z5 = true;
                        } else {
                            if (i5 == 3) {
                                ScheduledExecutorService scheduledExecutorService = s2Var.f4003a;
                                t2 t2Var = s2Var.f4010i;
                                long j5 = s2Var.f4011j;
                                g1.i iVar = s2Var.f4004b;
                                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                                s2Var.f4008g = scheduledExecutorService.schedule(t2Var, j5 - iVar.a(timeUnit), timeUnit);
                                this.f3948d.f4006e = 2;
                            }
                            z5 = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z5) {
                    r2 r2Var = this.f3948d.c;
                    r2Var.getClass();
                    r2Var.f3991a.e(new q2(r2Var));
                    return;
                }
                return;
        }
    }
}
