package o3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import u1.i1;
/* loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ r f2323d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ n f2324e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ d0 f2325f;

    public /* synthetic */ f(n nVar, r rVar, n3.g gVar) {
        this.c = 0;
        this.f2324e = nVar;
        this.f2323d = rVar;
        this.f2325f = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u1.t tVar;
        Object obj;
        f1.h e6;
        i1 a6;
        int i5 = this.c;
        d0 d0Var = this.f2325f;
        n nVar = this.f2324e;
        r rVar = this.f2323d;
        switch (i5) {
            case 0:
                HashMap hashMap = g.f2326h;
                try {
                    ((n3.g) d0Var).a(x4.x.M((u1.q) x4.x.a(g.i(rVar).d(nVar.f2347a).c(x4.x.y(nVar.f2349d))), x4.x.x(nVar.f2350e)));
                    return;
                } catch (Exception e7) {
                    t0.a.O(d0Var, e7);
                    return;
                }
            case 1:
                try {
                    u1.o d6 = g.i(rVar).d(nVar.f2347a);
                    Map map = nVar.f2348b;
                    Objects.requireNonNull(map);
                    HashMap hashMap2 = new HashMap();
                    for (Object obj2 : map.keySet()) {
                        if (obj2 instanceof String) {
                            tVar = u1.t.b((String) obj2);
                            obj = map.get(obj2);
                        } else if (obj2 instanceof u1.t) {
                            tVar = (u1.t) obj2;
                            obj = map.get(obj2);
                        } else {
                            throw new IllegalArgumentException("Invalid key type in update data. Supported types are String and FieldPath.");
                        }
                        hashMap2.put(tVar, obj);
                    }
                    u1.t tVar2 = (u1.t) hashMap2.keySet().iterator().next();
                    Object obj3 = hashMap2.get(tVar2);
                    ArrayList arrayList = new ArrayList();
                    for (u1.t tVar3 : hashMap2.keySet()) {
                        if (!tVar3.equals(tVar2)) {
                            arrayList.add(tVar3);
                            arrayList.add(hashMap2.get(tVar3));
                        }
                    }
                    ((n3.g) d0Var).a((Void) x4.x.a(d6.f(tVar2, obj3, arrayList.toArray())));
                    return;
                } catch (Exception e8) {
                    t0.a.O(d0Var, e8);
                    return;
                }
            case 2:
                try {
                    u1.o d7 = g.i(rVar).d(nVar.f2347a);
                    Map map2 = nVar.f2348b;
                    Objects.requireNonNull(map2);
                    Boolean bool = nVar.c.f2360a;
                    if (bool != null && bool.booleanValue()) {
                        a6 = i1.f3043d;
                    } else {
                        List list = nVar.c.f2361b;
                        if (list != null) {
                            a6 = i1.a(x4.x.v(list));
                        } else {
                            e6 = d7.e(map2, i1.c);
                            ((n3.g) d0Var).a((Void) x4.x.a(e6));
                            return;
                        }
                    }
                    e6 = d7.e(map2, a6);
                    ((n3.g) d0Var).a((Void) x4.x.a(e6));
                    return;
                } catch (Exception e9) {
                    t0.a.O(d0Var, e9);
                    return;
                }
            default:
                try {
                    ((n3.g) d0Var).a((Void) x4.x.a(g.i(rVar).d(nVar.f2347a).b()));
                    return;
                } catch (Exception e10) {
                    t0.a.O(d0Var, e10);
                    return;
                }
        }
    }

    public /* synthetic */ f(r rVar, n nVar, n3.g gVar, int i5) {
        this.c = i5;
        this.f2323d = rVar;
        this.f2324e = nVar;
        this.f2325f = gVar;
    }
}
