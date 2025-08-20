package o0;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: h  reason: collision with root package name */
    public static final Object f2242h = new Object();

    /* renamed from: i  reason: collision with root package name */
    public static g0 f2243i;

    /* renamed from: j  reason: collision with root package name */
    public static HandlerThread f2244j;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f2245a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final Context f2246b;
    public volatile w0.e c;

    /* renamed from: d  reason: collision with root package name */
    public final r0.a f2247d;

    /* renamed from: e  reason: collision with root package name */
    public final long f2248e;

    /* renamed from: f  reason: collision with root package name */
    public final long f2249f;

    /* renamed from: g  reason: collision with root package name */
    public volatile Executor f2250g;

    /* JADX WARN: Type inference failed for: r2v2, types: [w0.e, android.os.Handler] */
    public g0(Context context, Looper looper) {
        f0 f0Var = new f0(this);
        this.f2246b = context.getApplicationContext();
        ?? handler = new Handler(looper, f0Var);
        Looper.getMainLooper();
        this.c = handler;
        if (r0.a.c == null) {
            synchronized (r0.a.f2601b) {
                try {
                    if (r0.a.c == null) {
                        r0.a.c = new r0.a();
                    }
                } finally {
                }
            }
        }
        r0.a aVar = r0.a.c;
        t0.a.k(aVar);
        this.f2247d = aVar;
        this.f2248e = 5000L;
        this.f2249f = 300000L;
        this.f2250g = null;
    }

    public static HandlerThread a() {
        synchronized (f2242h) {
            try {
                HandlerThread handlerThread = f2244j;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                f2244j = handlerThread2;
                handlerThread2.start();
                return f2244j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(String str, String str2, z zVar, boolean z5) {
        d0 d0Var = new d0(str, str2, z5);
        synchronized (this.f2245a) {
            try {
                e0 e0Var = (e0) this.f2245a.get(d0Var);
                if (e0Var != null) {
                    if (e0Var.f2216a.containsKey(zVar)) {
                        e0Var.f2216a.remove(zVar);
                        if (e0Var.f2216a.isEmpty()) {
                            this.c.sendMessageDelayed(this.c.obtainMessage(0, d0Var), this.f2248e);
                        }
                    } else {
                        throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=".concat(d0Var.toString()));
                    }
                } else {
                    throw new IllegalStateException("Nonexistent connection status for service config: ".concat(d0Var.toString()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c(d0 d0Var, z zVar, String str) {
        boolean z5;
        synchronized (this.f2245a) {
            try {
                e0 e0Var = (e0) this.f2245a.get(d0Var);
                Executor executor = this.f2250g;
                if (e0Var == null) {
                    e0Var = new e0(this, d0Var);
                    e0Var.f2216a.put(zVar, zVar);
                    e0Var.a(str, executor);
                    this.f2245a.put(d0Var, e0Var);
                } else {
                    this.c.removeMessages(0, d0Var);
                    if (!e0Var.f2216a.containsKey(zVar)) {
                        e0Var.f2216a.put(zVar, zVar);
                        int i5 = e0Var.f2217b;
                        if (i5 != 1) {
                            if (i5 == 2) {
                                e0Var.a(str, executor);
                            }
                        } else {
                            zVar.onServiceConnected(e0Var.f2220f, e0Var.f2218d);
                        }
                    } else {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=".concat(d0Var.toString()));
                    }
                }
                z5 = e0Var.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z5;
    }
}
