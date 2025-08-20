package x1;
/* loaded from: classes.dex */
public final class p0 {

    /* renamed from: a  reason: collision with root package name */
    public int f3504a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3505b;

    public p0(int i5, int i6, int i7) {
        boolean z5;
        if (i7 != 1) {
            if ((i5 & 1) == i5) {
                z5 = true;
            } else {
                z5 = false;
            }
            z3.d.x("Generator ID %d contains more than %d reserved bits", z5, Integer.valueOf(i5), 1);
            this.f3505b = i5;
            z3.d.x("Cannot supply target ID from different generator ID", (i6 & 1) == i5, new Object[0]);
            this.f3504a = i6;
            return;
        }
        this.f3504a = i5;
        this.f3505b = i6;
    }
}
