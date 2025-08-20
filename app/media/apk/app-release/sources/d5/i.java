package d5;

import x4.x;
/* loaded from: classes.dex */
public final class i extends h {

    /* renamed from: e  reason: collision with root package name */
    public final Runnable f1026e;

    public i(Runnable runnable, long j5, a.a aVar) {
        super(j5, aVar);
        this.f1026e = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f1026e.run();
        } finally {
            this.f1025d.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f1026e;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(x.r(runnable));
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        sb.append(this.f1025d);
        sb.append(']');
        return sb.toString();
    }
}
