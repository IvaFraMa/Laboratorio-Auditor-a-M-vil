package e2;

import java.lang.Thread;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final class e implements Executor {
    public final c c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1062d;

    /* renamed from: e  reason: collision with root package name */
    public final Thread f1063e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ g f1064f;

    public e(g gVar) {
        this.f1064f = gVar;
        d dVar = new d(this);
        Thread newThread = Executors.defaultThreadFactory().newThread(dVar);
        this.f1063e = newThread;
        newThread.setName("FirestoreWorker");
        newThread.setDaemon(true);
        newThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: e2.b
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                e.this.f1064f.c(th);
            }
        });
        c cVar = new c(this, dVar);
        this.c = cVar;
        cVar.setKeepAliveTime(3L, TimeUnit.SECONDS);
        this.f1062d = false;
    }

    public final f1.p a(Callable callable) {
        f1.i iVar = new f1.i();
        try {
            execute(new q.b(iVar, 25, callable));
        } catch (RejectedExecutionException unused) {
            z3.d.p(2, g.class.getSimpleName(), "Refused to enqueue task after panic", new Object[0]);
        }
        return iVar.f1234a;
    }

    public final synchronized boolean b() {
        return this.f1062d;
    }

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(Runnable runnable) {
        if (!this.f1062d) {
            this.c.execute(runnable);
        }
    }
}
