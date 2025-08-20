package d5;

import c5.n;
import c5.v;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import q.c0;
import x4.x;
/* loaded from: classes.dex */
public final class b implements Executor, Closeable {

    /* renamed from: j  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f1010j = AtomicLongFieldUpdater.newUpdater(b.class, "parkedWorkersStack");

    /* renamed from: k  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f1011k = AtomicLongFieldUpdater.newUpdater(b.class, "controlState");

    /* renamed from: l  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1012l = AtomicIntegerFieldUpdater.newUpdater(b.class, "_isTerminated");

    /* renamed from: m  reason: collision with root package name */
    public static final g1.d f1013m = new g1.d("NOT_IN_STACK", 2);
    private volatile int _isTerminated;
    public final int c;
    private volatile long controlState;

    /* renamed from: d  reason: collision with root package name */
    public final int f1014d;

    /* renamed from: e  reason: collision with root package name */
    public final long f1015e;

    /* renamed from: f  reason: collision with root package name */
    public final String f1016f;

    /* renamed from: g  reason: collision with root package name */
    public final e f1017g;

    /* renamed from: h  reason: collision with root package name */
    public final e f1018h;

    /* renamed from: i  reason: collision with root package name */
    public final v f1019i;
    private volatile long parkedWorkersStack;

    /* JADX WARN: Type inference failed for: r4v11, types: [d5.e, c5.n] */
    /* JADX WARN: Type inference failed for: r4v12, types: [d5.e, c5.n] */
    public b(int i5, int i6, long j5, String str) {
        this.c = i5;
        this.f1014d = i6;
        this.f1015e = j5;
        this.f1016f = str;
        if (i5 >= 1) {
            if (i6 >= i5) {
                if (i6 <= 2097150) {
                    if (j5 > 0) {
                        this.f1017g = new n();
                        this.f1018h = new n();
                        this.f1019i = new v((i5 + 1) * 2);
                        this.controlState = i5 << 42;
                        this._isTerminated = 0;
                        return;
                    }
                    throw new IllegalArgumentException(("Idle worker keep alive time " + j5 + " must be positive").toString());
                }
                throw new IllegalArgumentException(("Max pool size " + i6 + " should not exceed maximal supported number of threads 2097150").toString());
            }
            throw new IllegalArgumentException(("Max pool size " + i6 + " should be greater than or equals to core pool size " + i5).toString());
        }
        throw new IllegalArgumentException(("Core pool size " + i5 + " should be at least 1").toString());
    }

