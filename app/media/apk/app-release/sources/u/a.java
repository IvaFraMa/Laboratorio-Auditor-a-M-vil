package u;
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f2956d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f2957e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f2958f;

    public /* synthetic */ a(int i5, int i6, Object obj, Object obj2) {
        this.c = i6;
        this.f2958f = obj;
        this.f2956d = i5;
        this.f2957e = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.c;
        Object obj = this.f2957e;
        int i6 = this.f2956d;
        Object obj2 = this.f2958f;
        switch (i5) {
            case 0:
                ((b) obj2).f2960b.f(i6, obj);
                return;
            case 1:
                ((d) obj2).f(i6, obj);
                return;
            default:
                d2.b bVar = (d2.b) obj2;
                bVar.getClass();
                if (z3.d.I()) {
                    z3.d.p(1, ((d2.c) bVar.f868d).getClass().getSimpleName(), "(%x) Stream received (%s): %s", Integer.valueOf(System.identityHashCode((d2.c) bVar.f868d)), Integer.valueOf(i6), obj);
                }
                d2.c cVar = (d2.c) bVar.f868d;
                if (i6 == 1) {
                    cVar.e(obj);
                    return;
                } else {
                    cVar.f(obj);
                    return;
                }
        }
    }
}
