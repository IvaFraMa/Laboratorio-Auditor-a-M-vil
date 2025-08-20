package c5;
/* loaded from: classes.dex */
public final class a0 extends q4.h implements p4.p {

    /* renamed from: e  reason: collision with root package name */
    public static final a0 f520e = new a0(0);

    /* renamed from: f  reason: collision with root package name */
    public static final a0 f521f = new a0(1);

    /* renamed from: g  reason: collision with root package name */
    public static final a0 f522g = new a0(2);

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f523d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a0(int i5) {
        super(2);
        this.f523d = i5;
    }

    @Override // p4.p
    public final Object g(Object obj, Object obj2) {
        switch (this.f523d) {
            case 0:
                i4.h hVar = (i4.h) obj2;
                return obj;
            case 1:
                a2.l.u(obj);
                i4.h hVar2 = (i4.h) obj2;
                return null;
            default:
                i4.h hVar3 = (i4.h) obj2;
                return (d0) obj;
        }
    }
}
