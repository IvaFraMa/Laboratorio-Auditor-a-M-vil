package g1;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1342a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1343b;

    public d() {
        this.f1342a = 1;
    }

    public final String toString() {
        switch (this.f1342a) {
            case 2:
                return "<" + this.f1343b + '>';
            default:
                return super.toString();
        }
    }

    public d(String str, int i5) {
        this.f1342a = i5;
        if (i5 == 2) {
            this.f1343b = str;
            return;
        }
        str.getClass();
        this.f1343b = str;
    }
}
