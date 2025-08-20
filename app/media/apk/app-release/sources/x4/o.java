package x4;
/* loaded from: classes.dex */
public final class o extends q4.h implements p4.p {

    /* renamed from: e  reason: collision with root package name */
    public static final o f4205e = new o(0);

    /* renamed from: f  reason: collision with root package name */
    public static final o f4206f = new o(1);

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f4207d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(int i5) {
        super(2);
        this.f4207d = i5;
    }

    @Override // p4.p
    public final Object g(Object obj, Object obj2) {
        switch (this.f4207d) {
            case 0:
                return ((i4.j) obj).q((i4.h) obj2);
            default:
                i4.h hVar = (i4.h) obj2;
                return Boolean.valueOf(((Boolean) obj).booleanValue());
        }
    }
}
