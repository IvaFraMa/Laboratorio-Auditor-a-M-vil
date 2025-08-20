package d0;

import android.app.Activity;
/* loaded from: classes.dex */
public final class n extends k4.g implements p4.p {

    /* renamed from: g  reason: collision with root package name */
    public int f853g;

    /* renamed from: h  reason: collision with root package name */
    public /* synthetic */ Object f854h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ c0.a f855i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ Activity f856j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(c0.a aVar, Activity activity, i4.e eVar) {
        super(eVar);
        this.f855i = aVar;
        this.f856j = activity;
    }

    @Override // k4.a
    public final i4.e b(Object obj, i4.e eVar) {
        n nVar = new n(this.f855i, this.f856j, eVar);
        nVar.f854h = obj;
        return nVar;
    }

    @Override // p4.p
    public final Object g(Object obj, Object obj2) {
        return ((n) b((z4.p) obj, (i4.e) obj2)).i(g4.i.f1357a);
    }

    @Override // k4.a
    public final Object i(Object obj) {
        j4.a aVar = j4.a.c;
        int i5 = this.f853g;
        if (i5 != 0) {
            if (i5 == 1) {
                t0.a.S(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            t0.a.S(obj);
            z4.p pVar = (z4.p) this.f854h;
            m mVar = new m(0, pVar);
            c0.a aVar2 = this.f855i;
            ((e0.a) aVar2.f481d).b(this.f856j, new d.a(6), mVar);
            q.f fVar = new q.f(aVar2, 1, mVar);
            this.f853g = 1;
            if (z3.d.a(pVar, fVar, this) == aVar) {
                return aVar;
            }
        }
        return g4.i.f1357a;
    }
}