    public final int a() {
        synchronized (this.f1019i) {
            try {
                if (f1012l.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f1011k;
                long j5 = atomicLongFieldUpdater.get(this);
                int i5 = (int) (j5 & 2097151);
                int i6 = i5 - ((int) ((j5 & 4398044413952L) >> 21));
                if (i6 < 0) {
                    i6 = 0;
                }
                if (i6 >= this.c) {
                    return 0;
                }
                if (i5 >= this.f1014d) {
                    return 0;
                }
                int i7 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i7 > 0 && this.f1019i.b(i7) == null) {
                    a aVar = new a(this, i7);
                    this.f1019i.c(i7, aVar);
                    if (i7 == ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                        int i8 = i6 + 1;
                        aVar.start();
                        return i8;
                    }
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Runnable runnable, a.a aVar, boolean z5) {
        h iVar;
        boolean z6;
        long j5;
        a aVar2;
        e eVar;
        int i5;
        j.f1031f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof h) {
            iVar = (h) runnable;
            iVar.c = nanoTime;
            iVar.f1025d = aVar;
        } else {
            iVar = new i(runnable, nanoTime, aVar);
        }
        boolean z7 = false;
        if (iVar.f1025d.f0a == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f1011k;
        if (z6) {
            j5 = atomicLongFieldUpdater.addAndGet(this, 2097152L);
        } else {
            j5 = 0;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof a) {
            aVar2 = (a) currentThread;
        } else {
            aVar2 = null;
        }
        if (aVar2 == null || !h4.i.b(aVar2.f1009j, this)) {
            aVar2 = null;
        }
        if (aVar2 != null && (i5 = aVar2.f1004e) != 5 && (iVar.f1025d.f0a != 0 || i5 != 2)) {
            aVar2.f1008i = true;
            l lVar = aVar2.c;
            if (z5) {
                iVar = lVar.a(iVar);
            } else {
                lVar.getClass();
                h hVar = (h) l.f1035b.getAndSet(lVar, iVar);
                if (hVar == null) {
                    iVar = null;
                } else {
                    iVar = lVar.a(hVar);
                }
            }
        }
        if (iVar != null) {
            if (iVar.f1025d.f0a == 1) {
                eVar = this.f1018h;
            } else {
                eVar = this.f1017g;
            }
            if (!eVar.a(iVar)) {
                throw new RejectedExecutionException(a2.l.o(new StringBuilder(), this.f1016f, " was terminated"));
            }
        }
        if (z5 && aVar2 != null) {
            z7 = true;
        }
        if (z6) {
            if (!z7 && !q() && !p(j5)) {
                q();
            }
        } else if (!z7 && !q() && !p(atomicLongFieldUpdater.get(this))) {
            q();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0087, code lost:
        if (r1 == null) goto L46;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close() {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = d5.b.f1012l
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto Lc
            goto Laf
        Lc:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof d5.a
            r3 = 0
            if (r1 == 0) goto L18
            d5.a r0 = (d5.a) r0
            goto L19
        L18:
            r0 = r3
        L19:
            if (r0 == 0) goto L24
            d5.b r1 = r0.f1009j
            boolean r1 = h4.i.b(r1, r8)
            if (r1 == 0) goto L24
            goto L25
        L24:
            r0 = r3
        L25:
            c5.v r1 = r8.f1019i
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = d5.b.f1011k     // Catch: java.lang.Throwable -> Lc1
            long r4 = r4.get(r8)     // Catch: java.lang.Throwable -> Lc1
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r5 = (int) r4
            monitor-exit(r1)
            if (r2 > r5) goto L77
            r1 = 1
        L37:
            c5.v r4 = r8.f1019i
            java.lang.Object r4 = r4.b(r1)
            h4.i.d(r4)
            d5.a r4 = (d5.a) r4
            if (r4 == r0) goto L72
        L44:
            boolean r6 = r4.isAlive()
            if (r6 == 0) goto L53
            java.util.concurrent.locks.LockSupport.unpark(r4)
            r6 = 10000(0x2710, double:4.9407E-320)
            r4.join(r6)
            goto L44
        L53:
            d5.l r4 = r4.c
            d5.e r6 = r8.f1018h
            r4.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = d5.l.f1035b
            java.lang.Object r7 = r7.getAndSet(r4, r3)
            d5.h r7 = (d5.h) r7
            if (r7 == 0) goto L67
            r6.a(r7)
        L67:
            d5.h r7 = r4.b()
            if (r7 != 0) goto L6e
            goto L72
        L6e:
            r6.a(r7)
            goto L67
        L72:
            if (r1 == r5) goto L77
            int r1 = r1 + 1
            goto L37
        L77:
            d5.e r1 = r8.f1018h
            r1.b()
            d5.e r1 = r8.f1017g
            r1.b()
        L81:
            if (r0 == 0) goto L89
            d5.h r1 = r0.a(r2)
            if (r1 != 0) goto Lb0
        L89:
            d5.e r1 = r8.f1017g
            java.lang.Object r1 = r1.d()
            d5.h r1 = (d5.h) r1
            if (r1 != 0) goto Lb0
            d5.e r1 = r8.f1018h
            java.lang.Object r1 = r1.d()
            d5.h r1 = (d5.h) r1
            if (r1 != 0) goto Lb0
            if (r0 == 0) goto La3
            r1 = 5
            r0.h(r1)
        La3:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = d5.b.f1010j
            r1 = 0
            r0.set(r8, r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = d5.b.f1011k
            r0.set(r8, r1)
        Laf:
            return
        Lb0:
            r1.run()     // Catch: java.lang.Throwable -> Lb4
            goto L81
        Lb4:
            r1 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r4 = r3.getUncaughtExceptionHandler()
            r4.uncaughtException(r3, r1)
            goto L81
        Lc1:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d5.b.close():void");
    }

    public final void d(a aVar, int i5, int i6) {
        while (true) {
            long j5 = f1010j.get(this);
            int i7 = (int) (2097151 & j5);
            long j6 = (2097152 + j5) & (-2097152);
            if (i7 == i5) {
                if (i6 == 0) {
                    Object c = aVar.c();
                    while (true) {
                        if (c == f1013m) {
                            i7 = -1;
                            break;
                        } else if (c == null) {
                            i7 = 0;
                            break;
                        } else {
                            a aVar2 = (a) c;
                            i7 = aVar2.b();
                            if (i7 != 0) {
                                break;
                            }
                            c = aVar2.c();
                        }
                    }
                } else {
                    i7 = i6;
                }
            }
            if (i7 >= 0 && f1010j.compareAndSet(this, j5, j6 | i7)) {
                return;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable, j.f1032g, false);
    }

    public final boolean p(long j5) {
        int i5 = ((int) (2097151 & j5)) - ((int) ((j5 & 4398044413952L) >> 21));
        if (i5 < 0) {
            i5 = 0;
        }
        int i6 = this.c;
        if (i5 < i6) {
            int a6 = a();
            if (a6 == 1 && i6 > 1) {
                a();
            }
            if (a6 > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean q() {
        g1.d dVar;
        int i5;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f1010j;
            long j5 = atomicLongFieldUpdater.get(this);
            a aVar = (a) this.f1019i.b((int) (2097151 & j5));
            if (aVar == null) {
                aVar = null;
            } else {
                long j6 = (2097152 + j5) & (-2097152);
                Object c = aVar.c();
                while (true) {
                    dVar = f1013m;
                    if (c == dVar) {
                        i5 = -1;
                        break;
                    } else if (c == null) {
                        i5 = 0;
                        break;
                    } else {
                        a aVar2 = (a) c;
                        i5 = aVar2.b();
                        if (i5 != 0) {
                            break;
                        }
                        c = aVar2.c();
                    }
                }
                if (i5 >= 0 && atomicLongFieldUpdater.compareAndSet(this, j5, j6 | i5)) {
                    aVar.g(dVar);
                }
            }
            if (aVar == null) {
                return false;
            }
            if (a.f1002k.compareAndSet(aVar, -1, 0)) {
                LockSupport.unpark(aVar);
                return true;
            }
        }
    }

    public final String toString() {
        int i5;
        StringBuilder sb;
        char c;
        ArrayList arrayList = new ArrayList();
        v vVar = this.f1019i;
        int a6 = vVar.a();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 1; i11 < a6; i11++) {
            a aVar = (a) vVar.b(i11);
            if (aVar != null) {
                l lVar = aVar.c;
                lVar.getClass();
                if (l.f1035b.get(lVar) != null) {
                    i5 = (l.c.get(lVar) - l.f1036d.get(lVar)) + 1;
                } else {
                    i5 = l.c.get(lVar) - l.f1036d.get(lVar);
                }
                int d6 = c0.d(aVar.f1004e);
                if (d6 != 0) {
                    if (d6 != 1) {
                        if (d6 != 2) {
                            if (d6 != 3) {
                                if (d6 == 4) {
                                    i10++;
                                }
                            } else {
                                i9++;
                                if (i5 > 0) {
                                    sb = new StringBuilder();
                                    sb.append(i5);
                                    c = 'd';
                                }
                            }
                        } else {
                            i8++;
                        }
                    } else {
                        i7++;
                        sb = new StringBuilder();
                        sb.append(i5);
                        c = 'b';
                    }
                } else {
                    i6++;
                    sb = new StringBuilder();
                    sb.append(i5);
                    c = 'c';
                }
                sb.append(c);
                arrayList.add(sb.toString());
            }
        }
        long j5 = f1011k.get(this);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f1016f);
        sb2.append('@');
        sb2.append(x.r(this));
        sb2.append("[Pool Size {core = ");
        int i12 = this.c;
        sb2.append(i12);
        sb2.append(", max = ");
        sb2.append(this.f1014d);
        sb2.append("}, Worker States {CPU = ");
        sb2.append(i6);
        sb2.append(", blocking = ");
        sb2.append(i7);
        sb2.append(", parked = ");
        sb2.append(i8);
        sb2.append(", dormant = ");
        sb2.append(i9);
        sb2.append(", terminated = ");
        sb2.append(i10);
        sb2.append("}, running workers queues = ");
        sb2.append(arrayList);
        sb2.append(", global CPU queue size = ");
        sb2.append(this.f1017g.c());
        sb2.append(", global blocking queue size = ");
        sb2.append(this.f1018h.c());
        sb2.append(", Control State {created workers= ");
        sb2.append((int) (2097151 & j5));
        sb2.append(", blocking tasks = ");
        sb2.append((int) ((4398044413952L & j5) >> 21));
        sb2.append(", CPUs acquired = ");
        sb2.append(i12 - ((int) ((j5 & 9223367638808264704L) >> 42)));
        sb2.append("}]");
        return sb2.toString();
    }
}
