package x4;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public final class e extends b0 implements d, k4.d, j1 {

    /* renamed from: h  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f4178h = AtomicIntegerFieldUpdater.newUpdater(e.class, "_decisionAndIndex");

    /* renamed from: i  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f4179i = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_state");

    /* renamed from: j  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f4180j = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_parentHandle");
    private volatile int _decisionAndIndex;
    private volatile Object _parentHandle;
    private volatile Object _state;

    /* renamed from: f  reason: collision with root package name */
    public final i4.e f4181f;

    /* renamed from: g  reason: collision with root package name */
    public final i4.j f4182g;

    public e(int i5, i4.e eVar) {
        super(i5);
        this.f4181f = eVar;
        this.f4182g = eVar.f();
        this._decisionAndIndex = 536870911;
        this._state = b.f4173a;
    }

    public static void t(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public static Object w(Object obj, int i5, p4.l lVar) {
        return ((obj instanceof m) || !h4.i.p(i5) || lVar == null) ? obj : new l(obj, lVar, (CancellationException) null, 16);
    }

    @Override // x4.j1
    public final void a(c5.x xVar, int i5) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i6;
        do {
            atomicIntegerFieldUpdater = f4178h;
            i6 = atomicIntegerFieldUpdater.get(this);
            if ((i6 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i6, ((i6 >> 29) << 29) + i5));
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4179i;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, xVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            Throwable th = null;
            if (!(obj instanceof c5.x)) {
                boolean z5 = obj instanceof m;
                if (z5) {
                    m mVar = (m) obj;
                    mVar.getClass();
                    if (m.f4200b.compareAndSet(mVar, 0, 1)) {
                        if (obj instanceof g) {
                            if (!z5) {
                                mVar = null;
                            }
                            if (mVar != null) {
                                th = mVar.f4201a;
                            }
                            l(xVar, th);
                            return;
                        }
                        return;
                    }
                    t(xVar, obj);
                    throw null;
                } else if (obj instanceof l) {
                    ((l) obj).getClass();
                    return;
                } else {
                    return;
                }
            }
            t(xVar, obj);
            throw null;
        }
    }

    @Override // x4.b0
    public final void b(Object obj, CancellationException cancellationException) {
        boolean z5;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4179i;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof c1)) {
                if (obj2 instanceof m) {
                    return;
                }
                if (obj2 instanceof l) {
                    l lVar = (l) obj2;
                    if (lVar.f4199d != null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (!z5) {
                        l a6 = l.a(lVar, cancellationException, 15);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, a6)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj2) {
                                break;
                            }
                        }
                        p4.l lVar2 = lVar.f4198b;
                        if (lVar2 != null) {
                            k(lVar2, cancellationException);
                            return;
                        }
                        return;
                    }
                    throw new IllegalStateException("Must be called at most once".toString());
                }
                l lVar3 = new l(obj2, (p4.l) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, lVar3)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                return;
            }
            throw new IllegalStateException("Not completed".toString());
        }
    }

    @Override // x4.b0
    public final i4.e c() {
        return this.f4181f;
    }

    @Override // x4.b0
    public final Throwable d(Object obj) {
        Throwable d6 = super.d(obj);
        if (d6 != null) {
            return d6;
        }
        return null;
    }

    @Override // k4.d
    public final k4.d e() {
        i4.e eVar = this.f4181f;
        if (eVar instanceof k4.d) {
            return (k4.d) eVar;
        }
        return null;
    }

    @Override // i4.e
    public final i4.j f() {
        return this.f4182g;
    }

    @Override // x4.b0
    public final Object g(Object obj) {
        return obj instanceof l ? ((l) obj).f4197a : obj;
    }

    @Override // x4.b0
    public final Object i() {
        return f4179i.get(this);
    }

    @Override // i4.e
    public final void j(Object obj) {
        Throwable a6 = g4.e.a(obj);
        if (a6 != null) {
            obj = new m(a6, false);
        }
        v(obj, this.f4174e, null);
    }

    public final void k(p4.l lVar, Throwable th) {
        try {
            lVar.h(th);
        } catch (Throwable th2) {
            z3.d.v(this.f4182g, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(c5.x xVar, Throwable th) {
        i4.j jVar = this.f4182g;
        int i5 = f4178h.get(this) & 536870911;
        if (i5 != 536870911) {
            try {
                xVar.g(i5, jVar);
                return;
            } catch (Throwable th2) {
                z3.d.v(jVar, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
                return;
            }
        }
        throw new IllegalStateException("The index for Segment.onCancellation(..) is broken".toString());
    }

    public final void m(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4179i;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof c1)) {
                return;
            }
            g gVar = new g(this, th, obj instanceof c5.x);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, gVar)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            if (((c1) obj) instanceof c5.x) {
                l((c5.x) obj, th);
            }
            if (!s()) {
                n();
            }
            o(this.f4174e);
            return;
        }
    }

    public final void n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4180j;
        d0 d0Var = (d0) atomicReferenceFieldUpdater.get(this);
        if (d0Var == null) {
            return;
        }
        d0Var.c();
        atomicReferenceFieldUpdater.set(this, b1.c);
    }

    public final void o(int i5) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i6;
        boolean z5;
        do {
            atomicIntegerFieldUpdater = f4178h;
            i6 = atomicIntegerFieldUpdater.get(this);
            int i7 = i6 >> 29;
            if (i7 != 0) {
                if (i7 == 1) {
                    if (i5 == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    i4.e eVar = this.f4181f;
                    if (!z5 && (eVar instanceof c5.h) && h4.i.p(i5) == h4.i.p(this.f4174e)) {
                        s sVar = ((c5.h) eVar).f537f;
                        i4.j f6 = eVar.f();
                        if (sVar.P()) {
                            sVar.O(f6, this);
                            return;
                        }
                        h0 a6 = g1.a();
                        if (a6.f4189e >= 4294967296L) {
                            h4.g gVar = a6.f4191g;
                            if (gVar == null) {
                                gVar = new h4.g();
                                a6.f4191g = gVar;
                            }
                            gVar.addLast(this);
                            return;
                        }
                        a6.S(true);
                        try {
                            h4.i.v(this, eVar, true);
                            do {
                            } while (a6.T());
                        } finally {
                            try {
                                return;
                            } finally {
                            }
                        }
                        return;
                    }
                    h4.i.v(this, eVar, z5);
                    return;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i6, 1073741824 + (536870911 & i6)));
    }

    public final Object p() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i5;
        boolean s5 = s();
        do {
            atomicIntegerFieldUpdater = f4178h;
            i5 = atomicIntegerFieldUpdater.get(this);
            int i6 = i5 >> 29;
            if (i6 != 0) {
                if (i6 == 2) {
                    if (s5) {
                        u();
                    }
                    Object obj = f4179i.get(this);
                    if (!(obj instanceof m)) {
                        if (h4.i.p(this.f4174e)) {
                            p0 p0Var = (p0) this.f4182g.p(t.f4215d);
                            if (p0Var != null && !p0Var.b()) {
                                CancellationException x5 = ((x0) p0Var).x();
                                b(obj, x5);
                                throw x5;
                            }
                        }
                        return g(obj);
                    }
                    throw ((m) obj).f4201a;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i5, 536870912 + (536870911 & i5)));
        if (((d0) f4180j.get(this)) == null) {
            r();
        }
        if (s5) {
            u();
        }
        return j4.a.c;
    }

    public final void q() {
        d0 r5 = r();
        if (r5 != null && (!(f4179i.get(this) instanceof c1))) {
            r5.c();
            f4180j.set(this, b1.c);
        }
    }

    public final d0 r() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        p0 p0Var = (p0) this.f4182g.p(t.f4215d);
        if (p0Var == null) {
            return null;
        }
        d0 H = z3.d.H(p0Var, true, new h(this), 2);
        do {
            atomicReferenceFieldUpdater = f4180j;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, H)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return H;
    }

    public final boolean s() {
        if (this.f4174e == 2) {
            i4.e eVar = this.f4181f;
            h4.i.e(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (c5.h.f536j.get((c5.h) eVar) != null) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CancellableContinuation(");
        sb.append(x.K(this.f4181f));
        sb.append("){");
        Object obj = f4179i.get(this);
        if (obj instanceof c1) {
            str = "Active";
        } else if (obj instanceof g) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(x.r(this));
        return sb.toString();
    }

    public final void u() {
        c5.h hVar;
        i4.e eVar = this.f4181f;
        Throwable th = null;
        if (eVar instanceof c5.h) {
            hVar = (c5.h) eVar;
        } else {
            hVar = null;
        }
        if (hVar != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c5.h.f536j;
                Object obj = atomicReferenceFieldUpdater.get(hVar);
                g1.d dVar = c5.i.f542b;
                if (obj == dVar) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar, dVar, this)) {
                        if (atomicReferenceFieldUpdater.get(hVar) != dVar) {
                            break;
                        }
                    }
                    break loop0;
                } else if (obj instanceof Throwable) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(hVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                    }
                    th = (Throwable) obj;
                } else {
                    throw new IllegalStateException(("Inconsistent state " + obj).toString());
                }
            }
            if (th != null) {
                n();
                m(th);
            }
        }
    }

    public final void v(Object obj, int i5, p4.l lVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4179i;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof c1) {
                c1 c1Var = (c1) obj2;
                Object w5 = w(obj, i5, lVar);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, w5)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!s()) {
                    n();
                }
                o(i5);
                return;
            }
            if (obj2 instanceof g) {
                g gVar = (g) obj2;
                gVar.getClass();
                if (g.c.compareAndSet(gVar, 0, 1)) {
                    if (lVar != null) {
                        k(lVar, gVar.f4201a);
                        return;
                    }
                    return;
                }
            }
            throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
        }
    }
}
