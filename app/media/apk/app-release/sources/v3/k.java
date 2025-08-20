package v3;
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3213a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final e f3214b;
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f3215d;

    public k(e eVar, int i5, boolean z5) {
        m2.d0.j(eVar, "callOptions");
        this.f3214b = eVar;
        this.c = i5;
        this.f3215d = z5;
    }

    public final String toString() {
        switch (this.f3213a) {
            case 1:
                g1.f C = m2.d0.C(this);
                C.b(this.f3214b, "callOptions");
                C.d(String.valueOf(this.c), "previousAttempts");
                C.c("isTransparentRetry", this.f3215d);
                return C.toString();
            default:
                return super.toString();
        }
    }
}
