package e4;

import v3.u0;
import v3.y0;
import x3.i4;
import x3.p4;
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final Object f1132a;
    public final f c;

    /* renamed from: d  reason: collision with root package name */
    public final y0 f1134d;

    /* renamed from: e  reason: collision with root package name */
    public v3.t f1135e;

    /* renamed from: f  reason: collision with root package name */
    public u0 f1136f;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ z f1138h;

    /* renamed from: g  reason: collision with root package name */
    public boolean f1137g = false;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1133b = null;

    public j(z zVar, k kVar, p4 p4Var, i4 i4Var) {
        this.f1138h = zVar;
        this.f1132a = kVar;
        this.f1134d = p4Var;
        this.f1136f = i4Var;
        f fVar = new f(new i(this, 0));
        this.c = fVar;
        this.f1135e = v3.t.c;
        fVar.i(p4Var);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address = ");
        sb.append(this.f1132a);
        sb.append(", state = ");
        sb.append(this.f1135e);
        sb.append(", picker type: ");
        sb.append(this.f1136f.getClass());
        sb.append(", lb: ");
        sb.append(this.c.g().getClass());
        sb.append(this.f1137g ? ", deactivated" : "");
        return sb.toString();
    }
}
