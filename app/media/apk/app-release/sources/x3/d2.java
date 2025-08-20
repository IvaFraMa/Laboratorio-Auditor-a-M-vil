package x3;
/* loaded from: classes.dex */
public final class d2 implements Runnable {
    public final /* synthetic */ p0 c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f3652d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ l2 f3653e;

    public d2(l2 l2Var, p0 p0Var, boolean z5) {
        this.f3653e = l2Var;
        this.c = p0Var;
        this.f3652d = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3653e.f3853u.i(this.c, this.f3652d);
    }
}
