package x3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
/* loaded from: classes.dex */
public final class v5 extends n {
    public final AtomicIntegerFieldUpdater c;

    public v5(AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        this.c = atomicIntegerFieldUpdater;
    }

    @Override // x3.n
    public final boolean t(x5 x5Var) {
        return this.c.compareAndSet(x5Var, 0, -1);
    }

    @Override // x3.n
    public final void u(x5 x5Var) {
        this.c.set(x5Var, 0);
    }
}
