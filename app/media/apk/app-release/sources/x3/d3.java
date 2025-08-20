package x3;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class d3 implements Executor {
    public final d6 c;

    /* renamed from: d  reason: collision with root package name */
    public Executor f3654d;

    public d3(d6 d6Var) {
        this.c = d6Var;
    }

    public final synchronized void a() {
        Executor executor = this.f3654d;
        if (executor != null) {
            c6.b(this.c.f3667a, executor);
            this.f3654d = null;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Executor executor;
        synchronized (this) {
            try {
                if (this.f3654d == null) {
                    Executor executor2 = (Executor) c6.a(this.c.f3667a);
                    Executor executor3 = this.f3654d;
                    if (executor2 != null) {
                        this.f3654d = executor2;
                    } else {
                        throw new NullPointerException(x4.x.t("%s.getObject()", executor3));
                    }
                }
                executor = this.f3654d;
            } catch (Throwable th) {
                throw th;
            }
        }
        executor.execute(runnable);
    }
}
