package e4;

import java.util.IdentityHashMap;
import java.util.Map;
import m2.d0;
import v3.v0;
import v3.w0;
/* loaded from: classes.dex */
public final class h extends c {

    /* renamed from: d  reason: collision with root package name */
    public final v3.f f1128d;

    /* renamed from: e  reason: collision with root package name */
    public final v0 f1129e;

    public h(v3.f fVar, v0 v0Var) {
        d0.j(fVar, "delegate");
        this.f1128d = fVar;
        d0.j(v0Var, "healthListener");
        this.f1129e = v0Var;
    }

    @Override // v3.f
    public final v3.c d() {
        v3.c d6 = this.f1128d.d();
        d6.getClass();
        v3.b bVar = w0.f3301d;
        Boolean bool = Boolean.TRUE;
        IdentityHashMap identityHashMap = new IdentityHashMap(1);
        identityHashMap.put(bVar, bool);
        for (Map.Entry entry : d6.f3156a.entrySet()) {
            if (!identityHashMap.containsKey(entry.getKey())) {
                identityHashMap.put((v3.b) entry.getKey(), entry.getValue());
            }
        }
        return new v3.c(identityHashMap);
    }

    @Override // v3.f
    public final void r(v0 v0Var) {
        this.f1128d.r(new g(this, v0Var, 0));
    }

    @Override // e4.c
    public final v3.f t() {
        return this.f1128d;
    }
}
