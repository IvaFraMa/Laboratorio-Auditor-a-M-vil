package x3;

import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class t2 implements Runnable {

    /* renamed from: d  reason: collision with root package name */
    public static final Logger f4043d = Logger.getLogger(t2.class.getName());
    public final Runnable c;

    public t2(Runnable runnable) {
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.c;
        try {
            runnable.run();
        } catch (Throwable th) {
            Level level = Level.SEVERE;
            f4043d.log(level, "Exception while executing runnable " + runnable, (Throwable) th);
            Object obj = g1.k.f1351a;
            if (!(th instanceof RuntimeException)) {
                if (!(th instanceof Error)) {
                    throw new AssertionError(th);
                }
                throw th;
            }
            throw ((RuntimeException) th);
        }
    }

    public final String toString() {
        return "LogExceptionRunnable(" + this.c + ")";
    }
}
