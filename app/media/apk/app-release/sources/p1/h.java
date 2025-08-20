package p1;

import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
/* loaded from: classes.dex */
public final /* synthetic */ class h implements g2.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2394a;

    @Override // g2.c
    public final Object get() {
        switch (this.f2394a) {
            case 0:
                return Collections.emptySet();
            case 1:
                return null;
            case 2:
                p pVar = ExecutorsRegistrar.f631a;
                StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 23) {
                    detectNetwork.detectResourceMismatches();
                    if (i5 >= 26) {
                        detectNetwork.detectUnbufferedIo();
                    }
                }
                return new q1.g(Executors.newFixedThreadPool(4, new q1.a("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f633d.get());
            case 3:
                p pVar2 = ExecutorsRegistrar.f631a;
                return new q1.g(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new q1.a("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f633d.get());
            case 4:
                p pVar3 = ExecutorsRegistrar.f631a;
                return new q1.g(Executors.newCachedThreadPool(new q1.a("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.f633d.get());
            default:
                p pVar4 = ExecutorsRegistrar.f631a;
                return Executors.newSingleThreadScheduledExecutor(new q1.a("Firebase Scheduler", 0, null));
        }
    }
}
