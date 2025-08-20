package z4;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import x4.c1;
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    public static final k f4667a = new k(-1, null, null, 0);

    /* renamed from: b  reason: collision with root package name */
    public static final int f4668b = h4.i.z("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12);
    public static final int c = h4.i.z("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12);

    /* renamed from: d  reason: collision with root package name */
    public static final g1.d f4669d = new g1.d("BUFFERED", 2);

    /* renamed from: e  reason: collision with root package name */
    public static final g1.d f4670e = new g1.d("SHOULD_BUFFER", 2);

    /* renamed from: f  reason: collision with root package name */
    public static final g1.d f4671f = new g1.d("S_RESUMING_BY_RCV", 2);

    /* renamed from: g  reason: collision with root package name */
    public static final g1.d f4672g = new g1.d("RESUMING_BY_EB", 2);

    /* renamed from: h  reason: collision with root package name */
    public static final g1.d f4673h = new g1.d("POISONED", 2);

    /* renamed from: i  reason: collision with root package name */
    public static final g1.d f4674i = new g1.d("DONE_RCV", 2);

    /* renamed from: j  reason: collision with root package name */
    public static final g1.d f4675j = new g1.d("INTERRUPTED_SEND", 2);

    /* renamed from: k  reason: collision with root package name */
    public static final g1.d f4676k = new g1.d("INTERRUPTED_RCV", 2);

    /* renamed from: l  reason: collision with root package name */
    public static final g1.d f4677l = new g1.d("CHANNEL_CLOSED", 2);

    /* renamed from: m  reason: collision with root package name */
    public static final g1.d f4678m = new g1.d("SUSPEND", 2);

    /* renamed from: n  reason: collision with root package name */
    public static final g1.d f4679n = new g1.d("SUSPEND_NO_WAITER", 2);

    /* renamed from: o  reason: collision with root package name */
    public static final g1.d f4680o = new g1.d("FAILED", 2);
    public static final g1.d p = new g1.d("NO_RECEIVE_RESULT", 2);

    /* renamed from: q  reason: collision with root package name */
    public static final g1.d f4681q = new g1.d("CLOSE_HANDLER_CLOSED", 2);

    /* renamed from: r  reason: collision with root package name */
    public static final g1.d f4682r = new g1.d("CLOSE_HANDLER_INVOKED", 2);

    /* renamed from: s  reason: collision with root package name */
    public static final g1.d f4683s = new g1.d("NO_CLOSE_CAUSE", 2);

    public static final boolean a(x4.d dVar, Object obj, p4.l lVar) {
        g1.d dVar2;
        x4.e eVar = (x4.e) dVar;
        eVar.getClass();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = x4.e.f4179i;
            Object obj2 = atomicReferenceFieldUpdater.get(eVar);
            if (obj2 instanceof c1) {
                c1 c1Var = (c1) obj2;
                Object w5 = x4.e.w(obj, eVar.f4174e, lVar);
                while (!atomicReferenceFieldUpdater.compareAndSet(eVar, obj2, w5)) {
                    if (atomicReferenceFieldUpdater.get(eVar) != obj2) {
                        break;
                    }
                }
                if (!eVar.s()) {
                    eVar.n();
                }
                dVar2 = x4.f.f4183a;
            } else {
                boolean z5 = obj2 instanceof x4.l;
                dVar2 = null;
                break;
            }
        }
        if (dVar2 != null) {
            eVar.o(eVar.f4174e);
            return true;
        }
        return false;
    }
}
