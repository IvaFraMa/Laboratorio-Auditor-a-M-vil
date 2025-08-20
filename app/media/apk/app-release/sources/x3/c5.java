package x3;
/* loaded from: classes.dex */
public final class c5 implements e5 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3642a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f3643b;

    public /* synthetic */ c5(int i5, int i6) {
        this.f3642a = i6;
        this.f3643b = i5;
    }

    @Override // x3.e5
    public final void a(m5 m5Var) {
        int i5 = this.f3642a;
        int i6 = this.f3643b;
        switch (i5) {
            case 0:
                m5Var.f3880a.d(i6);
                return;
            case 1:
                m5Var.f3880a.b(i6);
                return;
            default:
                m5Var.f3880a.a(i6);
                return;
        }
    }
}
