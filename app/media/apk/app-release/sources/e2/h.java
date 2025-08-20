package e2;

import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
/* loaded from: classes.dex */
public final class h implements Executor {
    public final Semaphore c = new Semaphore(0);

    /* renamed from: d  reason: collision with root package name */
    public int f1077d = 0;

    public final void a() {
        try {
            this.c.acquire(this.f1077d);
            this.f1077d = 0;
        } catch (InterruptedException e6) {
            Thread.currentThread().interrupt();
            z3.d.q("Interrupted while waiting for background task", e6);
            throw null;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f1077d++;
        m.c.execute(new q.b(this, 26, runnable));
    }
}
