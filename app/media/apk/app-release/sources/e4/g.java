package e4;

import v3.v0;
/* loaded from: classes.dex */
public final class g implements v0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1126a;

    /* renamed from: b  reason: collision with root package name */
    public final v0 f1127b;
    public final /* synthetic */ c c;

    public /* synthetic */ g(c cVar, v0 v0Var, int i5) {
        this.f1126a = i5;
        this.c = cVar;
        this.f1127b = v0Var;
    }

    @Override // v3.v0
    public final void a(v3.u uVar) {
        int i5 = this.f1126a;
        v0 v0Var = this.f1127b;
        c cVar = this.c;
        switch (i5) {
            case 0:
                v0Var.a(uVar);
                ((h) cVar).f1129e.a(uVar);
                return;
            default:
                t tVar = (t) cVar;
                tVar.f1163g = uVar;
                if (!tVar.f1162f) {
                    v0Var.a(uVar);
                    return;
                }
                return;
        }
    }
}
