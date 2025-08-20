package i4;

import p4.p;
/* loaded from: classes.dex */
public final class c extends q4.h implements p {

    /* renamed from: e  reason: collision with root package name */
    public static final c f1532e = new c(0);

    /* renamed from: f  reason: collision with root package name */
    public static final c f1533f = new c(1);

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f1534d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i5) {
        super(2);
        this.f1534d = i5;
    }

    @Override // p4.p
    public final Object g(Object obj, Object obj2) {
        d dVar;
        switch (this.f1534d) {
            case 0:
                String str = (String) obj;
                h hVar = (h) obj2;
                h4.i.g(str, "acc");
                h4.i.g(hVar, "element");
                if (str.length() == 0) {
                    return hVar.toString();
                }
                return str + ", " + hVar;
            default:
                j jVar = (j) obj;
                h hVar2 = (h) obj2;
                h4.i.g(jVar, "acc");
                h4.i.g(hVar2, "element");
                j d6 = jVar.d(hVar2.getKey());
                k kVar = k.c;
                if (d6 != kVar) {
                    f fVar = f.c;
                    g gVar = (g) d6.p(fVar);
                    if (gVar == null) {
                        dVar = new d(hVar2, d6);
                    } else {
                        j d7 = d6.d(fVar);
                        if (d7 == kVar) {
                            return new d(gVar, hVar2);
                        }
                        dVar = new d(gVar, new d(hVar2, d7));
                    }
                    return dVar;
                }
                return hVar2;
        }
    }
}
