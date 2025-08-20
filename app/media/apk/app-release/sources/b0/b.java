package b0;

import a5.c;
import g4.i;
import i4.e;
import k4.g;
import p4.p;
import x4.v;
/* loaded from: classes.dex */
public final class b extends g implements p {

    /* renamed from: g  reason: collision with root package name */
    public int f307g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ c f308h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ n.a f309i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, n.a aVar, e eVar) {
        super(eVar);
        this.f308h = cVar;
        this.f309i = aVar;
    }

    @Override // k4.a
    public final e b(Object obj, e eVar) {
        return new b(this.f308h, this.f309i, eVar);
    }

    @Override // p4.p
    public final Object g(Object obj, Object obj2) {
        return ((b) b((v) obj, (e) obj2)).i(i.f1357a);
    }

    @Override // k4.a
    public final Object i(Object obj) {
        j4.a aVar = j4.a.c;
        int i5 = this.f307g;
        if (i5 == 0) {
            t0.a.S(obj);
            a aVar2 = new a(this.f309i);
            this.f307g = 1;
            if (this.f308h.a(aVar2, this) == aVar) {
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
