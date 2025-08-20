package g0;

import android.app.Activity;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
/* loaded from: classes.dex */
public final class k implements a {

    /* renamed from: a  reason: collision with root package name */
    public final a f1325a;

    /* renamed from: b  reason: collision with root package name */
    public final ReentrantLock f1326b = new ReentrantLock();
    public final WeakHashMap c = new WeakHashMap();

    public k(m mVar) {
        this.f1325a = mVar;
    }

    @Override // g0.a
    public final void a(Activity activity, d0.o oVar) {
        h4.i.g(activity, "activity");
        h4.i.g(oVar, "newLayout");
        ReentrantLock reentrantLock = this.f1326b;
        reentrantLock.lock();
        WeakHashMap weakHashMap = this.c;
        try {
            if (h4.i.b(oVar, (d0.o) weakHashMap.get(activity))) {
                return;
            }
            d0.o oVar2 = (d0.o) weakHashMap.put(activity, oVar);
            reentrantLock.unlock();
            this.f1325a.a(activity, oVar);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void b(Activity activity) {
        h4.i.g(activity, "activity");
        ReentrantLock reentrantLock = this.f1326b;
        reentrantLock.lock();
        try {
            this.c.put(activity, null);
        } finally {
            reentrantLock.unlock();
        }
    }
}
