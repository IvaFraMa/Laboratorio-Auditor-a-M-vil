package c5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public abstract class b extends t {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f524a = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_consensus");
    private volatile Object _consensus = a.f519a;

    @Override // c5.t
    public final Object a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f524a;
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        g1.d dVar = a.f519a;
        if (obj2 == dVar) {
            g1.d c = c(obj);
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 == dVar) {
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, dVar, c)) {
                        obj2 = c;
                        break;
                    } else if (atomicReferenceFieldUpdater.get(this) != dVar) {
                        obj2 = atomicReferenceFieldUpdater.get(this);
                        break;
                    }
                }
            }
        }
        b(obj, obj2);
        return obj2;
    }

    public abstract void b(Object obj, Object obj2);

    public abstract g1.d c(Object obj);
}
