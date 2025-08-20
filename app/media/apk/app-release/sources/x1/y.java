package x1;

import java.util.Map;
/* loaded from: classes.dex */
public final /* synthetic */ class y implements f1.f, f1.e, f1.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f1.i f3560a;

    @Override // f1.a
    public final Object e(f1.h hVar) {
        boolean m5 = hVar.m();
        f1.i iVar = this.f3560a;
        if (m5) {
            iVar.b(hVar.j());
            return null;
        }
        iVar.a(hVar.i());
        return null;
    }

    @Override // f1.e
    public final void l(Exception exc) {
        this.f3560a.a(exc);
    }

    @Override // f1.f
    public final void m(Object obj) {
        this.f3560a.b((Map) obj);
    }
}
