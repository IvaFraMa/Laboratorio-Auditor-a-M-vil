package x4;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public abstract class g0 extends h0 implements a0 {

    /* renamed from: h  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f4184h = AtomicReferenceFieldUpdater.newUpdater(g0.class, Object.class, "_queue");

    /* renamed from: i  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f4185i = AtomicReferenceFieldUpdater.newUpdater(g0.class, Object.class, "_delayed");

    /* renamed from: j  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f4186j = AtomicIntegerFieldUpdater.newUpdater(g0.class, "_isCompleted");
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    @Override // x4.s
    public final void O(i4.j jVar, Runnable runnable) {
        U(runnable);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0066, code lost:
        r6 = R();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006e, code lost:
        if (java.lang.Thread.currentThread() == r6) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0070, code lost:
        java.util.concurrent.locks.LockSupport.unpark(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0073, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:?, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void U(java.lang.Runnable r6) {
        /*
            r5 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = x4.g0.f4184h
            java.lang.Object r1 = r0.get(r5)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = x4.g0.f4186j
            int r2 = r2.get(r5)
            if (r2 == 0) goto Lf
            goto L4a
        Lf:
            if (r1 != 0) goto L20
        L11:
            r1 = 0
            boolean r1 = r0.compareAndSet(r5, r1, r6)
            if (r1 == 0) goto L19
            goto L66
        L19:
            java.lang.Object r1 = r0.get(r5)
            if (r1 == 0) goto L11
            goto L0
        L20:
            boolean r2 = r1 instanceof c5.p
            r3 = 1
            if (r2 == 0) goto L46
            r2 = r1
            c5.p r2 = (c5.p) r2
            int r4 = r2.a(r6)
            if (r4 == 0) goto L66
            if (r4 == r3) goto L34
            r0 = 2
            if (r4 == r0) goto L4a
            goto L0
        L34:
            c5.p r2 = r2.c()
        L38:
            boolean r3 = r0.compareAndSet(r5, r1, r2)
            if (r3 == 0) goto L3f
            goto L0
        L3f:
            java.lang.Object r3 = r0.get(r5)
            if (r3 == r1) goto L38
            goto L0
        L46:
            g1.d r2 = x4.i0.f4193a
            if (r1 != r2) goto L50
        L4a:
            x4.y r0 = x4.y.f4228k
            r0.U(r6)
            goto L73
        L50:
            c5.p r2 = new c5.p
            r4 = 8
            r2.<init>(r4, r3)
            r3 = r1
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            r2.a(r3)
            r2.a(r6)
        L60:
            boolean r3 = r0.compareAndSet(r5, r1, r2)
            if (r3 == 0) goto L74
        L66:
            java.lang.Thread r6 = r5.R()
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            if (r0 == r6) goto L73
            java.util.concurrent.locks.LockSupport.unpark(r6)
        L73:
            return
        L74:
            java.lang.Object r3 = r0.get(r5)
            if (r3 == r1) goto L60
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: x4.g0.U(java.lang.Runnable):void");
    }

    public final long V() {
        long j5;
        h4.g gVar = this.f4191g;
        if (gVar == null || gVar.isEmpty()) {
            j5 = Long.MAX_VALUE;
        } else {
            j5 = 0;
        }
        if (j5 == 0) {
            return 0L;
        }
        Object obj = f4184h.get(this);
        if (obj != null) {
            if (obj instanceof c5.p) {
                long j6 = c5.p.f554f.get((c5.p) obj);
                if (((int) (1073741823 & j6)) != ((int) ((j6 & 1152921503533105152L) >> 30))) {
                    return 0L;
                }
            } else if (obj == i0.f4193a) {
                return Long.MAX_VALUE;
            } else {
                return 0L;
            }
        }
        f0 f0Var = (f0) f4185i.get(this);
        return Long.MAX_VALUE;
    }

    public final boolean W() {
        h4.g gVar = this.f4191g;
        if (gVar != null && !gVar.isEmpty()) {
            return false;
        }
        f0 f0Var = (f0) f4185i.get(this);
        Object obj = f4184h.get(this);
        if (obj != null) {
            if (obj instanceof c5.p) {
                long j5 = c5.p.f554f.get((c5.p) obj);
                if (((int) (1073741823 & j5)) != ((int) ((j5 & 1152921503533105152L) >> 30))) {
                    return false;
                }
            } else if (obj != i0.f4193a) {
                return false;
            }
        }
        return true;
    }

    public final long X() {
        Runnable runnable;
        if (T()) {
            return 0L;
        }
        f0 f0Var = (f0) f4185i.get(this);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4184h;
            Object obj = atomicReferenceFieldUpdater.get(this);
            runnable = null;
            if (obj == null) {
                break;
            } else if (obj instanceof c5.p) {
                c5.p pVar = (c5.p) obj;
                Object d6 = pVar.d();
                if (d6 != c5.p.f555g) {
                    runnable = (Runnable) d6;
                    break;
                }
                c5.p c = pVar.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (obj != i0.f4193a) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                runnable = (Runnable) obj;
                break loop0;
            } else {
                break;
            }
        }
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        return V();
    }

    @Override // x4.h0
    public void shutdown() {
        g1.f4187a.set(null);
        f4186j.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4184h;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                g1.d dVar = i0.f4193a;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, dVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                        break;
                    }
                }
                break loop0;
            } else if (obj instanceof c5.p) {
                ((c5.p) obj).b();
                break;
            } else if (obj != i0.f4193a) {
                c5.p pVar = new c5.p(8, true);
                pVar.a((Runnable) obj);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, pVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                break loop0;
            } else {
                break;
            }
        }
        do {
        } while (X() <= 0);
        System.nanoTime();
        f0 f0Var = (f0) f4185i.get(this);
    }
}
