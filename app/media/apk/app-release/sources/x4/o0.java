package x4;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
/* loaded from: classes.dex */
public final class o0 extends r0 {

    /* renamed from: h  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f4208h = AtomicIntegerFieldUpdater.newUpdater(o0.class, "_invoked");
    private volatile int _invoked;

    /* renamed from: g  reason: collision with root package name */
    public final p4.l f4209g;

    public o0(p4.l lVar) {
        this.f4209g = lVar;
    }

    @Override // p4.l
    public final /* bridge */ /* synthetic */ Object h(Object obj) {
        o((Throwable) obj);
        return g4.i.f1357a;
    }

    @Override // x4.t0
    public final void o(Throwable th) {
        if (f4208h.compareAndSet(this, 0, 1)) {
            this.f4209g.h(th);
        }
    }
}
