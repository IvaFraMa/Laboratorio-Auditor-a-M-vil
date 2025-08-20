package b5;

import g4.i;
import k4.g;
import p4.p;
/* loaded from: classes.dex */
public final class d extends g implements p {

    /* renamed from: g  reason: collision with root package name */
    public int f474g;

    /* renamed from: h  reason: collision with root package name */
    public /* synthetic */ Object f475h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ e f476i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, i4.e eVar2) {
        super(eVar2);
        this.f476i = eVar;
    }

    @Override // k4.a
    public final i4.e b(Object obj, i4.e eVar) {
        d dVar = new d(this.f476i, eVar);
        dVar.f475h = obj;
        return dVar;
    }

    @Override // p4.p
    public final Object g(Object obj, Object obj2) {
        return ((d) b((z4.p) obj, (i4.e) obj2)).i(i.f1357a);
    }

    @Override // k4.a
    public final Object i(Object obj) {
        j4.a aVar = j4.a.c;
        int i5 = this.f474g;
        if (i5 == 0) {
            t0.a.S(obj);
            this.f474g = 1;
            if (this.f476i.b((z4.p) this.f475h, this) == aVar) {
                return aVar;
            }
        } else if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            t0.a.S(obj);
        }
        return i.f1357a;
    }
}
