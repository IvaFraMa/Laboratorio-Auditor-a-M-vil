package c5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public static final g1.d f530a = new g1.d("CLOSED", 2);

    public static final Object a(x xVar, long j5) {
        z4.d dVar = z4.d.f4666k;
        while (true) {
            long j6 = xVar.c;
            if (j6 >= j5 && !xVar.c()) {
                return xVar;
            }
            Object obj = e.f533a.get(xVar);
            g1.d dVar2 = f530a;
            if (obj == dVar2) {
                return dVar2;
            }
            x xVar2 = (x) ((e) obj);
            if (xVar2 != null) {
                xVar = xVar2;
            } else {
                x xVar3 = (x) dVar.g(Long.valueOf(j6 + 1), xVar);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e.f533a;
                    if (atomicReferenceFieldUpdater.compareAndSet(xVar, null, xVar3)) {
                        if (xVar.c()) {
                            xVar.d();
                        }
                        xVar = xVar3;
                    } else if (atomicReferenceFieldUpdater.get(xVar) != null) {
                        break;
                    }
                }
            }
        }
    }
}
