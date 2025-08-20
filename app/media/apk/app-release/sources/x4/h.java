package x4;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public final class h extends r0 {

    /* renamed from: g  reason: collision with root package name */
    public final e f4188g;

    public h(e eVar) {
        this.f4188g = eVar;
    }

    @Override // p4.l
    public final /* bridge */ /* synthetic */ Object h(Object obj) {
        o((Throwable) obj);
        return g4.i.f1357a;
    }

    @Override // x4.t0
    public final void o(Throwable th) {
        x0 n5 = n();
        e eVar = this.f4188g;
        eVar.getClass();
        CancellationException x5 = n5.x();
        if (eVar.s()) {
            i4.e eVar2 = eVar.f4181f;
            h4.i.e(eVar2, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            c5.h hVar = (c5.h) eVar2;
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c5.h.f536j;
                Object obj = atomicReferenceFieldUpdater.get(hVar);
                g1.d dVar = c5.i.f542b;
                if (h4.i.b(obj, dVar)) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar, dVar, x5)) {
                        if (atomicReferenceFieldUpdater.get(hVar) != dVar) {
                            break;
                        }
                    }
                    return;
                } else if (!(obj instanceof Throwable)) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(hVar) != obj) {
                            break;
                        }
                    }
                    break loop0;
                } else {
                    return;
                }
            }
        }
        eVar.m(x5);
        if (!eVar.s()) {
            eVar.n();
        }
    }
}
