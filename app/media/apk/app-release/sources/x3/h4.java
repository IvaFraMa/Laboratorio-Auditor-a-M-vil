package x3;

import java.util.logging.Level;
/* loaded from: classes.dex */
public final class h4 implements v3.v0 {

    /* renamed from: a  reason: collision with root package name */
    public v3.u f3773a = v3.u.a(v3.t.f3272f);

    /* renamed from: b  reason: collision with root package name */
    public j4 f3774b;
    public final /* synthetic */ k4 c;

    public h4(k4 k4Var) {
        this.c = k4Var;
    }

    @Override // v3.v0
    public final void a(v3.u uVar) {
        k4.f3818o.log(Level.FINE, "Received health status {0} for subchannel {1}", new Object[]{uVar, this.f3774b.f3803a});
        this.f3773a = uVar;
        k4 k4Var = this.c;
        if (k4Var.f3821h.c() && ((j4) k4Var.f3820g.get(k4Var.f3821h.a())).c == this) {
            k4Var.j(this.f3774b);
        }
    }
}
