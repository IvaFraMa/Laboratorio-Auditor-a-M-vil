package x3;
/* loaded from: classes.dex */
public final class e implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ f f3668d;

    public e(f fVar, int i5) {
        this.f3668d = fVar;
        this.c = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.f3668d;
        try {
            f4.b.d();
            f4.b.b();
            fVar.f3697a.a(this.c);
            f4.b.f1274a.getClass();
        } catch (Throwable th) {
            ((y3.k) fVar).b(th);
        }
    }
}
