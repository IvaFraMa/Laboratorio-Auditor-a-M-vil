package x4;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public abstract class t0 extends c5.m implements d0, m0, p4.l {

    /* renamed from: f  reason: collision with root package name */
    public x0 f4216f;

    @Override // x4.m0
    public final boolean b() {
        return true;
    }

    @Override // x4.d0
    public final void c() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2;
        x0 n5 = n();
        while (true) {
            Object A = n5.A();
            if (A instanceof t0) {
                if (A == this) {
                    e0 e0Var = y0.f4235g;
                    do {
                        atomicReferenceFieldUpdater2 = x0.c;
                        if (atomicReferenceFieldUpdater2.compareAndSet(n5, A, e0Var)) {
                            return;
                        }
                    } while (atomicReferenceFieldUpdater2.get(n5) == A);
                } else {
                    return;
                }
            } else if (!(A instanceof m0) || ((m0) A).f() == null) {
                return;
            } else {
                while (true) {
                    Object k5 = k();
                    if (k5 instanceof c5.u) {
                        c5.m mVar = ((c5.u) k5).f563a;
                        return;
                    } else if (k5 == this) {
                        c5.m mVar2 = (c5.m) k5;
                        return;
                    } else {
                        h4.i.e(k5, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                        c5.m mVar3 = (c5.m) k5;
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = c5.m.f550e;
                        c5.u uVar = (c5.u) atomicReferenceFieldUpdater3.get(mVar3);
                        if (uVar == null) {
                            uVar = new c5.u(mVar3);
                            atomicReferenceFieldUpdater3.lazySet(mVar3, uVar);
                        }
                        do {
                            atomicReferenceFieldUpdater = c5.m.c;
                            if (atomicReferenceFieldUpdater.compareAndSet(this, k5, uVar)) {
                                mVar3.i();
                                return;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == k5);
                    }
                }
            }
        }
    }

    @Override // x4.m0
    public final a1 f() {
        return null;
    }

    public final x0 n() {
        x0 x0Var = this.f4216f;
        if (x0Var != null) {
            return x0Var;
        }
        RuntimeException runtimeException = new RuntimeException("lateinit property job has not been initialized");
        h4.i.w(h4.i.class.getName(), runtimeException);
        throw runtimeException;
    }

    public abstract void o(Throwable th);

    @Override // c5.m
    public final String toString() {
        return getClass().getSimpleName() + '@' + x.r(this) + "[job@" + x.r(n()) + ']';
    }
}
