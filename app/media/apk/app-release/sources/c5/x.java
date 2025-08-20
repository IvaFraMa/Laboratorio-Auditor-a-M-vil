package c5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import x4.c1;
/* loaded from: classes.dex */
public abstract class x extends e implements c1 {

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f565d = AtomicIntegerFieldUpdater.newUpdater(x.class, "cleanedAndPointers");
    public final long c;
    private volatile int cleanedAndPointers;

    public x(long j5, x xVar, int i5) {
        super(xVar);
        this.c = j5;
        this.cleanedAndPointers = i5 << 16;
    }

    @Override // c5.e
    public final boolean c() {
        if (f565d.get(this) == f() && b() != null) {
            return true;
        }
        return false;
    }

    public final boolean e() {
        if (f565d.addAndGet(this, -65536) == f() && b() != null) {
            return true;
        }
        return false;
    }

    public abstract int f();

    public abstract void g(int i5, i4.j jVar);

    public final void h() {
        if (f565d.incrementAndGet(this) == z4.e.f4668b) {
            d();
        }
    }

    public final boolean i() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i5;
        do {
            atomicIntegerFieldUpdater = f565d;
            i5 = atomicIntegerFieldUpdater.get(this);
            if (i5 == f() && b() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i5, 65536 + i5));
        return true;
    }
}
