package b1;
/* loaded from: classes.dex */
public final class c extends d {

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f316f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(int i5) {
        super(0, null, null);
        this.f316f = i5;
        if (i5 != 1) {
            if (i5 != 2) {
                return;
            } else {
                super(1, null, null);
                return;
            }
        }
        super(2, null, null);
    }

    @Override // b1.d
    public final String toString() {
        switch (this.f316f) {
            case 0:
                return "[ButtCap]";
            case 1:
                return "[RoundCap]";
            default:
                return "[SquareCap]";
        }
    }
}
