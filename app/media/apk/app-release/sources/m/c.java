package m;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
/* loaded from: classes.dex */
public final class c implements Executor {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final Handler f1951d;

    public c() {
        this.c = 1;
        this.f1951d = new w0.e(Looper.getMainLooper(), 1);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i5 = this.c;
        Handler handler = this.f1951d;
        switch (i5) {
            case 0:
                runnable.getClass();
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            default:
                handler.post(runnable);
                return;
        }
    }

    public c(Handler handler) {
        this.c = 0;
        this.f1951d = handler;
    }
}
