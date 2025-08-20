package x3;
/* loaded from: classes.dex */
public final class s5 extends o1 {

    /* renamed from: g  reason: collision with root package name */
    public static final v3.b f4024g = new v3.b("io.grpc.internal.RetryingNameResolver.RESOLUTION_RESULT_LISTENER_KEY");

    /* renamed from: e  reason: collision with root package name */
    public final p5 f4025e;

    /* renamed from: f  reason: collision with root package name */
    public final v3.d2 f4026f;

    public s5(h1 h1Var, v vVar, v3.d2 d2Var) {
        super(h1Var);
        this.f4025e = vVar;
        this.f4026f = d2Var;
    }

    @Override // x3.o1, v3.f
    public final void p() {
        super.p();
        v vVar = (v) this.f4025e;
        v3.d2 d2Var = vVar.f4073b;
        d2Var.d();
        d2Var.execute(new b.a(19, vVar));
    }

    @Override // x3.o1, v3.f
    public final void q(v3.g0 g0Var) {
        super.q(new r5(this, g0Var));
    }
}
