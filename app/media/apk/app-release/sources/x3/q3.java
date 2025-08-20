package x3;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class q3 extends WeakReference {

    /* renamed from: f  reason: collision with root package name */
    public static final boolean f3978f = Boolean.parseBoolean(System.getProperty("io.grpc.ManagedChannel.enableAllocationTracking", "true"));

    /* renamed from: g  reason: collision with root package name */
    public static final RuntimeException f3979g;

    /* renamed from: a  reason: collision with root package name */
    public final ReferenceQueue f3980a;

    /* renamed from: b  reason: collision with root package name */
    public final ConcurrentMap f3981b;
    public final String c;

    /* renamed from: d  reason: collision with root package name */
    public final SoftReference f3982d;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicBoolean f3983e;

    static {
        RuntimeException runtimeException = new RuntimeException("ManagedChannel allocation site not recorded.  Set -Dio.grpc.ManagedChannel.enableAllocationTracking=true to enable it");
        runtimeException.setStackTrace(new StackTraceElement[0]);
        f3979g = runtimeException;
    }

    public q3(r3 r3Var, n3 n3Var, ReferenceQueue referenceQueue, ConcurrentHashMap concurrentHashMap) {
        super(r3Var, referenceQueue);
        this.f3983e = new AtomicBoolean();
        this.f3982d = new SoftReference(f3978f ? new RuntimeException("ManagedChannel allocation site") : f3979g);
        this.c = n3Var.toString();
        this.f3980a = referenceQueue;
        this.f3981b = concurrentHashMap;
        concurrentHashMap.put(this, this);
        a(referenceQueue);
    }

    public static void a(ReferenceQueue referenceQueue) {
        while (true) {
            q3 q3Var = (q3) referenceQueue.poll();
            if (q3Var != null) {
                SoftReference softReference = q3Var.f3982d;
                RuntimeException runtimeException = (RuntimeException) softReference.get();
                super.clear();
                q3Var.f3981b.remove(q3Var);
                softReference.clear();
                if (!q3Var.f3983e.get()) {
                    Level level = Level.SEVERE;
                    Logger logger = r3.f3993e;
                    if (logger.isLoggable(level)) {
                        LogRecord logRecord = new LogRecord(level, "*~*~*~ Previous channel {0} was garbage collected without being shut down! ~*~*~*" + System.getProperty("line.separator") + "    Make sure to call shutdown()/shutdownNow()");
                        logRecord.setLoggerName(logger.getName());
                        logRecord.setParameters(new Object[]{q3Var.c});
                        logRecord.setThrown(runtimeException);
                        logger.log(logRecord);
                    }
                }
            } else {
                return;
            }
        }
    }

    @Override // java.lang.ref.Reference
    public final void clear() {
        super.clear();
        this.f3981b.remove(this);
        this.f3982d.clear();
        a(this.f3980a);
    }
}
