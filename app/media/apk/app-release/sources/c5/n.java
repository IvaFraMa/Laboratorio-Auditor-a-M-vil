package c5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f551a = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_cur");
    private volatile Object _cur = new p(8, false);

    public final boolean a(Object obj) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f551a;
            p pVar = (p) atomicReferenceFieldUpdater.get(this);
            int a6 = pVar.a(obj);
            if (a6 == 0) {
                return true;
            }
            if (a6 == 1) {
                p c = pVar.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, pVar, c) && atomicReferenceFieldUpdater.get(this) == pVar) {
                }
            } else if (a6 == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f551a;
            p pVar = (p) atomicReferenceFieldUpdater.get(this);
            if (pVar.b()) {
                return;
            }
            p c = pVar.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, pVar, c) && atomicReferenceFieldUpdater.get(this) == pVar) {
            }
        }
    }

    public final int c() {
        p pVar = (p) f551a.get(this);
        pVar.getClass();
        long j5 = p.f554f.get(pVar);
        return 1073741823 & (((int) ((j5 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j5)));
    }

    public final Object d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f551a;
            p pVar = (p) atomicReferenceFieldUpdater.get(this);
            Object d6 = pVar.d();
            if (d6 != p.f555g) {
                return d6;
            }
            p c = pVar.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, pVar, c) && atomicReferenceFieldUpdater.get(this) == pVar) {
            }
        }
    }
}
