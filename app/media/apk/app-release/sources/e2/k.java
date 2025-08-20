package e2;
/* loaded from: classes.dex */
public final class k {

    /* renamed from: d  reason: collision with root package name */
    public static final k f1084d = new k(null, null, 0);

    /* renamed from: a  reason: collision with root package name */
    public final int f1085a;

    /* renamed from: b  reason: collision with root package name */
    public final k f1086b;
    public final String c;

    public k(k kVar, String str, int i5) {
        this.f1086b = kVar;
        this.c = str;
        this.f1085a = i5;
    }

    public final String toString() {
        int i5 = this.f1085a;
        if (i5 == 0) {
            return "";
        }
        String str = this.c;
        if (i5 == 1) {
            return str;
        }
        return this.f1086b.toString() + "." + str;
    }
}
