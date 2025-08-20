package x4;
/* loaded from: classes.dex */
public final class q extends q4.h implements p4.l {

    /* renamed from: e  reason: collision with root package name */
    public static final q f4210e = new q(0);

    /* renamed from: f  reason: collision with root package name */
    public static final q f4211f = new q(1);

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f4212d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(int i5) {
        super(1);
        this.f4212d = i5;
    }

    @Override // p4.l
    public final Object h(Object obj) {
        switch (this.f4212d) {
            case 0:
                i4.h hVar = (i4.h) obj;
                if (!(hVar instanceof s)) {
                    return null;
                }
                return (s) hVar;
            default:
                i4.h hVar2 = (i4.h) obj;
                if (!(hVar2 instanceof j0)) {
                    return null;
                }
                return (j0) hVar2;
        }
    }
}
