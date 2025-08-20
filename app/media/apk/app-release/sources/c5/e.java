package c5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f533a = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_next");

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f534b = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_prev");
    private volatile Object _next;
    private volatile Object _prev;

    public e(e eVar) {
        this._prev = eVar;
    }

    public final void a() {
        f534b.lazySet(this, null);
    }

    public final e b() {
        Object obj = f533a.get(this);
        if (obj == d.f530a) {
            return null;
        }
        return (e) obj;
    }

    public abstract boolean c();

    public final void d() {
        e eVar;
        e b6;
        if (b() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f534b;
            e eVar2 = (e) atomicReferenceFieldUpdater.get(this);
            while (eVar2 != null && eVar2.c()) {
                eVar2 = (e) atomicReferenceFieldUpdater.get(eVar2);
            }
            e b7 = b();
            h4.i.d(b7);
            while (b7.c() && (b6 = b7.b()) != null) {
                b7 = b6;
            }
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(b7);
                if (((e) obj) == null) {
                    eVar = null;
                } else {
                    eVar = eVar2;
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(b7, obj, eVar)) {
                    if (atomicReferenceFieldUpdater.get(b7) != obj) {
                        break;
                    }
                }
            }
            if (eVar2 != null) {
                f533a.set(eVar2, b7);
            }
            if (!b7.c() || b7.b() == null) {
                if (eVar2 == null || !eVar2.c()) {
                    return;
                }
            }
        }
    }
}
