package e4;

import m2.d0;
import v3.g0;
import v3.u0;
import v3.w0;
import v3.y0;
/* loaded from: classes.dex */
public final class f extends a {

    /* renamed from: o  reason: collision with root package name */
    public static final x3.r f1116o = new x3.r(2);

    /* renamed from: f  reason: collision with root package name */
    public final d f1117f;

    /* renamed from: g  reason: collision with root package name */
    public final g0 f1118g;

    /* renamed from: h  reason: collision with root package name */
    public d0 f1119h;

    /* renamed from: i  reason: collision with root package name */
    public w0 f1120i;

    /* renamed from: j  reason: collision with root package name */
    public d0 f1121j;

    /* renamed from: k  reason: collision with root package name */
    public w0 f1122k;

    /* renamed from: l  reason: collision with root package name */
    public v3.t f1123l;

    /* renamed from: m  reason: collision with root package name */
    public u0 f1124m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f1125n;

    public f(b bVar) {
        d dVar = new d(this);
        this.f1117f = dVar;
        this.f1120i = dVar;
        this.f1122k = dVar;
        this.f1118g = bVar;
    }

    @Override // v3.w0
    public final void f() {
        this.f1122k.f();
        this.f1120i.f();
    }

    @Override // e4.a
    public final w0 g() {
        w0 w0Var = this.f1122k;
        return w0Var == this.f1117f ? this.f1120i : w0Var;
    }

    public final void h() {
        this.f1118g.s(this.f1123l, this.f1124m);
        this.f1120i.f();
        this.f1120i = this.f1122k;
        this.f1119h = this.f1121j;
        this.f1122k = this.f1117f;
        this.f1121j = null;
    }

    public final void i(y0 y0Var) {
        d0.j(y0Var, "newBalancerFactory");
        if (y0Var.equals(this.f1121j)) {
            return;
        }
        this.f1122k.f();
        this.f1122k = this.f1117f;
        this.f1121j = null;
        this.f1123l = v3.t.c;
        this.f1124m = f1116o;
        if (y0Var.equals(this.f1119h)) {
            return;
        }
        e eVar = new e(this);
        w0 v5 = y0Var.v(eVar);
        eVar.f1115b = v5;
        this.f1122k = v5;
        this.f1121j = y0Var;
        if (this.f1125n) {
            return;
        }
        h();
    }
}
