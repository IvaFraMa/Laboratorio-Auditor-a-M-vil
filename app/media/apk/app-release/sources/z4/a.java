package z4;

import c5.x;
import c5.y;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import x4.j1;
/* loaded from: classes.dex */
public final class a implements j1 {
    public Object c = e.p;

    /* renamed from: d  reason: collision with root package name */
    public x4.e f4654d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ c f4655e;

    public a(c cVar) {
        this.f4655e = cVar;
    }

    @Override // x4.j1
    public final void a(x xVar, int i5) {
        x4.e eVar = this.f4654d;
        if (eVar != null) {
            eVar.a(xVar, i5);
        }
    }

    public final Object b(a5.e eVar) {
        k kVar;
        x4.e eVar2;
        Boolean bool;
        int i5;
        Object t5;
        k kVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f4661j;
        c cVar = this.f4655e;
        k kVar3 = (k) atomicReferenceFieldUpdater.get(cVar);
        while (true) {
            cVar.getClass();
            if (cVar.r(c.f4656e.get(cVar), true)) {
                this.c = e.f4677l;
                Throwable n5 = cVar.n();
                if (n5 == null) {
                    return Boolean.FALSE;
                }
                int i6 = y.f566a;
                throw n5;
            }
            long andIncrement = c.f4657f.getAndIncrement(cVar);
            long j5 = e.f4668b;
            long j6 = andIncrement / j5;
            int i7 = (int) (andIncrement % j5);
            if (kVar3.c != j6) {
                k m5 = cVar.m(j6, kVar3);
                if (m5 == null) {
                    continue;
                } else {
                    kVar = m5;
                }
            } else {
                kVar = kVar3;
            }
            Object y5 = cVar.y(kVar, i7, andIncrement, null);
            g1.d dVar = e.f4678m;
            if (y5 != dVar) {
                g1.d dVar2 = e.f4680o;
                if (y5 == dVar2) {
                    if (andIncrement < cVar.p()) {
                        kVar.a();
                    }
                    kVar3 = kVar;
                } else if (y5 == e.f4679n) {
                    c cVar2 = this.f4655e;
                    x4.e u5 = z3.d.u(t0.a.D(eVar));
                    try {
                        this.f4654d = u5;
                        eVar2 = u5;
                    } catch (Throwable th) {
                        th = th;
                        eVar2 = u5;
                    }
                    try {
                        Object y6 = cVar2.y(kVar, i7, andIncrement, this);
                        if (y6 == dVar) {
                            a(kVar, i7);
                        } else {
                            c5.s sVar = null;
                            i4.j jVar = eVar2.f4182g;
                            p4.l lVar = cVar2.f4665d;
                            if (y6 == dVar2) {
                                if (andIncrement < cVar2.p()) {
                                    kVar.a();
                                }
                                k kVar4 = (k) c.f4661j.get(cVar2);
                                while (true) {
                                    if (cVar2.r(c.f4656e.get(cVar2), true)) {
                                        x4.e eVar3 = this.f4654d;
                                        h4.i.d(eVar3);
                                        this.f4654d = null;
                                        this.c = e.f4677l;
                                        Throwable n6 = cVar.n();
                                        if (n6 == null) {
                                            t5 = Boolean.FALSE;
                                        } else {
                                            t5 = t0.a.t(n6);
                                        }
                                        eVar3.j(t5);
                                    } else {
                                        long andIncrement2 = c.f4657f.getAndIncrement(cVar2);
                                        long j7 = e.f4668b;
                                        long j8 = andIncrement2 / j7;
                                        int i8 = (int) (andIncrement2 % j7);
                                        if (kVar4.c != j8) {
                                            k m6 = cVar2.m(j8, kVar4);
                                            if (m6 != null) {
                                                kVar2 = m6;
                                            }
                                        } else {
                                            kVar2 = kVar4;
                                        }
                                        p4.l lVar2 = lVar;
                                        Object y7 = cVar2.y(kVar2, i8, andIncrement2, this);
                                        if (y7 == e.f4678m) {
                                            a(kVar2, i8);
                                            break;
                                        } else if (y7 == e.f4680o) {
                                            if (andIncrement2 < cVar2.p()) {
                                                kVar2.a();
                                            }
                                            lVar = lVar2;
                                            kVar4 = kVar2;
                                        } else if (y7 != e.f4679n) {
                                            kVar2.a();
                                            this.c = y7;
                                            this.f4654d = null;
                                            bool = Boolean.TRUE;
                                            if (lVar2 != null) {
                                                sVar = new c5.s(lVar2, y7, jVar);
                                            }
                                            i5 = eVar2.f4174e;
                                        } else {
                                            throw new IllegalStateException("unexpected".toString());
                                        }
                                    }
                                }
                            } else {
                                kVar.a();
                                this.c = y6;
                                this.f4654d = null;
                                bool = Boolean.TRUE;
                                if (lVar != null) {
                                    sVar = new c5.s(lVar, y6, jVar);
                                }
                                i5 = eVar2.f4174e;
                            }
                            eVar2.v(bool, i5, sVar);
                        }
                        Object p = eVar2.p();
                        j4.a aVar = j4.a.c;
                        return p;
                    } catch (Throwable th2) {
                        th = th2;
                        eVar2.u();
                        throw th;
                    }
                } else {
                    kVar.a();
                    this.c = y5;
                    return Boolean.TRUE;
                }
            } else {
                throw new IllegalStateException("unreachable".toString());
            }
        }
    }
}
