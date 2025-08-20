package v3;
/* loaded from: classes.dex */
public final class c2 implements Runnable {
    public final Runnable c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3160d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f3161e;

    public c2(Runnable runnable) {
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f3160d) {
            return;
        }
        this.f3161e = true;
        this.c.run();
    }
}
