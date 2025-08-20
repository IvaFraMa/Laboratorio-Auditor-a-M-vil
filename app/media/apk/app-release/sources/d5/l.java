package d5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public final class l {

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1035b = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "lastScheduledTask");
    public static final AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(l.class, "producerIndex");

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1036d = AtomicIntegerFieldUpdater.newUpdater(l.class, "consumerIndex");

    /* renamed from: e  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1037e = AtomicIntegerFieldUpdater.newUpdater(l.class, "blockingTasksInBuffer");

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReferenceArray f1038a = new AtomicReferenceArray(128);
    private volatile int blockingTasksInBuffer;
    private volatile int consumerIndex;
    private volatile Object lastScheduledTask;
    private volatile int producerIndex;

    public final h a(h hVar) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = c;
        if (atomicIntegerFieldUpdater.get(this) - f1036d.get(this) == 127) {
            return hVar;
        }
        if (hVar.f1025d.f0a == 1) {
            f1037e.incrementAndGet(this);
        }
        int i5 = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.f1038a;
            if (atomicReferenceArray.get(i5) != null) {
                Thread.yield();
            } else {
                atomicReferenceArray.lazySet(i5, hVar);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
        }
    }

    public final h b() {
        h hVar;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f1036d;
            int i5 = atomicIntegerFieldUpdater.get(this);
            if (i5 - c.get(this) == 0) {
                return null;
            }
            int i6 = i5 & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i5, i5 + 1) && (hVar = (h) this.f1038a.getAndSet(i6, null)) != null) {
                if (hVar.f1025d.f0a == 1) {
                    f1037e.decrementAndGet(this);
                }
                return hVar;
            }
        }
    }

    public final h c(int i5, boolean z5) {
        int i6 = i5 & 127;
        AtomicReferenceArray atomicReferenceArray = this.f1038a;
        h hVar = (h) atomicReferenceArray.get(i6);
        if (hVar != null) {
            boolean z6 = true;
            if (hVar.f1025d.f0a != 1) {
                z6 = false;
            }
            if (z6 == z5) {
                while (!atomicReferenceArray.compareAndSet(i6, hVar, null)) {
                    if (atomicReferenceArray.get(i6) != hVar) {
                    }
                }
                if (z5) {
                    f1037e.decrementAndGet(this);
                }
                return hVar;
            }
        }
        return null;
    }
}
