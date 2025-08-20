package x3;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
/* loaded from: classes.dex */
public final class a implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f3563d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f3564e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f3565f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ Object f3566g;

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, Object obj4, int i5) {
        this.c = i5;
        this.f3566g = obj;
        this.f3563d = obj2;
        this.f3564e = obj3;
        this.f3565f = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.c) {
            case 0:
                ((b) this.f3566g).g((v3.y1) this.f3563d, (j0) this.f3564e, (v3.j1) this.f3565f);
                return;
            case 1:
                ((d1) this.f3566g).f3650a.c((v3.y1) this.f3563d, (j0) this.f3564e, (v3.j1) this.f3565f);
                return;
            case 2:
                a3 a3Var = (a3) this.f3566g;
                a3Var.f3604z = true;
                a3Var.f3599u.c((v3.y1) this.f3563d, (j0) this.f3564e, (v3.j1) this.f3565f);
                return;
            default:
                synchronized (((c6) this.f3566g)) {
                    try {
                        if (((a6) this.f3563d).f3609b == 0) {
                            Object obj = this.f3565f;
                            int i5 = ((v3.x0) ((b6) this.f3564e)).f3306a;
                            switch (i5) {
                                case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                                    Executor executor = (Executor) obj;
                                    switch (i5) {
                                        case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                                            ((ExecutorService) executor).shutdown();
                                            break;
                                        default:
                                            ((ExecutorService) executor).shutdown();
                                            break;
                                    }
                                case 13:
                                    ((ScheduledExecutorService) obj).shutdown();
                                    break;
                                default:
                                    Executor executor2 = (Executor) obj;
                                    switch (i5) {
                                        case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                                            ((ExecutorService) executor2).shutdown();
                                            break;
                                        default:
                                            ((ExecutorService) executor2).shutdown();
                                            break;
                                    }
                            }
                            ((c6) this.f3566g).f3645a.remove((b6) this.f3564e);
                            if (((c6) this.f3566g).f3645a.isEmpty()) {
                                ((c6) this.f3566g).c.shutdown();
                                ((c6) this.f3566g).c = null;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }
}
