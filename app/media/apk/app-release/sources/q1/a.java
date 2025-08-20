package q1;

import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public final class a implements ThreadFactory {

    /* renamed from: g  reason: collision with root package name */
    public static final ThreadFactory f2513g = Executors.defaultThreadFactory();
    public final AtomicLong c = new AtomicLong();

    /* renamed from: d  reason: collision with root package name */
    public final String f2514d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2515e;

    /* renamed from: f  reason: collision with root package name */
    public final StrictMode.ThreadPolicy f2516f;

    public a(String str, int i5, StrictMode.ThreadPolicy threadPolicy) {
        this.f2514d = str;
        this.f2515e = i5;
        this.f2516f = threadPolicy;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = f2513g.newThread(new q.b(this, 9, runnable));
        newThread.setName(String.format(Locale.ROOT, "%s Thread #%d", this.f2514d, Long.valueOf(this.c.getAndIncrement())));
        return newThread;
    }
}
