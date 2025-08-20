package x3;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class r5 extends v3.g0 {

    /* renamed from: a  reason: collision with root package name */
    public final v3.g0 f3995a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ s5 f3996b;

    public r5(s5 s5Var, v3.g0 g0Var) {
        this.f3996b = s5Var;
        this.f3995a = g0Var;
    }

    @Override // v3.g0
    public final void p(v3.y1 y1Var) {
        this.f3995a.p(y1Var);
        this.f3996b.f4026f.execute(new b.a(21, this));
    }

    @Override // v3.g0
    public final void q(v3.p1 p1Var) {
        v3.b bVar = s5.f4024g;
        v3.c cVar = p1Var.f3250b;
        if (cVar.f3156a.get(bVar) == null) {
            Collections.emptyList();
            v3.c cVar2 = v3.c.f3155b;
            cVar.getClass();
            q5 q5Var = new q5(this.f3996b);
            IdentityHashMap identityHashMap = new IdentityHashMap(1);
            identityHashMap.put(bVar, q5Var);
            for (Map.Entry entry : cVar.f3156a.entrySet()) {
                if (!identityHashMap.containsKey(entry.getKey())) {
                    identityHashMap.put((v3.b) entry.getKey(), entry.getValue());
                }
            }
            this.f3995a.q(new v3.p1(p1Var.f3249a, new v3.c(identityHashMap), p1Var.c));
            return;
        }
        throw new IllegalStateException("RetryingNameResolver can only be used once to wrap a NameResolver");
    }
}
