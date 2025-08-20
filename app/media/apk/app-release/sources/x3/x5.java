package x3;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class x5 implements Executor, Runnable {

    /* renamed from: f  reason: collision with root package name */
    public static final Logger f4117f = Logger.getLogger(x5.class.getName());

    /* renamed from: g  reason: collision with root package name */
    public static final n f4118g;
    public final Executor c;

    /* renamed from: d  reason: collision with root package name */
    public final ConcurrentLinkedQueue f4119d = new ConcurrentLinkedQueue();

    /* renamed from: e  reason: collision with root package name */
    public volatile int f4120e = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [x3.n] */
    /* JADX WARN: Type inference failed for: r1v6 */
    static {
        v5 v5Var;
        try {
            v5Var = new v5(AtomicIntegerFieldUpdater.newUpdater(x5.class, "e"));
        } catch (Throwable th) {
            f4117f.log(Level.SEVERE, "FieldUpdaterAtomicHelper failed", th);
            v5Var = new Object();
        }
        f4118g = v5Var;
    }

    public x5(Executor executor) {
        m2.d0.j(executor, "'executor' must not be null.");
        this.c = executor;
    }

    public final void a(Runnable runnable) {
        n nVar = f4118g;
        if (nVar.t(this)) {
            try {
                this.c.execute(this);
            } catch (Throwable th) {
                if (runnable != null) {
                    this.f4119d.remove(runnable);
                }
                nVar.u(this);
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f4119d;
        m2.d0.j(runnable, "'r' must not be null.");
        concurrentLinkedQueue.add(runnable);
        a(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        n nVar = f4118g;
        while (true) {
            concurrentLinkedQueue = this.f4119d;
            try {
                Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                if (runnable == null) {
                    break;
                }
                try {
                    runnable.run();
                } catch (RuntimeException e6) {
                    Logger logger = f4117f;
                    Level level = Level.SEVERE;
                    logger.log(level, "Exception while executing runnable " + runnable, (Throwable) e6);
                }
            } catch (Throwable th) {
                nVar.u(this);
                throw th;
            }
        }
        nVar.u(this);
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        a(null);
    }
}
