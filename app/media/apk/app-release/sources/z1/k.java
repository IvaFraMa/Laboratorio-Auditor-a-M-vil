package z1;
/* loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ r f4500d;

    public /* synthetic */ k(r rVar, int i5) {
        this.c = i5;
        this.f4500d = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.c;
        r rVar = this.f4500d;
        switch (i5) {
            case 0:
                rVar.f4535b.a();
                return;
            case 1:
                rVar.c.a();
                return;
            default:
                rVar.f4535b.h();
                return;
        }
    }
}
