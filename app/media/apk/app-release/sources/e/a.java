package e;

import java.util.HashMap;
/* loaded from: classes.dex */
public final class a extends g {

    /* renamed from: g  reason: collision with root package name */
    public final HashMap f1039g = new HashMap();

    @Override // e.g
    public final c f(Object obj) {
        return (c) this.f1039g.get(obj);
    }

    @Override // e.g
    public final Object g(Object obj) {
        Object g5 = super.g(obj);
        this.f1039g.remove(obj);
        return g5;
    }

    public final Object h(Object obj, Object obj2) {
        c f6 = f(obj);
        if (f6 != null) {
            return f6.f1041d;
        }
        HashMap hashMap = this.f1039g;
        c cVar = new c(obj, obj2);
        this.f1049f++;
        c cVar2 = this.f1047d;
        if (cVar2 == null) {
            this.c = cVar;
        } else {
            cVar2.f1042e = cVar;
            cVar.f1043f = cVar2;
        }
        this.f1047d = cVar;
        hashMap.put(obj, cVar);
        return null;
    }
}
