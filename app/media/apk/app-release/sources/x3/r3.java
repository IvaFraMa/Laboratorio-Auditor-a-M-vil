package x3;

import java.lang.ref.ReferenceQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class r3 extends n1 {
    public static final ReferenceQueue c = new ReferenceQueue();

    /* renamed from: d  reason: collision with root package name */
    public static final ConcurrentHashMap f3992d = new ConcurrentHashMap();

    /* renamed from: e  reason: collision with root package name */
    public static final Logger f3993e = Logger.getLogger(r3.class.getName());

    /* renamed from: b  reason: collision with root package name */
    public final q3 f3994b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(n3 n3Var) {
        super(n3Var);
        ReferenceQueue referenceQueue = c;
        ConcurrentHashMap concurrentHashMap = f3992d;
        this.f3994b = new q3(this, n3Var, referenceQueue, concurrentHashMap);
    }

    @Override // v3.a1
    public final v3.a1 x() {
        q3 q3Var = this.f3994b;
        if (!q3Var.f3983e.getAndSet(true)) {
            q3Var.clear();
        }
        return this.f3885a.x();
    }

    @Override // v3.a1
    public final v3.a1 y() {
        q3 q3Var = this.f3994b;
        if (!q3Var.f3983e.getAndSet(true)) {
            q3Var.clear();
        }
        return this.f3885a.y();
    }
}
