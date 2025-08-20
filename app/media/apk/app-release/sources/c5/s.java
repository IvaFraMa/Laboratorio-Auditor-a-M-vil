package c5;
/* loaded from: classes.dex */
public final class s extends q4.h implements p4.l {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ p4.l f560d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f561e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ i4.j f562f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(p4.l lVar, Object obj, i4.j jVar) {
        super(1);
        this.f560d = lVar;
        this.f561e = obj;
        this.f562f = jVar;
    }

    @Override // p4.l
    public final Object h(Object obj) {
        Throwable th = (Throwable) obj;
        z3.d.d(this.f560d, this.f561e, this.f562f);
        return g4.i.f1357a;
    }
}
