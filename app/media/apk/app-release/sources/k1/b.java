package k1;

import java.lang.Thread;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public final class b implements ThreadFactory {
    public final /* synthetic */ ThreadFactory c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f1860d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ AtomicLong f1861e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Boolean f1862f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ Integer f1863g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ Thread.UncaughtExceptionHandler f1864h;

    public b(ThreadFactory threadFactory, String str, AtomicLong atomicLong, Boolean bool, Integer num, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.c = threadFactory;
        this.f1860d = str;
        this.f1861e = atomicLong;
        this.f1862f = bool;
        this.f1863g = num;
        this.f1864h = uncaughtExceptionHandler;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.c.newThread(runnable);
        Objects.requireNonNull(newThread);
        String str = this.f1860d;
        if (str != null) {
            AtomicLong atomicLong = this.f1861e;
            Objects.requireNonNull(atomicLong);
            newThread.setName(String.format(Locale.ROOT, str, Long.valueOf(atomicLong.getAndIncrement())));
        }
        Boolean bool = this.f1862f;
        if (bool != null) {
            newThread.setDaemon(bool.booleanValue());
        }
        Integer num = this.f1863g;
        if (num != null) {
            newThread.setPriority(num.intValue());
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f1864h;
        if (uncaughtExceptionHandler != null) {
            newThread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
        }
        return newThread;
    }
}
