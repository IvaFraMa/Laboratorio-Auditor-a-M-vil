package x3;
/* loaded from: classes.dex */
public final class r extends v3.u0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3987a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r() {
        this(0);
        this.f3987a = 0;
    }

    @Override // v3.u0
    public final v3.s0 a(q4 q4Var) {
        switch (this.f3987a) {
            case 0:
                return v3.s0.f3266e;
            case 1:
                return v3.s0.f3266e;
            default:
                return v3.s0.f3266e;
        }
    }

    public final String toString() {
        switch (this.f3987a) {
            case 0:
                return new g1.f(r.class.getSimpleName()).toString();
            case 1:
                return "EMPTY_PICKER";
            default:
                return "BUFFER_PICKER";
        }
    }

    public /* synthetic */ r(int i5) {
        this.f3987a = i5;
    }
}
