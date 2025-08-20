package c5;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public final class p {

    /* renamed from: e  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f553e = AtomicReferenceFieldUpdater.newUpdater(p.class, Object.class, "_next");

    /* renamed from: f  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f554f = AtomicLongFieldUpdater.newUpdater(p.class, "_state");

    /* renamed from: g  reason: collision with root package name */
    public static final g1.d f555g = new g1.d("REMOVE_FROZEN", 2);
    private volatile Object _next;
    private volatile long _state;

    /* renamed from: a  reason: collision with root package name */
    public final int f556a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f557b;
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final AtomicReferenceArray f558d;

    public p(int i5, boolean z5) {
        this.f556a = i5;
        this.f557b = z5;
        int i6 = i5 - 1;
        this.c = i6;
        this.f558d = new AtomicReferenceArray(i5);
        if (i6 > 1073741823) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if ((i5 & i6) != 0) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
        return 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(java.lang.Object r18) {
        /*
            r17 = this;
            r6 = r17
            r7 = r18
        L4:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = c5.p.f554f
            long r2 = r8.get(r6)
            r0 = 3458764513820540928(0x3000000000000000, double:1.727233711018889E-77)
            long r0 = r0 & r2
            r9 = 0
            r4 = 1
            int r5 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r5 == 0) goto L1d
            r0 = 2305843009213693952(0x2000000000000000, double:1.4916681462400413E-154)
            long r0 = r0 & r2
            int r2 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r2 == 0) goto L1c
            r4 = 2
        L1c:
            return r4
        L1d:
            r0 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r0 = r0 & r2
            int r1 = (int) r0
            r11 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r11 = r11 & r2
            r0 = 30
            long r11 = r11 >> r0
            int r12 = (int) r11
            int r5 = r12 + 2
            int r11 = r6.c
            r5 = r5 & r11
            r13 = r1 & r11
            if (r5 != r13) goto L36
            return r4
        L36:
            boolean r5 = r6.f557b
            r13 = 1073741823(0x3fffffff, float:1.9999999)
            java.util.concurrent.atomic.AtomicReferenceArray r14 = r6.f558d
            if (r5 != 0) goto L55
            r5 = r12 & r11
            java.lang.Object r5 = r14.get(r5)
            if (r5 == 0) goto L55
            r0 = 1024(0x400, float:1.435E-42)
            int r2 = r6.f556a
            if (r2 < r0) goto L54
            int r12 = r12 - r1
            r0 = r12 & r13
            int r1 = r2 >> 1
            if (r0 <= r1) goto L4
        L54:
            return r4
        L55:
            int r1 = r12 + 1
            r1 = r1 & r13
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = c5.p.f554f
            r15 = -1152921503533105153(0xf00000003fffffff, double:-3.1050369248997324E231)
            long r15 = r15 & r2
            long r9 = (long) r1
            long r0 = r9 << r0
            long r9 = r15 | r0
            r0 = r4
            r1 = r17
            r4 = r9
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L4
            r0 = r12 & r11
            r14.set(r0, r7)
            r0 = r6
        L75:
            long r1 = r8.get(r0)
            r3 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r1 = r1 & r3
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto La0
            c5.p r0 = r0.c()
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r0.f558d
            int r2 = r0.c
            r2 = r2 & r12
            java.lang.Object r5 = r1.get(r2)
            boolean r9 = r5 instanceof c5.o
            if (r9 == 0) goto L9d
            c5.o r5 = (c5.o) r5
            int r5 = r5.f552a
            if (r5 != r12) goto L9d
            r1.set(r2, r7)
            goto L9e
        L9d:
            r0 = 0
        L9e:
            if (r0 != 0) goto L75
        La0:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: c5.p.a(java.lang.Object):int");
    }

    public final boolean b() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j5;
        do {
            atomicLongFieldUpdater = f554f;
            j5 = atomicLongFieldUpdater.get(this);
            if ((j5 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j5) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j5, 2305843009213693952L | j5));
        return true;
    }

    public final p c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j5;
        while (true) {
            atomicLongFieldUpdater = f554f;
            j5 = atomicLongFieldUpdater.get(this);
            if ((j5 & 1152921504606846976L) == 0) {
                long j6 = j5 | 1152921504606846976L;
                if (atomicLongFieldUpdater.compareAndSet(this, j5, j6)) {
                    j5 = j6;
                    break;
                }
            } else {
                break;
            }
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f553e;
            p pVar = (p) atomicReferenceFieldUpdater.get(this);
            if (pVar != null) {
                return pVar;
            }
            p pVar2 = new p(this.f556a * 2, this.f557b);
            int i5 = (int) (1073741823 & j5);
            int i6 = (int) ((1152921503533105152L & j5) >> 30);
            while (true) {
                int i7 = this.c;
                int i8 = i5 & i7;
                if (i8 == (i7 & i6)) {
                    break;
                }
                Object obj = this.f558d.get(i8);
                if (obj == null) {
                    obj = new o(i5);
                }
                pVar2.f558d.set(pVar2.c & i5, obj);
                i5++;
            }
            atomicLongFieldUpdater.set(pVar2, (-1152921504606846977L) & j5);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, pVar2) && atomicReferenceFieldUpdater.get(this) == null) {
            }
        }
    }

    public final Object d() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f554f;
            long j5 = atomicLongFieldUpdater.get(this);
            if ((j5 & 1152921504606846976L) != 0) {
                return f555g;
            }
            int i5 = (int) (j5 & 1073741823);
            int i6 = (int) ((1152921503533105152L & j5) >> 30);
            int i7 = this.c;
            int i8 = i5 & i7;
            if ((i6 & i7) == i8) {
                return null;
            }
            AtomicReferenceArray atomicReferenceArray = this.f558d;
            Object obj = atomicReferenceArray.get(i8);
            boolean z5 = this.f557b;
            if (obj == null) {
                if (z5) {
                    return null;
                }
            } else if (obj instanceof o) {
                return null;
            } else {
                long j6 = (i5 + 1) & 1073741823;
                if (atomicLongFieldUpdater.compareAndSet(this, j5, (j5 & (-1073741824)) | j6)) {
                    atomicReferenceArray.set(i8, null);
                    return obj;
                } else if (z5) {
                    p pVar = this;
                    while (true) {
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f554f;
                        long j7 = atomicLongFieldUpdater2.get(pVar);
                        int i9 = (int) (j7 & 1073741823);
                        if ((j7 & 1152921504606846976L) != 0) {
                            pVar = pVar.c();
                        } else {
                            if (atomicLongFieldUpdater2.compareAndSet(pVar, j7, (j7 & (-1073741824)) | j6)) {
                                pVar.f558d.set(pVar.c & i9, null);
                                pVar = null;
                            } else {
                                continue;
                            }
                        }
                        if (pVar == null) {
                            return obj;
                        }
                    }
                }
            }
        }
    }
}
