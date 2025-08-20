package n0;
/* loaded from: classes.dex */
public final class z implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f2112d;

    public /* synthetic */ z(int i5, Object obj) {
        this.c = i5;
        this.f2112d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.c;
        Object obj = this.f2112d;
        switch (i5) {
            case 0:
                ((a0) obj).f2041g.b(new l0.a(4));
                return;
            case 1:
                ((q) obj).h();
                return;
            default:
                com.google.android.gms.common.internal.a aVar = ((p) obj).f2081a.f2083b;
                aVar.d(aVar.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
        }
    }
}
