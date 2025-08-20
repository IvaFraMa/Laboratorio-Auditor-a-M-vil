package h;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import x4.x;
/* loaded from: classes.dex */
public abstract class h implements Future {

    /* renamed from: f  reason: collision with root package name */
    public static final boolean f1370f = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: g  reason: collision with root package name */
    public static final Logger f1371g = Logger.getLogger(h.class.getName());

    /* renamed from: h  reason: collision with root package name */
    public static final x f1372h;

    /* renamed from: i  reason: collision with root package name */
    public static final Object f1373i;
    public volatile Object c;

    /* renamed from: d  reason: collision with root package name */
    public volatile d f1374d;

    /* renamed from: e  reason: collision with root package name */
    public volatile g f1375e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [x4.x] */
    /* JADX WARN: Type inference failed for: r2v7 */
    static {
        e eVar;
        try {
            th = null;
            eVar = new e(AtomicReferenceFieldUpdater.newUpdater(g.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(g.class, g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(h.class, g.class, "e"), AtomicReferenceFieldUpdater.newUpdater(h.class, d.class, "d"), AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "c"));
        } catch (Throwable th) {
            th = th;
            eVar = new Object();
        }
        f1372h = eVar;
        if (th != null) {
            f1371g.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f1373i = new Object();
    }

    public static void c(h hVar) {
        g gVar;
        d dVar;
        do {
            gVar = hVar.f1375e;
        } while (!f1372h.e(hVar, gVar, g.c));
        while (gVar != null) {
            Thread thread = gVar.f1368a;
            if (thread != null) {
                gVar.f1368a = null;
                LockSupport.unpark(thread);
            }
            gVar = gVar.f1369b;
        }
        hVar.b();
        do {
            dVar = hVar.f1374d;
        } while (!f1372h.c(hVar, dVar));
        d dVar2 = null;
        while (dVar != null) {
            d dVar3 = dVar.f1363a;
            dVar.f1363a = dVar2;
            dVar2 = dVar;
            dVar = dVar3;
        }
        while (dVar2 != null) {
            dVar2 = dVar2.f1363a;
            try {
                throw null;
                break;
            } catch (RuntimeException e6) {
                f1371g.log(Level.SEVERE, "RuntimeException while executing runnable null with executor null", (Throwable) e6);
            }
        }
    }

    public static Object d(Object obj) {
        if (!(obj instanceof a)) {
            if (!(obj instanceof c)) {
                if (obj == f1373i) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((c) obj).f1361a);
        }
        Throwable th = ((a) obj).f1360b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(th);
        throw cancellationException;
    }

    public final void a(StringBuilder sb) {
        Object obj;
        String valueOf;
        String str = "]";
        boolean z5 = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z5 = true;
                } catch (Throwable th) {
                    if (z5) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                str = "CANCELLED";
                sb.append(str);
                return;
            } catch (RuntimeException e6) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e6.getClass());
                str = " thrown from get()]";
                sb.append(str);
                return;
            } catch (ExecutionException e7) {
                sb.append("FAILURE, cause=[");
                sb.append(e7.getCause());
                sb.append(str);
                return;
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        if (obj == this) {
            valueOf = "this future";
        } else {
            valueOf = String.valueOf(obj);
        }
        sb.append(valueOf);
        sb.append("]");
    }

    public void b() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        Object obj = this.c;
        if (obj == null) {
            if (f1372h.d(this, obj, f1370f ? new a(new CancellationException("Future.cancel() was called."), z5) : z5 ? a.c : a.f1358d)) {
                c(this);
                return true;
            }
        }
        return false;
    }

    public final void e(g gVar) {
        gVar.f1368a = null;
        while (true) {
            g gVar2 = this.f1375e;
            if (gVar2 == g.c) {
                return;
            }
            g gVar3 = null;
            while (gVar2 != null) {
                g gVar4 = gVar2.f1369b;
                if (gVar2.f1368a != null) {
                    gVar3 = gVar2;
                } else if (gVar3 != null) {
                    gVar3.f1369b = gVar4;
                    if (gVar3.f1368a == null) {
                        break;
                    }
                } else if (!f1372h.e(this, gVar2, gVar4)) {
                    break;
                }
                gVar2 = gVar4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.c;
        if ((obj2 != null) && true) {
            return d(obj2);
        }
        g gVar = this.f1375e;
        g gVar2 = g.c;
        if (gVar != gVar2) {
            g gVar3 = new g();
            do {
                x xVar = f1372h;
                xVar.A(gVar3, gVar);
                if (xVar.e(this, gVar, gVar3)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            e(gVar3);
                            throw new InterruptedException();
                        }
                        obj = this.c;
                    } while (!((obj != null) & true));
                    return d(obj);
                }
                gVar = this.f1375e;
            } while (gVar != gVar2);
            return d(this.c);
        }
        return d(this.c);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.c instanceof a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (this.c != null) & true;
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.c instanceof a) {
            str2 = "CANCELLED";
        } else {
            if (!isDone()) {
                try {
                    if (this instanceof ScheduledFuture) {
                        str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                    } else {
                        str = null;
                    }
                } catch (RuntimeException e6) {
                    str = "Exception thrown from implementation: " + e6.getClass();
                }
                if (str != null && !str.isEmpty()) {
                    sb.append("PENDING, info=[");
                    sb.append(str);
                    sb.append("]");
                    sb.append("]");
                    return sb.toString();
                }
                str2 = isDone() ? "PENDING" : "PENDING";
            }
            a(sb);
            sb.append("]");
            return sb.toString();
        }
        sb.append(str2);
        sb.append("]");
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x009f -> B:36:0x006e). Please submit an issue!!! */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object get(long r18, java.util.concurrent.TimeUnit r20) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h.h.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }
}
