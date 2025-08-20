package c5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
/* loaded from: classes.dex */
public final class j extends x4.s implements x4.a0 {

    /* renamed from: i  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f543i = AtomicIntegerFieldUpdater.newUpdater(j.class, "runningWorkers");

    /* renamed from: e  reason: collision with root package name */
    public final x4.s f544e;

    /* renamed from: f  reason: collision with root package name */
    public final int f545f;

    /* renamed from: g  reason: collision with root package name */
    public final n f546g;

    /* renamed from: h  reason: collision with root package name */
    public final Object f547h;
    private volatile int runningWorkers;

    public j(d5.k kVar, int i5) {
        x4.a0 a0Var;
        this.f544e = kVar;
        this.f545f = i5;
        if (kVar instanceof x4.a0) {
            a0Var = (x4.a0) kVar;
        } else {
            a0Var = null;
        }
        if (a0Var == null) {
            int i6 = x4.z.f4236a;
        }
        this.f546g = new n();
        this.f547h = new Object();
    }

    @Override // x4.s
    public final void O(i4.j jVar, Runnable runnable) {
        this.f546g.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f543i;
        if (atomicIntegerFieldUpdater.get(this) < this.f545f) {
            synchronized (this.f547h) {
                if (atomicIntegerFieldUpdater.get(this) < this.f545f) {
                    atomicIntegerFieldUpdater.incrementAndGet(this);
                    Runnable Q = Q();
                    if (Q != null) {
                        this.f544e.O(this, new q.o(this, 13, Q));
                    }
                }
            }
        }
    }

    public final Runnable Q() {
        while (true) {
            Runnable runnable = (Runnable) this.f546g.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f547h) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f543i;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f546g.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }
}
