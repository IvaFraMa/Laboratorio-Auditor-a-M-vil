package x3;
/* loaded from: classes.dex */
public final class h implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ k f3726d;

    public /* synthetic */ h(k kVar, int i5) {
        this.c = i5;
        this.f3726d = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.c;
        k kVar = this.f3726d;
        switch (i5) {
            case 0:
                ((z3) kVar.f3810e).q();
                return;
            default:
                ((z3) kVar.f3810e).close();
                return;
        }
    }
}
