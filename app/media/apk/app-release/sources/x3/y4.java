package x3;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final class y4 implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ e3.d f4133d;

    public /* synthetic */ y4(e3.d dVar, int i5) {
        this.c = i5;
        this.f4133d = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.c;
        e3.d dVar = this.f4133d;
        switch (i5) {
            case 0:
                if (!dVar.f1107b) {
                    dVar.f1111g = null;
                    return;
                }
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                long a6 = dVar.f1106a - ((g1.i) dVar.f1110f).a(timeUnit);
                if (a6 > 0) {
                    dVar.f1111g = ((ScheduledExecutorService) dVar.c).schedule(new y4(dVar, 1, 0), a6, timeUnit);
                    return;
                }
                dVar.f1107b = false;
                dVar.f1111g = null;
                ((Runnable) dVar.f1109e).run();
                return;
            default:
                ((Executor) dVar.f1108d).execute(new y4(dVar, 0, 0));
                return;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y4(e3.d dVar, int i5, int i6) {
        this(dVar, 0);
        this.c = i5;
        if (i5 != 1) {
        } else {
            this(dVar, 1);
        }
    }
}
