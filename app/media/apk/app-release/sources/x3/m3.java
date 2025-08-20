package x3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class m3 extends v3.f {

    /* renamed from: d  reason: collision with root package name */
    public final v3.r0 f3869d;

    /* renamed from: e  reason: collision with root package name */
    public final v3.n0 f3870e;

    /* renamed from: f  reason: collision with root package name */
    public final a0 f3871f;

    /* renamed from: g  reason: collision with root package name */
    public final c0 f3872g;

    /* renamed from: h  reason: collision with root package name */
    public List f3873h;

    /* renamed from: i  reason: collision with root package name */
    public l2 f3874i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f3875j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f3876k;

    /* renamed from: l  reason: collision with root package name */
    public s3.h1 f3877l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ n3 f3878m;

    public m3(n3 n3Var, v3.r0 r0Var) {
        this.f3878m = n3Var;
        this.f3873h = r0Var.f3258b;
        Logger logger = n3.f3887d0;
        n3Var.getClass();
        this.f3869d = r0Var;
        v3.n0 n0Var = new v3.n0("Subchannel", n3Var.f3914t.i(), v3.n0.f3230d.incrementAndGet());
        this.f3870e = n0Var;
        j6 j6Var = n3Var.f3907l;
        long a6 = ((r4) j6Var).a();
        c0 c0Var = new c0(n0Var, a6, "Subchannel for " + r0Var.f3258b);
        this.f3872g = c0Var;
        this.f3871f = new a0(c0Var, j6Var);
    }

    @Override // v3.f
    public final List c() {
        this.f3878m.f3908m.d();
        m2.d0.n("not started", this.f3875j);
        return this.f3873h;
    }

    @Override // v3.f
    public final v3.c d() {
        return this.f3869d.c;
    }

    @Override // v3.f
    public final v3.f e() {
        return this.f3871f;
    }

    @Override // v3.f
    public final Object f() {
        m2.d0.n("Subchannel is not started", this.f3875j);
        return this.f3874i;
    }

    @Override // v3.f
    public final void o() {
        this.f3878m.f3908m.d();
        m2.d0.n("not started", this.f3875j);
        l2 l2Var = this.f3874i;
        if (l2Var.f3855w == null) {
            l2Var.f3845l.execute(new b2(l2Var, 1));
        }
    }

    @Override // v3.f
    public final void p() {
        s3.h1 h1Var;
        n3 n3Var = this.f3878m;
        n3Var.f3908m.d();
        if (this.f3874i == null) {
            this.f3876k = true;
            return;
        }
        if (this.f3876k) {
            if (n3Var.I && (h1Var = this.f3877l) != null) {
                h1Var.a();
                this.f3877l = null;
            } else {
                return;
            }
        } else {
            this.f3876k = true;
        }
        if (!n3Var.I) {
            this.f3877l = n3Var.f3908m.c(new t2(new v0(7, this)), 5L, TimeUnit.SECONDS, n3Var.f3901f.c.m());
            return;
        }
        l2 l2Var = this.f3874i;
        v3.y1 y1Var = n3.f3890g0;
        l2Var.getClass();
        l2Var.f3845l.execute(new c2(l2Var, y1Var, 0));
    }

    @Override // v3.f
    public final void r(v3.v0 v0Var) {
        n3 n3Var = this.f3878m;
        n3Var.f3908m.d();
        m2.d0.n("already started", !this.f3875j);
        m2.d0.n("already shutdown", !this.f3876k);
        m2.d0.n("Channel is being terminated", !n3Var.I);
        this.f3875j = true;
        List list = this.f3869d.f3258b;
        String i5 = n3Var.f3914t.i();
        v3.x0 x0Var = n3Var.f3913s;
        y yVar = n3Var.f3901f;
        l2 l2Var = new l2(list, i5, x0Var, yVar, yVar.c.m(), n3Var.p, n3Var.f3908m, new x2(this, v0Var), n3Var.P, new z((j6) n3Var.L.f4110a), this.f3872g, this.f3870e, this.f3871f, n3Var.f3915u);
        v3.i0 i0Var = v3.i0.c;
        Long valueOf = Long.valueOf(((r4) n3Var.f3907l).a());
        m2.d0.j(valueOf, "timestampNanos");
        n3Var.N.b(new v3.j0("Child Subchannel started", i0Var, valueOf.longValue(), null, l2Var));
        this.f3874i = l2Var;
        v3.m0 m0Var = (v3.m0) n3Var.P.f3219b.put(Long.valueOf(l2Var.b().c), l2Var);
        n3Var.A.add(l2Var);
    }

    @Override // v3.f
    public final void s(List list) {
        this.f3878m.f3908m.d();
        this.f3873h = list;
        l2 l2Var = this.f3874i;
        l2Var.getClass();
        for (Object obj : list) {
            m2.d0.j(obj, "newAddressGroups contains null entry");
        }
        m2.d0.d("newAddressGroups is empty", !list.isEmpty());
        l2Var.f3845l.execute(new y1(l2Var, 18, Collections.unmodifiableList(new ArrayList(list))));
    }

    public final String toString() {
        return this.f3870e.toString();
    }
}
