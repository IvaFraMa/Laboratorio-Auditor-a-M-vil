package e4;

import v3.j1;
/* loaded from: classes.dex */
public final class r extends v3.j {

    /* renamed from: a  reason: collision with root package name */
    public final l f1157a;

    /* renamed from: b  reason: collision with root package name */
    public final v3.j f1158b;

    public r(l lVar, v3.j jVar) {
        this.f1157a = lVar;
        this.f1158b = jVar;
    }

    @Override // v3.j
    public final v3.l a(v3.k kVar, j1 j1Var) {
        v3.j jVar = this.f1158b;
        return jVar != null ? new p(this, jVar.a(kVar, j1Var)) : new q(this);
    }
}
