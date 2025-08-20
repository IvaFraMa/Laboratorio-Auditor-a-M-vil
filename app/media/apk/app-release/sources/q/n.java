package q;

import androidx.lifecycle.g0;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f2478a;

    public n(r rVar) {
        this.f2478a = rVar;
    }

    public final void a() {
        v.d dVar;
        Object obj;
        r rVar = this.f2478a;
        rVar.f2492h.a();
        androidx.lifecycle.l lVar = rVar.f2491g.c;
        if (lVar != androidx.lifecycle.l.f275d && lVar != androidx.lifecycle.l.f276e) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        v.e eVar = rVar.f2492h.f3115b;
        eVar.getClass();
        Iterator it = eVar.f3111a.iterator();
        while (true) {
            e.e eVar2 = (e.e) it;
            if (eVar2.hasNext()) {
                Map.Entry entry = (Map.Entry) eVar2.next();
                h4.i.f(entry, "components");
                dVar = (v.d) entry.getValue();
                if (h4.i.b((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    break;
                }
            } else {
                dVar = null;
                break;
            }
        }
        if (dVar == null) {
            g0 g0Var = new g0(rVar.f2492h.f3115b, rVar);
            e.g gVar = rVar.f2492h.f3115b.f3111a;
            e.c f6 = gVar.f("androidx.lifecycle.internal.SavedStateHandlesProvider");
            if (f6 != null) {
                obj = f6.f1041d;
            } else {
                e.c cVar = new e.c("androidx.lifecycle.internal.SavedStateHandlesProvider", g0Var);
                gVar.f1049f++;
                e.c cVar2 = gVar.f1047d;
                if (cVar2 == null) {
                    gVar.c = cVar;
                } else {
                    cVar2.f1042e = cVar;
                    cVar.f1043f = cVar2;
                }
                gVar.f1047d = cVar;
                obj = null;
            }
            if (((v.d) obj) == null) {
                rVar.f2491g.a(new p(g0Var));
            } else {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
            }
        }
        rVar.getClass();
        rVar.f2492h.b(null);
    }
}
