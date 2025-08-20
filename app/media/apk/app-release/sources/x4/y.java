package x4;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
/* loaded from: classes.dex */
public final class y extends g0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: k  reason: collision with root package name */
    public static final y f4228k;

    /* renamed from: l  reason: collision with root package name */
    public static final long f4229l;

    /* JADX WARN: Type inference failed for: r0v0, types: [x4.y, x4.g0, x4.h0] */
    static {
        Long l5;
        ?? g0Var = new g0();
        f4228k = g0Var;
        g0Var.S(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l5 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l5 = 1000L;
        }
        f4229l = timeUnit.toNanos(l5.longValue());
    }

    @Override // x4.h0
    public final Thread R() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }

    @Override // x4.g0
    public final void U(Runnable runnable) {
        if (debugStatus != 4) {
            super.U(runnable);
            return;
        }
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final synchronized void Y() {
        int i5 = debugStatus;
        if (i5 != 2 && i5 != 3) {
            return;
        }
        debugStatus = 3;
        g0.f4184h.set(this, null);
        g0.f4185i.set(this, null);
        notifyAll();
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean W;
        g1.f4187a.set(this);
        try {
            synchronized (this) {
                int i5 = debugStatus;
                if (i5 != 2 && i5 != 3) {
                    debugStatus = 1;
                    notifyAll();
                    long j5 = Long.MAX_VALUE;
                    while (true) {
                        Thread.interrupted();
                        long X = X();
                        if (X == Long.MAX_VALUE) {
                            long nanoTime = System.nanoTime();
                            if (j5 == Long.MAX_VALUE) {
                                j5 = f4229l + nanoTime;
                            }
                            long j6 = j5 - nanoTime;
                            if (j6 <= 0) {
                                _thread = null;
                                Y();
                                if (!W()) {
                                    R();
                                    return;
                                }
                                return;
                            } else if (X > j6) {
                                X = j6;
                            }
                        } else {
                            j5 = Long.MAX_VALUE;
                        }
                        if (X > 0) {
                            int i6 = debugStatus;
                            if (i6 == 2 || i6 == 3) {
                                break;
                            }
                            LockSupport.parkNanos(this, X);
                        }
                    }
                    if (!W) {
                        return;
                    }
                    return;
                }
                _thread = null;
                Y();
                if (!W()) {
                    R();
                }
            }
        } finally {
            _thread = null;
            Y();
            if (!W()) {
                R();
            }
        }
    }

    @Override // x4.g0, x4.h0
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
