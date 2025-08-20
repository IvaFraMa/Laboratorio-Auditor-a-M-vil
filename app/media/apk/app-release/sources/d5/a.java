package d5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import q4.m;
/* loaded from: classes.dex */
public final class a extends Thread {

    /* renamed from: k  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1002k = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl");
    public final l c;

    /* renamed from: d  reason: collision with root package name */
    public final m f1003d;

    /* renamed from: e  reason: collision with root package name */
    public int f1004e;

    /* renamed from: f  reason: collision with root package name */
    public long f1005f;

    /* renamed from: g  reason: collision with root package name */
    public long f1006g;

    /* renamed from: h  reason: collision with root package name */
    public int f1007h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f1008i;
    private volatile int indexInArray;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ b f1009j;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl;

    /* JADX WARN: Type inference failed for: r1v3, types: [q4.m, java.lang.Object] */
    public a(b bVar, int i5) {
        this.f1009j = bVar;
        setDaemon(true);
        this.c = new l();
        this.f1003d = new Object();
        this.f1004e = 4;
        this.nextParkedWorker = b.f1013m;
        r4.d.c.getClass();
        this.f1007h = r4.d.f2632d.a().nextInt();
        f(i5);
    }

    public final h a(boolean z5) {
        h e6;
        h e7;
        long j5;
        int i5 = this.f1004e;
        b bVar = this.f1009j;
        boolean z6 = true;
        h hVar = null;
        l lVar = this.c;
        if (i5 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b.f1011k;
            do {
                j5 = atomicLongFieldUpdater.get(bVar);
                if (((int) ((9223367638808264704L & j5) >> 42)) == 0) {
                    lVar.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l.f1035b;
                        h hVar2 = (h) atomicReferenceFieldUpdater.get(lVar);
                        if (hVar2 != null && hVar2.f1025d.f0a == 1) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(lVar, hVar2, null)) {
                                if (atomicReferenceFieldUpdater.get(lVar) != hVar2) {
                                    break;
                                }
                            }
                            hVar = hVar2;
                            break loop1;
                        }
                    }
                    int i6 = l.f1036d.get(lVar);
                    int i7 = l.c.get(lVar);
                    while (true) {
                        if (i6 != i7 && l.f1037e.get(lVar) != 0) {
                            i7--;
                            h c = lVar.c(i7, true);
                            if (c != null) {
                                hVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (hVar == null) {
                        h hVar3 = (h) bVar.f1018h.d();
                        if (hVar3 == null) {
                            return i(1);
                        }
                        return hVar3;
                    }
                    return hVar;
                }
            } while (!b.f1011k.compareAndSet(bVar, j5, j5 - 4398046511104L));
            this.f1004e = 1;
        }
        if (z5) {
            if (d(bVar.c * 2) != 0) {
                z6 = false;
            }
            if (!z6 || (e7 = e()) == null) {
                lVar.getClass();
                h hVar4 = (h) l.f1035b.getAndSet(lVar, null);
                if (hVar4 == null) {
                    hVar4 = lVar.b();
                }
                if (hVar4 == null) {
                    if (!z6 && (e6 = e()) != null) {
                        return e6;
                    }
                } else {
                    return hVar4;
                }
            } else {
                return e7;
            }
        } else {
            h e8 = e();
            if (e8 != null) {
                return e8;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i5) {
        int i6 = this.f1007h;
        int i7 = i6 ^ (i6 << 13);
        int i8 = i7 ^ (i7 >> 17);
        int i9 = i8 ^ (i8 << 5);
        this.f1007h = i9;
        int i10 = i5 - 1;
        return (i10 & i5) == 0 ? i9 & i10 : (i9 & Integer.MAX_VALUE) % i5;
    }

    public final h e() {
        e eVar;
        int d6 = d(2);
        b bVar = this.f1009j;
        if (d6 == 0) {
            h hVar = (h) bVar.f1017g.d();
            if (hVar != null) {
                return hVar;
            }
            eVar = bVar.f1018h;
        } else {
            h hVar2 = (h) bVar.f1018h.d();
            if (hVar2 != null) {
                return hVar2;
            }
            eVar = bVar.f1017g;
        }
        return (h) eVar.d();
    }

    public final void f(int i5) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1009j.f1016f);
        sb.append("-worker-");
        sb.append(i5 == 0 ? "TERMINATED" : String.valueOf(i5));
        setName(sb.toString());
        this.indexInArray = i5;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(int i5) {
        int i6 = this.f1004e;
        boolean z5 = true;
        if (i6 != 1) {
            z5 = false;
        }
        if (z5) {
            b.f1011k.addAndGet(this.f1009j, 4398046511104L);
        }
        if (i6 != i5) {
            this.f1004e = i5;
        }
        return z5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
        r19 = r6;
        r6 = -2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final d5.h i(int r24) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d5.a.i(int):d5.h");
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x0004, code lost:
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d5.a.run():void");
    }
}
