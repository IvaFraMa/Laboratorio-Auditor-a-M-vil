package j3;
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1843a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1844b;
    public final Object c;

    public /* synthetic */ m(int i5, Object obj, String str) {
        this.f1843a = i5;
        this.f1844b = str;
        this.c = obj;
    }

    public static m a(String str) {
        return new m(1, null, str);
    }

    public final String toString() {
        int i5 = this.f1843a;
        String str = this.f1844b;
        switch (i5) {
            case 1:
            case 2:
                return str;
            default:
                return super.toString();
        }
    }
}
