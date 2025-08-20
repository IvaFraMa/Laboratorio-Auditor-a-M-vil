package x3;
/* loaded from: classes.dex */
public final class z4 implements e5 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4168a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a3 f4169b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z4(a3 a3Var, Object obj, int i5) {
        this.f4168a = i5;
        this.f4169b = a3Var;
        this.c = obj;
    }

    @Override // x3.e5
    public final void a(m5 m5Var) {
        int i5 = this.f4168a;
        Object obj = this.c;
        switch (i5) {
            case 0:
                m5Var.f3880a.h((String) obj);
                return;
            case 1:
                m5Var.f3880a.c((v3.o) obj);
                return;
            case 2:
                m5Var.f3880a.j((v3.y) obj);
                return;
            case 3:
                m5Var.f3880a.i((v3.a0) obj);
                return;
            default:
                m5Var.f3880a.g(this.f4169b.f3581a.d(obj));
                m5Var.f3880a.flush();
                return;
        }
    }
}
