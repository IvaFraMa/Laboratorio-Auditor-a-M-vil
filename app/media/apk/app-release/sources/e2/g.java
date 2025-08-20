package e2;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import z1.w0;
/* loaded from: classes.dex */
public final class g {
    public final ArrayList c = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f1076b = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    public final e f1075a = new e(this);

    public final f1.p a(Runnable runnable) {
        return this.f1075a.a(new a(runnable, 0));
    }

    public final w0 b(f fVar, long j5, Runnable runnable) {
        if (this.c.contains(fVar)) {
            j5 = 0;
        }
        w0 w0Var = new w0(this, fVar, System.currentTimeMillis() + j5, runnable, 0);
        w0Var.i(j5);
        this.f1076b.add(w0Var);
        return w0Var;
    }

    public final void c(Throwable th) {
        this.f1075a.c.shutdownNow();
        new Handler(Looper.getMainLooper()).post(new b.a(12, th));
    }

    public final void d() {
        Thread currentThread = Thread.currentThread();
        e eVar = this.f1075a;
        Thread thread = eVar.f1063e;
        if (thread == currentThread) {
            return;
        }
        z3.d.q("We are running on the wrong thread. Expected to be on the AsyncQueue thread %s/%d but was %s/%d", thread.getName(), Long.valueOf(eVar.f1063e.getId()), currentThread.getName(), Long.valueOf(currentThread.getId()));
        throw null;
    }
}
