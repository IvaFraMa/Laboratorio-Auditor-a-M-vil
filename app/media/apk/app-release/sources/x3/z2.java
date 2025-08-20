package x3;

import java.lang.Thread;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class z2 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4149a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f4150b;

    public /* synthetic */ z2(int i5, Object obj) {
        this.f4149a = i5;
        this.f4150b = obj;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        switch (this.f4149a) {
            case 0:
                Logger logger = n3.f3887d0;
                Level level = Level.SEVERE;
                StringBuilder sb = new StringBuilder("[");
                n3 n3Var = (n3) this.f4150b;
                sb.append(n3Var.f3894a);
                sb.append("] Uncaught exception in the SynchronizationContext. Panic!");
                logger.log(level, sb.toString(), th);
                if (!n3Var.f3920z) {
                    n3Var.f3920z = true;
                    n3Var.C(true);
                    n3Var.H(false);
                    y2 y2Var = new y2(n3Var, th);
                    n3Var.f3919y = y2Var;
                    n3Var.E.j(y2Var);
                    n3Var.Q.u(null);
                    n3Var.O.h(4, "PANIC! Entering TRANSIENT_FAILURE");
                    n3Var.f3912r.b(v3.t.f3271e);
                    return;
                }
                return;
            default:
                throw new v3.a2(v3.y1.d(th).g("Uncaught exception in the SynchronizationContext. Re-thrown."));
        }
    }
}
