package z4;

import c5.x;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import x4.j1;
/* loaded from: classes.dex */
public class c implements g {

    /* renamed from: e  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f4656e = AtomicLongFieldUpdater.newUpdater(c.class, "sendersAndCloseStatus");

    /* renamed from: f  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f4657f = AtomicLongFieldUpdater.newUpdater(c.class, "receivers");

    /* renamed from: g  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f4658g = AtomicLongFieldUpdater.newUpdater(c.class, "bufferEnd");

    /* renamed from: h  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f4659h = AtomicLongFieldUpdater.newUpdater(c.class, "completedExpandBuffersAndPauseFlag");

    /* renamed from: i  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f4660i = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "sendSegment");

    /* renamed from: j  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f4661j = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "receiveSegment");

    /* renamed from: k  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f4662k = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "bufferEndSegment");

    /* renamed from: l  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f4663l = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_closeCause");

    /* renamed from: m  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f4664m = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "closeHandler");
    private volatile Object _closeCause;
    private volatile long bufferEnd;
    private volatile Object bufferEndSegment;
    public final int c;
    private volatile Object closeHandler;
    private volatile long completedExpandBuffersAndPauseFlag;

    /* renamed from: d  reason: collision with root package name */
    public final p4.l f4665d;
    private volatile Object receiveSegment;
    private volatile long receivers;
    private volatile Object sendSegment;
    private volatile long sendersAndCloseStatus;

    public c(int i5, p4.l lVar) {
        long j5;
        this.c = i5;
        this.f4665d = lVar;
        if (i5 >= 0) {
            k kVar = e.f4667a;
            if (i5 != 0) {
                if (i5 != Integer.MAX_VALUE) {
                    j5 = i5;
                } else {
                    j5 = Long.MAX_VALUE;
                }
            } else {
                j5 = 0;
            }
            this.bufferEnd = j5;
            this.completedExpandBuffersAndPauseFlag = f4658g.get(this);
            k kVar2 = new k(0L, null, this, 3);
            this.sendSegment = kVar2;
            this.receiveSegment = kVar2;
            if (t()) {
                kVar2 = e.f4667a;
                h4.i.e(kVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
            }
            this.bufferEndSegment = kVar2;
            this._closeCause = e.f4683s;
            return;
        }
        throw new IllegalArgumentException(("Invalid channel capacity: " + i5 + ", should be >=0").toString());
    }

    public static final k b(c cVar, long j5, k kVar) {
        Object a6;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j6;
        long j7;
        cVar.getClass();
        k kVar2 = e.f4667a;
        d dVar = d.f4666k;
        loop0: while (true) {
            a6 = c5.d.a(kVar, j5);
            if (!t0.a.F(a6)) {
                x B = t0.a.B(a6);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4660i;
                    x xVar = (x) atomicReferenceFieldUpdater.get(cVar);
                    if (xVar.c >= B.c) {
                        break loop0;
                    } else if (!B.i()) {
                        break;
                    } else {
                        while (!atomicReferenceFieldUpdater.compareAndSet(cVar, xVar, B)) {
                            if (atomicReferenceFieldUpdater.get(cVar) != xVar) {
                                if (B.e()) {
                                    B.d();
                                }
                            }
                        }
                        if (xVar.e()) {
                            xVar.d();
                        }
                    }
                }
            } else {
                break;
            }
        }
        boolean F = t0.a.F(a6);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f4657f;
        if (F) {
            cVar.k();
            if (kVar.c * e.f4668b >= atomicLongFieldUpdater2.get(cVar)) {
                return null;
            }
        } else {
            kVar = (k) t0.a.B(a6);
            long j8 = kVar.c;
            if (j8 > j5) {
                long j9 = e.f4668b * j8;
                do {
                    atomicLongFieldUpdater = f4656e;
                    j6 = atomicLongFieldUpdater.get(cVar);
                    j7 = 1152921504606846975L & j6;
                    if (j7 >= j9) {
                        break;
                    }
                } while (!atomicLongFieldUpdater.compareAndSet(cVar, j6, j7 + (((int) (j6 >> 60)) << 60)));
                if (j8 * e.f4668b >= atomicLongFieldUpdater2.get(cVar)) {
                    return null;
                }
            } else {
                return kVar;
            }
        }
        kVar.a();
        return null;
    }

