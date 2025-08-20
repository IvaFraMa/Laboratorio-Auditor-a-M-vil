package x3;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class z1 {

    /* renamed from: g  reason: collision with root package name */
    public static final Logger f4143g = Logger.getLogger(z1.class.getName());

    /* renamed from: a  reason: collision with root package name */
    public final long f4144a;

    /* renamed from: b  reason: collision with root package name */
    public final g1.i f4145b;
    public LinkedHashMap c = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    public boolean f4146d;

    /* renamed from: e  reason: collision with root package name */
    public Throwable f4147e;

    /* renamed from: f  reason: collision with root package name */
    public long f4148f;

    public z1(long j5, g1.i iVar) {
        this.f4144a = j5;
        this.f4145b = iVar;
    }

    public final void a(q2 q2Var) {
        Runnable x1Var;
        k1.a aVar = k1.a.c;
        synchronized (this) {
            try {
                if (!this.f4146d) {
                    this.c.put(q2Var, aVar);
                    return;
                }
                Throwable th = this.f4147e;
                if (th != null) {
                    x1Var = new y1(q2Var, th, 0);
                } else {
                    x1Var = new x1(0, this.f4148f, q2Var);
                }
                try {
                    aVar.execute(x1Var);
                } catch (Throwable th2) {
                    f4143g.log(Level.SEVERE, "Failed to execute PingCallback", th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void b() {
        synchronized (this) {
            try {
                if (this.f4146d) {
                    return;
                }
                this.f4146d = true;
                long a6 = this.f4145b.a(TimeUnit.NANOSECONDS);
                this.f4148f = a6;
                LinkedHashMap linkedHashMap = this.c;
                this.c = null;
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    try {
                        ((Executor) entry.getValue()).execute(new x1(0, a6, (q2) entry.getKey()));
                    } catch (Throwable th) {
                        f4143g.log(Level.SEVERE, "Failed to execute PingCallback", th);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(v3.z1 z1Var) {
        synchronized (this) {
            try {
                if (this.f4146d) {
                    return;
                }
                this.f4146d = true;
                this.f4147e = z1Var;
                LinkedHashMap linkedHashMap = this.c;
                this.c = null;
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    try {
                        ((Executor) entry.getValue()).execute(new y1((q2) entry.getKey(), z1Var, 0));
                    } catch (Throwable th) {
                        f4143g.log(Level.SEVERE, "Failed to execute PingCallback", th);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
