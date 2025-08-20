package v3;
/* loaded from: classes.dex */
public final class a2 extends RuntimeException {
    public final y1 c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f3150d;

    public a2(y1 y1Var) {
        super(y1.b(y1Var), y1Var.c);
        this.c = y1Var;
        this.f3150d = true;
        fillInStackTrace();
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return this.f3150d ? super.fillInStackTrace() : this;
    }
}
