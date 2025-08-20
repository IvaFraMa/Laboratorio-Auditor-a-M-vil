package x3;

import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public final class q implements u2 {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicLong f3974a;

    public q(int i5) {
        if (i5 != 1) {
            this.f3974a = new AtomicLong();
        } else {
            this.f3974a = new AtomicLong();
        }
    }

    @Override // x3.u2
    public final void a() {
        this.f3974a.getAndAdd(1L);
    }
}
