package b1;
/* loaded from: classes.dex */
public final class g extends d {

    /* renamed from: f  reason: collision with root package name */
    public final b f329f;

    /* renamed from: g  reason: collision with root package name */
    public final float f330g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(b bVar, float f6) {
        super(3, bVar, Float.valueOf(f6));
        if (bVar != null) {
            if (f6 > 0.0f) {
                this.f329f = bVar;
                this.f330g = f6;
                return;
            }
            throw new IllegalArgumentException("refWidth must be positive");
        }
        throw new NullPointerException("bitmapDescriptor must not be null");
    }

    @Override // b1.d
    public final String toString() {
        String valueOf = String.valueOf(this.f329f);
        return "[CustomCap: bitmapDescriptor=" + valueOf + " refWidth=" + this.f330g + "]";
    }
}
