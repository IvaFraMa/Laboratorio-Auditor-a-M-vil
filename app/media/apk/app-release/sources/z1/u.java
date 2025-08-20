package z1;
/* loaded from: classes.dex */
public final /* synthetic */ class u implements e2.i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4564a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ x f4565b;

    public /* synthetic */ u(x xVar, int i5) {
        this.f4564a = i5;
        this.f4565b = xVar;
    }

    @Override // e2.i
    public final void accept(Object obj) {
        int i5 = this.f4564a;
        x xVar = this.f4565b;
        switch (i5) {
            case 0:
                xVar.a(Long.valueOf(((j1) obj).c));
                return;
            default:
                xVar.a((Long) obj);
                return;
        }
    }
}
