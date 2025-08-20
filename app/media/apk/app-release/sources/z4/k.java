package z4;

import c5.x;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
/* loaded from: classes.dex */
public final class k extends x {

    /* renamed from: e  reason: collision with root package name */
    public final c f4689e;

    /* renamed from: f  reason: collision with root package name */
    public final AtomicReferenceArray f4690f;

    public k(long j5, k kVar, c cVar, int i5) {
        super(j5, kVar, i5);
        this.f4689e = cVar;
        this.f4690f = new AtomicReferenceArray(e.f4668b * 2);
    }

    @Override // c5.x
    public final int f() {
        return e.f4668b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x005b, code lost:
        m(r7, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005e, code lost:
        if (r1 == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0060, code lost:
        h4.i.d(r4);
        r7 = r4.f4665d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0065, code lost:
        if (r7 == null) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0067, code lost:
        z3.d.d(r7, r0, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006a, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
        return;
     */
    @Override // c5.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(int r7, i4.j r8) {
        /*
            r6 = this;
            int r0 = z4.e.f4668b
            if (r7 < r0) goto L6
            r1 = 1
            goto L7
        L6:
            r1 = 0
        L7:
            if (r1 == 0) goto La
            int r7 = r7 - r0
        La:
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r6.f4690f
            int r2 = r7 * 2
            java.lang.Object r0 = r0.get(r2)
        L12:
            java.lang.Object r2 = r6.k(r7)
            boolean r3 = r2 instanceof x4.j1
            z4.c r4 = r6.f4689e
            r5 = 0
            if (r3 != 0) goto L6b
            boolean r3 = r2 instanceof z4.s
            if (r3 == 0) goto L22
            goto L6b
        L22:
            g1.d r3 = z4.e.f4675j
            if (r2 == r3) goto L5b
            g1.d r3 = z4.e.f4676k
            if (r2 != r3) goto L2b
            goto L5b
        L2b:
            g1.d r3 = z4.e.f4672g
            if (r2 == r3) goto L12
            g1.d r3 = z4.e.f4671f
            if (r2 != r3) goto L34
            goto L12
        L34:
            g1.d r7 = z4.e.f4674i
            if (r2 == r7) goto L5a
            g1.d r7 = z4.e.f4669d
            if (r2 != r7) goto L3d
            goto L5a
        L3d:
            g1.d r7 = z4.e.f4677l
            if (r2 != r7) goto L42
            return
        L42:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "unexpected state: "
            r8.<init>(r0)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L5a:
            return
        L5b:
            r6.m(r7, r5)
            if (r1 == 0) goto L6a
            h4.i.d(r4)
            p4.l r7 = r4.f4665d
            if (r7 == 0) goto L6a
            z3.d.d(r7, r0, r8)
        L6a:
            return
        L6b:
            if (r1 == 0) goto L70
            g1.d r3 = z4.e.f4675j
            goto L72
        L70:
            g1.d r3 = z4.e.f4676k
        L72:
            boolean r2 = r6.j(r2, r7, r3)
            if (r2 == 0) goto L12
            r6.m(r7, r5)
            r2 = r1 ^ 1
            r6.l(r7, r2)
            if (r1 == 0) goto L8c
            h4.i.d(r4)
            p4.l r7 = r4.f4665d
            if (r7 == 0) goto L8c
            z3.d.d(r7, r0, r8)
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.k.g(int, i4.j):void");
    }

    public final boolean j(Object obj, int i5, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f4690f;
        int i6 = (i5 * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i6, obj, obj2)) {
            if (atomicReferenceArray.get(i6) != obj) {
                return false;
            }
        }
        return true;
    }

    public final Object k(int i5) {
        return this.f4690f.get((i5 * 2) + 1);
    }

    public final void l(int i5, boolean z5) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j5;
        AtomicLongFieldUpdater atomicLongFieldUpdater2;
        boolean z6;
        long j6;
        if (z5) {
            c cVar = this.f4689e;
            h4.i.d(cVar);
            long j7 = (this.c * e.f4668b) + i5;
            if (!cVar.t()) {
                do {
                    atomicLongFieldUpdater = c.f4658g;
                } while (atomicLongFieldUpdater.get(cVar) <= j7);
                int i6 = e.c;
                int i7 = 0;
                while (true) {
                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = c.f4659h;
                    if (i7 < i6) {
                        long j8 = atomicLongFieldUpdater.get(cVar);
                        if (j8 == (atomicLongFieldUpdater3.get(cVar) & 4611686018427387903L) && j8 == atomicLongFieldUpdater.get(cVar)) {
                            break;
                        }
                        i7++;
                    } else {
                        do {
                            j5 = atomicLongFieldUpdater3.get(cVar);
                        } while (!atomicLongFieldUpdater3.compareAndSet(cVar, j5, 4611686018427387904L + (j5 & 4611686018427387903L)));
                        while (true) {
                            long j9 = atomicLongFieldUpdater.get(cVar);
                            atomicLongFieldUpdater2 = c.f4659h;
                            long j10 = atomicLongFieldUpdater2.get(cVar);
                            long j11 = j10 & 4611686018427387903L;
                            if ((j10 & 4611686018427387904L) != 0) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (j9 == j11 && j9 == atomicLongFieldUpdater.get(cVar)) {
                                break;
                            } else if (!z6) {
                                atomicLongFieldUpdater2.compareAndSet(cVar, j10, j11 + 4611686018427387904L);
                            }
                        }
                        do {
                            j6 = atomicLongFieldUpdater2.get(cVar);
                        } while (!atomicLongFieldUpdater2.compareAndSet(cVar, j6, j6 & 4611686018427387903L));
                    }
                }
            }
        }
        h();
    }

    public final void m(int i5, Object obj) {
        this.f4690f.lazySet(i5 * 2, obj);
    }

    public final void n(int i5, g1.d dVar) {
        this.f4690f.set((i5 * 2) + 1, dVar);
    }
}
