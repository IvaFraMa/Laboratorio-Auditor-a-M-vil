package e2;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadFactory;
/* loaded from: classes.dex */
public final class d implements Runnable, ThreadFactory {
    public final CountDownLatch c = new CountDownLatch(1);

    /* renamed from: d  reason: collision with root package name */
    public Runnable f1060d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ e f1061e;

    public d(e eVar) {
        this.f1061e = eVar;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        boolean z5;
        if (this.f1060d == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("Only one thread may be created in an AsyncQueue.", z5, new Object[0]);
        this.f1060d = runnable;
        this.c.countDown();
        return this.f1061e.f1063e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.c.await();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
        this.f1060d.run();
    }
}