    public static final int d(c cVar, k kVar, int i5, Object obj, long j5, Object obj2, boolean z5) {
        cVar.getClass();
        kVar.m(i5, obj);
        if (!z5) {
            Object k5 = kVar.k(i5);
            if (k5 == null) {
                if (cVar.e(j5)) {
                    if (kVar.j(null, i5, e.f4669d)) {
                        return 1;
                    }
                } else if (obj2 == null) {
                    return 3;
                } else {
                    if (kVar.j(null, i5, obj2)) {
                        return 2;
                    }
                }
            } else if (k5 instanceof j1) {
                kVar.m(i5, null);
                if (cVar.w(k5, obj)) {
                    kVar.n(i5, e.f4674i);
                    return 0;
                }
                g1.d dVar = e.f4676k;
                if (kVar.f4690f.getAndSet((i5 * 2) + 1, dVar) != dVar) {
                    kVar.l(i5, true);
                }
                return 5;
            }
        }
        return cVar.z(kVar, i5, obj, j5, obj2, z5);
    }

    public static void q(c cVar) {
        cVar.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f4659h;
        if ((atomicLongFieldUpdater.addAndGet(cVar, 1L) & 4611686018427387904L) != 0) {
            do {
            } while ((atomicLongFieldUpdater.get(cVar) & 4611686018427387904L) != 0);
        }
    }

