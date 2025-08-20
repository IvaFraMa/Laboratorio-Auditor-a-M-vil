package e2;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.Semaphore;
/* loaded from: classes.dex */
public final class r implements Executor {
    public final Executor c;

    /* renamed from: d  reason: collision with root package name */
    public final Semaphore f1097d = new Semaphore(4);

    public r(Executor executor) {
        this.c = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (this.f1097d.tryAcquire()) {
            try {
                this.c.execute(new q.b(this, 28, runnable));
                return;
            } catch (RejectedExecutionException unused) {
            }
        }
        runnable.run();
    }
}
