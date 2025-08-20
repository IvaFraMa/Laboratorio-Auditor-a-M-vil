package x3;
/* loaded from: classes.dex */
public final class j4 {

    /* renamed from: a  reason: collision with root package name */
    public final v3.f f3803a;

    /* renamed from: b  reason: collision with root package name */
    public v3.t f3804b;
    public final h4 c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3805d;

    public j4(v3.f fVar, h4 h4Var) {
        v3.t tVar = v3.t.f3272f;
        this.f3805d = false;
        this.f3803a = fVar;
        this.f3804b = tVar;
        this.c = h4Var;
    }

    public static void a(j4 j4Var, v3.t tVar) {
        boolean z5;
        j4Var.f3804b = tVar;
        if (tVar != v3.t.f3270d && tVar != v3.t.f3271e) {
            if (tVar == v3.t.f3272f) {
                z5 = false;
            } else {
                return;
            }
        } else {
            z5 = true;
        }
        j4Var.f3805d = z5;
    }
}
