package v3;

import java.lang.Thread;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import x3.z2;
/* loaded from: classes.dex */
public final class d2 implements Executor {
    public final Thread.UncaughtExceptionHandler c;

    /* renamed from: d  reason: collision with root package name */
    public final ConcurrentLinkedQueue f3174d = new ConcurrentLinkedQueue();

    /* renamed from: e  reason: collision with root package name */
    public final AtomicReference f3175e = new AtomicReference();

    public d2(z2 z2Var) {
        this.c = z2Var;
    }

    public final void a() {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        do {
            AtomicReference atomicReference = this.f3175e;
            Thread currentThread = Thread.currentThread();
            while (!atomicReference.compareAndSet(null, currentThread)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            while (true) {
                concurrentLinkedQueue = this.f3174d;
                try {
                    Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                    if (runnable != null) {
                        runnable.run();
                    } else {
                        atomicReference.set(null);
                    }
                } catch (Throwable th) {
                    atomicReference.set(null);
                    throw th;
                }
            }
        } while (!concurrentLinkedQueue.isEmpty());
    }

    public final void b(Runnable runnable) {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f3174d;
        m2.d0.j(runnable, "runnable is null");
        concurrentLinkedQueue.add(runnable);
    }

    public final s3.h1 c(Runnable runnable, long j5, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        c2 c2Var = new c2(runnable);
        return new s3.h1(c2Var, scheduledExecutorService.schedule(new n0.e0(this, c2Var, runnable, 2), j5, timeUnit), 0);
    }

    public final void d() {
        m2.d0.n("Not called from the SynchronizationContext", Thread.currentThread() == this.f3175e.get());
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable);
        a();
    }
}
