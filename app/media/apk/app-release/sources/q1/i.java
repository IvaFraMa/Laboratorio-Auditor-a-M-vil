package q1;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import o.a0;
/* loaded from: classes.dex */
public final class i extends h.h implements ScheduledFuture {

    /* renamed from: k  reason: collision with root package name */
    public static final /* synthetic */ int f2535k = 0;

    /* renamed from: j  reason: collision with root package name */
    public final ScheduledFuture f2536j;

    public i(h hVar) {
        this.f2536j = hVar.a(new a0(4, this));
    }

    @Override // h.h
    public final void b() {
        boolean z5;
        ScheduledFuture scheduledFuture = this.f2536j;
        Object obj = this.c;
        if ((obj instanceof h.a) && ((h.a) obj).f1359a) {
            z5 = true;
        } else {
            z5 = false;
        }
        scheduledFuture.cancel(z5);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f2536j.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f2536j.getDelay(timeUnit);
    }
}
