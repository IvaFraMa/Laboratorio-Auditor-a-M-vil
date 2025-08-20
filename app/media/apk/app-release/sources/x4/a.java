package x4;
/* loaded from: classes.dex */
public abstract class a extends x0 implements i4.e, v {

    /* renamed from: e  reason: collision with root package name */
    public final i4.j f4172e;

    public a(i4.j jVar, boolean z5) {
        super(z5);
        E((p0) jVar.p(t.f4215d));
        this.f4172e = jVar.q(this);
    }

    @Override // x4.x0
    public final void D(g4.h hVar) {
        z3.d.v(this.f4172e, hVar);
    }

    @Override // x4.x0
    public final String G() {
        return super.G();
    }

    @Override // x4.x0
    public final void J(Object obj) {
        boolean z5;
        if (obj instanceof m) {
            m mVar = (m) obj;
            Throwable th = mVar.f4201a;
            mVar.getClass();
            if (m.f4200b.get(mVar) != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            O(th, z5);
            return;
        }
        P(obj);
    }

    public void O(Throwable th, boolean z5) {
    }

    public void P(Object obj) {
    }

    public final void Q(int i5, a aVar, p4.p pVar) {
        if (i5 != 0) {
            int i6 = i5 - 1;
            g4.i iVar = g4.i.f1357a;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 == 3) {
                            try {
                                i4.j jVar = this.f4172e;
                                Object c = c5.b0.c(jVar, null);
                                z3.d.b(2, pVar);
                                Object g5 = pVar.g(aVar, this);
                                c5.b0.a(jVar, c);
                                if (g5 != j4.a.c) {
                                    j(g5);
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                return;
                            }
                        }
                        throw new RuntimeException();
                    }
                    t0.a.D(t0.a.r(aVar, this, pVar)).j(iVar);
                    return;
                }
                return;
            }
            try {
                c5.i.a(t0.a.D(t0.a.r(aVar, this, pVar)), iVar, null);
                return;
            } finally {
                j(t0.a.t(th));
            }
        }
        throw null;
    }

    @Override // x4.x0, x4.p0
    public boolean b() {
        return super.b();
    }

    @Override // i4.e
    public final i4.j f() {
        return this.f4172e;
    }

    @Override // x4.v
    public final i4.j i() {
        return this.f4172e;
    }

    @Override // i4.e
    public final void j(Object obj) {
        Throwable a6 = g4.e.a(obj);
        if (a6 != null) {
            obj = new m(a6, false);
        }
        Object F = F(obj);
        if (F == y0.f4231b) {
            return;
        }
        n(F);
    }

    @Override // x4.x0
    public final String t() {
        return getClass().getSimpleName().concat(" was cancelled");
    }
}
