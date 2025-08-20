package y3;

import m2.d0;
import v3.j1;
import v3.n1;
import x3.f6;
import x3.l6;
/* loaded from: classes.dex */
public final class l extends x3.c {

    /* renamed from: r  reason: collision with root package name */
    public static final e5.e f4324r = new Object();

    /* renamed from: j  reason: collision with root package name */
    public final n1 f4325j;

    /* renamed from: k  reason: collision with root package name */
    public final String f4326k;

    /* renamed from: l  reason: collision with root package name */
    public final f6 f4327l;

    /* renamed from: m  reason: collision with root package name */
    public String f4328m;

    /* renamed from: n  reason: collision with root package name */
    public final k f4329n;

    /* renamed from: o  reason: collision with root package name */
    public final o.a0 f4330o;
    public final v3.c p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f4331q;

    /* JADX WARN: Type inference failed for: r1v0, types: [l1.b, java.lang.Object] */
    public l(n1 n1Var, j1 j1Var, e eVar, o oVar, z zVar, Object obj, int i5, int i6, String str, String str2, f6 f6Var, l6 l6Var, v3.e eVar2, boolean z5) {
        super(new Object(), f6Var, l6Var, j1Var, eVar2, z5 && n1Var.f3239h);
        this.f4330o = new o.a0(21, this);
        this.f4331q = false;
        this.f4327l = f6Var;
        this.f4325j = n1Var;
        this.f4328m = str;
        this.f4326k = str2;
        this.p = oVar.f4353u;
        String str3 = n1Var.f3234b;
        this.f4329n = new k(this, i5, f6Var, obj, eVar, zVar, oVar, i6);
    }

    public static void z(l lVar, int i5) {
        k kVar = lVar.f4329n;
        synchronized (kVar.f3698b) {
            kVar.f3700e += i5;
        }
    }

    @Override // x3.i0
    public final void h(String str) {
        d0.j(str, "authority");
        this.f4328m = str;
    }

    @Override // x3.n
    public final k w() {
        return this.f4329n;
    }
}
