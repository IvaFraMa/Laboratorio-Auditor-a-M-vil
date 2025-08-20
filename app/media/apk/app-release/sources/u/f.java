package u;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Context f2983d;

    public /* synthetic */ f(Context context, int i5) {
        this.c = i5;
        this.f2983d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.c;
        Context context = this.f2983d;
        switch (i5) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new f(context, 1));
                return;
            default:
                e.p(context, new d.a(5), e.f2974a, false);
                return;
        }
    }
}