    public static boolean x(Object obj) {
        if (obj instanceof x4.d) {
            h4.i.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return e.a((x4.d) obj, g4.i.f1357a, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    @Override // z4.q
    public final void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        f(cancellationException, true);
    }

    @Override // z4.r
    public final void c(q.g gVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = f4664m;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, gVar)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            g1.d dVar = e.f4681q;
            if (obj == dVar) {
                g1.d dVar2 = e.f4682r;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, dVar, dVar2)) {
                    if (atomicReferenceFieldUpdater.get(this) != dVar) {
                        break;
                    }
                }
                gVar.h(n());
                return;
            } else if (obj == e.f4682r) {
                throw new IllegalStateException("Another handler was already registered and successfully invoked".toString());
            } else {
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        }
    }

    public final boolean e(long j5) {
        if (j5 >= f4658g.get(this) && j5 >= f4657f.get(this) + this.c) {
            return false;
        }
        return true;
    }

    public final boolean f(Throwable th, boolean z5) {
        boolean z6;
        long j5;
        long j6;
        long j7;
        Object obj;
        g1.d dVar;
        long j8;
        long j9;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f4656e;
        if (z5) {
            do {
                j9 = atomicLongFieldUpdater.get(this);
                if (((int) (j9 >> 60)) != 0) {
                    break;
                }
                k kVar = e.f4667a;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j9, (1 << 60) + (j9 & 1152921504606846975L)));
        }
        g1.d dVar2 = e.f4683s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4663l;
            if (atomicReferenceFieldUpdater.compareAndSet(this, dVar2, th)) {
                z6 = true;
                break;
            } else if (atomicReferenceFieldUpdater.get(this) != dVar2) {
                z6 = false;
                break;
            }
        }
        if (z5) {
            do {
                j8 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j8, (3 << 60) + (j8 & 1152921504606846975L)));
        } else {
            do {
                j5 = atomicLongFieldUpdater.get(this);
                int i5 = (int) (j5 >> 60);
                if (i5 != 0) {
                    if (i5 != 1) {
                        break;
                    }
                    j6 = j5 & 1152921504606846975L;
                    j7 = 3;
                } else {
                    j6 = j5 & 1152921504606846975L;
                    j7 = 2;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j5, (j7 << 60) + j6));
        }
        k();
        if (z6) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f4664m;
                obj = atomicReferenceFieldUpdater2.get(this);
                if (obj == null) {
                    dVar = e.f4681q;
                } else {
                    dVar = e.f4682r;
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, dVar)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj) {
                        break;
                    }
                }
            }
            if (obj != null) {
                z3.d.b(1, obj);
                ((p4.l) obj).h(n());
            }
        }
        return z6;
    }

    @Override // z4.r
    public final boolean g(Throwable th) {
        return f(th, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
        return r1;
     */
    @Override // z4.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object h(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.c.h(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0092, code lost:
        r1 = (z4.k) ((c5.e) c5.e.f534b.get(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d6, code lost:
        r3 = t0.a.J(r3, r6);
        r1.l(r5, true);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final z4.k i(long r14) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.c.i(long):z4.k");
    }

    @Override // z4.q
    public final a iterator() {
        return new a(this);
    }

    public final void j(long j5) {
        g4.h e6;
        k kVar = (k) f4661j.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f4657f;
            long j6 = atomicLongFieldUpdater.get(this);
            if (j5 < Math.max(this.c + j6, f4658g.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j6, j6 + 1)) {
                long j7 = e.f4668b;
                long j8 = j6 / j7;
                int i5 = (int) (j6 % j7);
                if (kVar.c != j8) {
                    k m5 = m(j8, kVar);
                    if (m5 == null) {
                        continue;
                    } else {
                        kVar = m5;
                    }
                }
                Object y5 = y(kVar, i5, j6, null);
                if (y5 == e.f4680o) {
                    if (j6 < p()) {
                        kVar.a();
                    }
                } else {
                    kVar.a();
                    p4.l lVar = this.f4665d;
                    if (lVar != null && (e6 = z3.d.e(lVar, y5, null)) != null) {
                        throw e6;
                    }
                }
            }
        }
    }

    @Override // z4.r
    public final boolean k() {
        return r(f4656e.get(this), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0012 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l() {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.c.l():void");
    }

    public final k m(long j5, k kVar) {
        Object a6;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j6;
        k kVar2 = e.f4667a;
        d dVar = d.f4666k;
        loop0: while (true) {
            a6 = c5.d.a(kVar, j5);
            if (!t0.a.F(a6)) {
                x B = t0.a.B(a6);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4661j;
                    x xVar = (x) atomicReferenceFieldUpdater.get(this);
                    if (xVar.c >= B.c) {
                        break loop0;
                    } else if (!B.i()) {
                        break;
                    } else {
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, xVar, B)) {
                            if (atomicReferenceFieldUpdater.get(this) != xVar) {
                                if (B.e()) {
                                    B.d();
                                }
                            }
                        }
                        if (xVar.e()) {
                            xVar.d();
                        }
                    }
                }
            } else {
                break;
            }
        }
        if (t0.a.F(a6)) {
            k();
            if (kVar.c * e.f4668b >= p()) {
                return null;
            }
        } else {
            kVar = (k) t0.a.B(a6);
            boolean t5 = t();
            long j7 = kVar.c;
            if (!t5 && j5 <= f4658g.get(this) / e.f4668b) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f4662k;
                    x xVar2 = (x) atomicReferenceFieldUpdater2.get(this);
                    if (xVar2.c >= j7 || !kVar.i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, xVar2, kVar)) {
                        if (atomicReferenceFieldUpdater2.get(this) != xVar2) {
                            if (kVar.e()) {
                                kVar.d();
                            }
                        }
                    }
                    if (xVar2.e()) {
                        xVar2.d();
                    }
                }
            }
            if (j7 > j5) {
                long j8 = e.f4668b * j7;
                do {
                    atomicLongFieldUpdater = f4657f;
                    j6 = atomicLongFieldUpdater.get(this);
                    if (j6 >= j8) {
                        break;
                    }
                } while (!atomicLongFieldUpdater.compareAndSet(this, j6, j8));
                if (j7 * e.f4668b >= p()) {
                    return null;
                }
            } else {
                return kVar;
            }
        }
        kVar.a();
        return null;
    }

    public final Throwable n() {
        return (Throwable) f4663l.get(this);
    }

    public final Throwable o() {
        Throwable n5 = n();
        if (n5 == null) {
            return new IllegalStateException("Channel was closed");
        }
        return n5;
    }

    public final long p() {
        return f4656e.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
        r0.m(r4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0061, code lost:
        r0.h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00be, code lost:
        r0 = (z4.k) ((c5.e) c5.e.f534b.get(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean r(long r19, boolean r21) {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.c.r(long, boolean):boolean");
    }

    public boolean s() {
        return false;
    }

    public final boolean t() {
        long j5 = f4658g.get(this);
        if (j5 != 0 && j5 != Long.MAX_VALUE) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x0191, code lost:
        r3 = (z4.k) r3.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0198, code lost:
        if (r3 != null) goto L94;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0191 A[EDGE_INSN: B:99:0x0191->B:77:0x0191 ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.c.toString():java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0011, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(long r6, z4.k r8) {
        /*
            r5 = this;
        L0:
            long r0 = r8.c
            int r2 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r2 >= 0) goto L11
            c5.e r0 = r8.b()
            z4.k r0 = (z4.k) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r8 = r0
            goto L0
        L11:
            boolean r6 = r8.c()
            if (r6 == 0) goto L22
            c5.e r6 = r8.b()
            z4.k r6 = (z4.k) r6
            if (r6 != 0) goto L20
            goto L22
        L20:
            r8 = r6
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = z4.c.f4662k
            java.lang.Object r7 = r6.get(r5)
            c5.x r7 = (c5.x) r7
            long r0 = r7.c
            long r2 = r8.c
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto L33
            goto L49
        L33:
            boolean r0 = r8.i()
            if (r0 != 0) goto L3a
            goto L11
        L3a:
            boolean r0 = r6.compareAndSet(r5, r7, r8)
            if (r0 == 0) goto L4a
            boolean r6 = r7.e()
            if (r6 == 0) goto L49
            r7.d()
        L49:
            return
        L4a:
            java.lang.Object r0 = r6.get(r5)
            if (r0 == r7) goto L3a
            boolean r6 = r8.e()
            if (r6 == 0) goto L22
            r8.d()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.c.u(long, z4.k):void");
    }

    public final void v(j1 j1Var, boolean z5) {
        Object t5;
        Throwable o5;
        if (j1Var instanceof x4.d) {
            i4.e eVar = (i4.e) j1Var;
            if (z5) {
                o5 = n();
                if (o5 == null) {
                    o5 = new NoSuchElementException("Channel was closed");
                }
            } else {
                o5 = o();
            }
            eVar.j(t0.a.t(o5));
        } else if (j1Var instanceof a) {
            a aVar = (a) j1Var;
            x4.e eVar2 = aVar.f4654d;
            h4.i.d(eVar2);
            aVar.f4654d = null;
            aVar.c = e.f4677l;
            Throwable n5 = aVar.f4655e.n();
            if (n5 == null) {
                t5 = Boolean.FALSE;
            } else {
                t5 = t0.a.t(n5);
            }
            eVar2.j(t5);
        } else {
            throw new IllegalStateException(("Unexpected waiter: " + j1Var).toString());
        }
    }

    public final boolean w(Object obj, Object obj2) {
        c5.s sVar = null;
        if (obj instanceof a) {
            h4.i.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            a aVar = (a) obj;
            x4.e eVar = aVar.f4654d;
            h4.i.d(eVar);
            aVar.f4654d = null;
            aVar.c = obj2;
            Boolean bool = Boolean.TRUE;
            p4.l lVar = aVar.f4655e.f4665d;
            if (lVar != null) {
                sVar = new c5.s(lVar, obj2, eVar.f4182g);
            }
            return e.a(eVar, bool, sVar);
        } else if (obj instanceof x4.d) {
            h4.i.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            x4.d dVar = (x4.d) obj;
            p4.l lVar2 = this.f4665d;
            if (lVar2 != null) {
                sVar = new c5.s(lVar2, obj2, ((x4.e) dVar).f4182g);
            }
            return e.a(dVar, obj2, sVar);
        } else {
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x005d, code lost:
        r12 = r2.get(r11 * 2);
        r10.m(r11, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:?, code lost:
        return r12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object y(z4.k r10, int r11, long r12, z4.a r14) {
        /*
            r9 = this;
            java.lang.Object r0 = r10.k(r11)
            r1 = 0
            java.util.concurrent.atomic.AtomicReferenceArray r2 = r10.f4690f
            r3 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r5 = z4.c.f4656e
            if (r0 != 0) goto L2a
            long r6 = r5.get(r9)
            long r6 = r6 & r3
            int r8 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r8 < 0) goto L43
            if (r14 != 0) goto L1e
            g1.d r10 = z4.e.f4679n
            return r10
        L1e:
            boolean r0 = r10.j(r0, r11, r14)
            if (r0 == 0) goto L43
            r9.l()
            g1.d r10 = z4.e.f4678m
            return r10
        L2a:
            g1.d r6 = z4.e.f4669d
            if (r0 != r6) goto L43
            g1.d r6 = z4.e.f4674i
            boolean r0 = r10.j(r0, r11, r6)
            if (r0 == 0) goto L43
            r9.l()
            int r12 = r11 * 2
            java.lang.Object r12 = r2.get(r12)
            r10.m(r11, r1)
            return r12
        L43:
            java.lang.Object r0 = r10.k(r11)
            if (r0 == 0) goto Laf
            g1.d r6 = z4.e.f4670e
            if (r0 != r6) goto L4e
            goto Laf
        L4e:
            g1.d r6 = z4.e.f4669d
            if (r0 != r6) goto L68
            g1.d r6 = z4.e.f4674i
            boolean r0 = r10.j(r0, r11, r6)
            if (r0 == 0) goto L43
            r9.l()
        L5d:
            int r12 = r11 * 2
            java.lang.Object r12 = r2.get(r12)
            r10.m(r11, r1)
            goto Ld1
        L68:
            g1.d r6 = z4.e.f4675j
            if (r0 != r6) goto L6f
        L6c:
            g1.d r12 = z4.e.f4680o
            goto Ld1
        L6f:
            g1.d r7 = z4.e.f4673h
            if (r0 != r7) goto L74
            goto L6c
        L74:
            g1.d r7 = z4.e.f4677l
            if (r0 != r7) goto L7c
        L78:
            r9.l()
            goto L6c
        L7c:
            g1.d r7 = z4.e.f4672g
            if (r0 == r7) goto L43
            g1.d r7 = z4.e.f4671f
            boolean r7 = r10.j(r0, r11, r7)
            if (r7 == 0) goto L43
            boolean r12 = r0 instanceof z4.s
            if (r12 == 0) goto L90
            z4.s r0 = (z4.s) r0
            x4.j1 r0 = r0.f4696a
        L90:
            boolean r13 = x(r0)
            if (r13 == 0) goto L9f
            g1.d r12 = z4.e.f4674i
            r10.n(r11, r12)
            r9.l()
            goto L5d
        L9f:
            r10.n(r11, r6)
            r13 = 0
            r10.l(r11, r13)
            if (r12 == 0) goto Lab
            r9.l()
        Lab:
            g1.d r10 = z4.e.f4680o
            r12 = r10
            goto Ld1
        Laf:
            long r6 = r5.get(r9)
            long r6 = r6 & r3
            int r8 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r8 >= 0) goto Lc1
            g1.d r6 = z4.e.f4673h
            boolean r0 = r10.j(r0, r11, r6)
            if (r0 == 0) goto L43
            goto L78
        Lc1:
            if (r14 != 0) goto Lc6
            g1.d r12 = z4.e.f4679n
            goto Ld1
        Lc6:
            boolean r0 = r10.j(r0, r11, r14)
            if (r0 == 0) goto L43
            r9.l()
            g1.d r12 = z4.e.f4678m
        Ld1:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.c.y(z4.k, int, long, z4.a):java.lang.Object");
    }

    public final int z(k kVar, int i5, Object obj, long j5, Object obj2, boolean z5) {
        while (true) {
            Object k5 = kVar.k(i5);
            if (k5 == null) {
                if (e(j5) && !z5) {
                    if (kVar.j(null, i5, e.f4669d)) {
                        return 1;
                    }
                } else if (z5) {
                    if (kVar.j(null, i5, e.f4675j)) {
                        kVar.l(i5, false);
                        return 4;
                    }
                } else if (obj2 == null) {
                    return 3;
                } else {
                    if (kVar.j(null, i5, obj2)) {
                        return 2;
                    }
                }
            } else if (k5 == e.f4670e) {
                if (kVar.j(k5, i5, e.f4669d)) {
                    return 1;
                }
            } else {
                g1.d dVar = e.f4676k;
                if (k5 == dVar) {
                    kVar.m(i5, null);
                    return 5;
                } else if (k5 == e.f4673h) {
                    kVar.m(i5, null);
                    return 5;
                } else if (k5 == e.f4677l) {
                    kVar.m(i5, null);
                    k();
                    return 4;
                } else {
                    kVar.m(i5, null);
                    if (k5 instanceof s) {
                        k5 = ((s) k5).f4696a;
                    }
                    if (w(k5, obj)) {
                        kVar.n(i5, e.f4674i);
                        return 0;
                    }
                    if (kVar.f4690f.getAndSet((i5 * 2) + 1, dVar) != dVar) {
                        kVar.l(i5, true);
                    }
                    return 5;
                }
            }
        }
    }
}
