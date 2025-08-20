package b1;
/* loaded from: classes.dex */
public final class h extends p {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f331e;

    /* renamed from: f  reason: collision with root package name */
    public final float f332f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(float f6, int i5) {
        super(0, Float.valueOf(Math.max(f6, 0.0f)));
        this.f331e = i5;
        if (i5 != 1) {
            this.f332f = Math.max(f6, 0.0f);
            return;
        }
        super(2, Float.valueOf(Math.max(f6, 0.0f)));
        this.f332f = Math.max(f6, 0.0f);
    }

    @Override // b1.p
    public final String toString() {
        int i5 = this.f331e;
        float f6 = this.f332f;
        switch (i5) {
            case 0:
                return "[Dash: length=" + f6 + "]";
            default:
                return "[Gap: length=" + f6 + "]";
        }
    }
}
