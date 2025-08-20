package d5;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import x4.j0;
/* loaded from: classes.dex */
public abstract class g extends j0 {

    /* renamed from: e  reason: collision with root package name */
    public final b f1024e;

    public g(int i5, int i6, long j5, String str) {
        this.f1024e = new b(i5, i6, j5, str);
    }

    @Override // x4.s
    public final void O(i4.j jVar, Runnable runnable) {
        b bVar = this.f1024e;
        AtomicLongFieldUpdater atomicLongFieldUpdater = b.f1010j;
        bVar.b(runnable, j.f1032g, false);
    }
}
