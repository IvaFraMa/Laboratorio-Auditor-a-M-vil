package e5;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import m2.d0;
/* loaded from: classes.dex */
public abstract class d extends d0 {

    /* renamed from: l  reason: collision with root package name */
    public static final ReentrantLock f1191l;

    /* renamed from: m  reason: collision with root package name */
    public static final Condition f1192m;

    /* renamed from: n  reason: collision with root package name */
    public static final long f1193n;

    /* renamed from: o  reason: collision with root package name */
    public static final long f1194o;
    public static d p;

    /* renamed from: j  reason: collision with root package name */
    public boolean f1195j;

    /* renamed from: k  reason: collision with root package name */
    public d f1196k;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f1191l = reentrantLock;
        Condition newCondition = reentrantLock.newCondition();
        h4.i.f(newCondition, "lock.newCondition()");
        f1192m = newCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f1193n = millis;
        f1194o = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final boolean F() {
        ReentrantLock reentrantLock = f1191l;
        reentrantLock.lock();
        try {
            if (this.f1195j) {
                this.f1195j = false;
                d dVar = p;
                while (dVar != null) {
                    d dVar2 = dVar.f1196k;
                    if (dVar2 == this) {
                        dVar.f1196k = this.f1196k;
                        this.f1196k = null;
                    } else {
                        dVar = dVar2;
                    }
                }
                reentrantLock.unlock();
                return true;
            }
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    public abstract IOException G(IOException iOException);

    public abstract void H();
}
