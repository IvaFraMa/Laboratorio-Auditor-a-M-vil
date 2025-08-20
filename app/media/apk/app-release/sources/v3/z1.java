package v3;
/* loaded from: classes.dex */
public final class z1 extends Exception {
    public final y1 c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f3334d;

    public z1(y1 y1Var) {
        super(y1.b(y1Var), y1Var.c);
        this.c = y1Var;
        this.f3334d = true;
        fillInStackTrace();
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return this.f3334d ? super.fillInStackTrace() : this;
    }
}
