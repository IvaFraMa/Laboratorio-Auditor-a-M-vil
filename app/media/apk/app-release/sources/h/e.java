package h;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import x4.x;
/* loaded from: classes.dex */
public final class e extends x {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f1364a;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f1365b;
    public final AtomicReferenceFieldUpdater c;

    /* renamed from: d  reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f1366d;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f1367e;

    public e(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f1364a = atomicReferenceFieldUpdater;
        this.f1365b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.f1366d = atomicReferenceFieldUpdater4;
        this.f1367e = atomicReferenceFieldUpdater5;
    }

    @Override // x4.x
    public final void A(g gVar, g gVar2) {
        this.f1365b.lazySet(gVar, gVar2);
    }

    @Override // x4.x
    public final void B(g gVar, Thread thread) {
        this.f1364a.lazySet(gVar, thread);
    }

    @Override // x4.x
    public final boolean c(h hVar, d dVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        d dVar2 = d.f1362b;
        do {
            atomicReferenceFieldUpdater = this.f1366d;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, dVar, dVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == dVar);
        return false;
    }

    @Override // x4.x
    public final boolean d(h hVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f1367e;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == obj);
        return false;
    }

    @Override // x4.x
    public final boolean e(h hVar, g gVar, g gVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.c;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, gVar, gVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == gVar);
        return false;
    }
}
