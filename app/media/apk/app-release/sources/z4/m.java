package z4;

import x4.j1;
/* loaded from: classes.dex */
public final class m extends c {

    /* renamed from: n  reason: collision with root package name */
    public final int f4691n;

    public m(int i5, int i6, p4.l lVar) {
        super(i5, lVar);
        this.f4691n = i6;
        if (i6 == 1) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + q4.n.a(c.class).b() + " instead").toString());
        } else if (i5 >= 1) {
        } else {
            throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i5 + " was specified").toString());
        }
    }

    public final Object A(Object obj, boolean z5) {
        k kVar;
        j1 j1Var;
        p4.l lVar;
        g4.h e6;
        g4.i iVar = g4.i.f1357a;
        if (this.f4691n == 3) {
            Object h5 = super.h(obj);
            if (!(!(h5 instanceof i)) && !(h5 instanceof h)) {
                if (z5 && (lVar = this.f4665d) != null && (e6 = z3.d.e(lVar, obj, null)) != null) {
                    throw e6;
                }
                return iVar;
            }
            return h5;
        }
        g1.d dVar = e.f4669d;
        k kVar2 = (k) c.f4660i.get(this);
        while (true) {
            long andIncrement = c.f4656e.getAndIncrement(this);
            long j5 = andIncrement & 1152921504606846975L;
            boolean r5 = r(andIncrement, false);
            int i5 = e.f4668b;
            long j6 = i5;
            long j7 = j5 / j6;
            int i6 = (int) (j5 % j6);
            if (kVar2.c != j7) {
                k b6 = c.b(this, j7, kVar2);
                if (b6 == null) {
                    if (r5) {
                        return new h(o());
                    }
                } else {
                    kVar = b6;
                }
            } else {
                kVar = kVar2;
            }
            int d6 = c.d(this, kVar, i6, obj, j5, dVar, r5);
            if (d6 != 0) {
                if (d6 != 1) {
                    if (d6 != 2) {
                        if (d6 != 3) {
                            if (d6 != 4) {
                                if (d6 == 5) {
                                    kVar.a();
                                }
                                kVar2 = kVar;
                            } else {
                                if (j5 < c.f4657f.get(this)) {
                                    kVar.a();
                                }
                                return new h(o());
                            }
                        } else {
                            throw new IllegalStateException("unexpected".toString());
                        }
                    } else if (r5) {
                        kVar.h();
                        return new h(o());
                    } else {
                        if (dVar instanceof j1) {
                            j1Var = (j1) dVar;
                        } else {
                            j1Var = null;
                        }
                        if (j1Var != null) {
                            j1Var.a(kVar, i6 + i5);
                        }
                        j((kVar.c * j6) + i6);
                        return iVar;
                    }
                } else {
                    return iVar;
                }
            } else {
                kVar.a();
                return iVar;
            }
        }
    }

    @Override // z4.c, z4.r
    public final Object h(Object obj) {
        return A(obj, false);
    }

    @Override // z4.c
    public final boolean s() {
        return this.f4691n == 2;
    }
}
