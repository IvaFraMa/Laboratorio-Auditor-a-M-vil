package x3;
/* loaded from: classes.dex */
public final class q5 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s5 f3986a;

    public q5(s5 s5Var) {
        this.f3986a = s5Var;
    }

    public final void a(v3.y1 y1Var) {
        boolean e6 = y1Var.e();
        s5 s5Var = this.f3986a;
        if (e6) {
            v vVar = (v) s5Var.f4025e;
            v3.d2 d2Var = vVar.f4073b;
            d2Var.d();
            d2Var.execute(new b.a(19, vVar));
            return;
        }
        ((v) s5Var.f4025e).a(new v0(12, s5Var));
    }
}
