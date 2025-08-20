package x4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public class x0 implements p0, k, d1 {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(x0.class, Object.class, "_state");

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f4227d = AtomicReferenceFieldUpdater.newUpdater(x0.class, Object.class, "_parentHandle");
    private volatile Object _parentHandle;
    private volatile Object _state;

    public x0(boolean z5) {
        e0 e0Var;
        if (z5) {
            e0Var = y0.f4235g;
        } else {
            e0Var = y0.f4234f;
        }
        this._state = e0Var;
    }

    public static j H(c5.m mVar) {
        while (mVar.m()) {
            c5.m i5 = mVar.i();
            if (i5 == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c5.m.f549d;
                Object obj = atomicReferenceFieldUpdater.get(mVar);
                while (true) {
                    mVar = (c5.m) obj;
                    if (!mVar.m()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(mVar);
                }
            } else {
                mVar = i5;
            }
        }
        while (true) {
            mVar = mVar.l();
            if (!mVar.m()) {
                if (mVar instanceof j) {
                    return (j) mVar;
                }
                if (mVar instanceof a1) {
                    return null;
                }
            }
        }
    }

    public static String M(Object obj) {
        if (!(obj instanceof v0)) {
            return obj instanceof m0 ? ((m0) obj).b() ? "Active" : "New" : obj instanceof m ? "Cancelled" : "Completed";
        }
        v0 v0Var = (v0) obj;
        return v0Var.d() ? "Cancelling" : v0Var.e() ? "Completing" : "Active";
    }

    public final Object A() {
        while (true) {
            Object obj = c.get(this);
            if (!(obj instanceof c5.t)) {
                return obj;
            }
            ((c5.t) obj).a(this);
        }
    }

    @Override // i4.j
    public final Object B(Object obj, p4.p pVar) {
        return z3.d.r(this, obj, pVar);
    }

    public boolean C(Throwable th) {
        return false;
    }

    public void D(g4.h hVar) {
        throw hVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0052 A[EDGE_INSN: B:35:0x0052->B:31:0x0052 ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E(x4.p0 r9) {
        /*
            r8 = this;
            x4.b1 r0 = x4.b1.c
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = x4.x0.f4227d
            if (r9 != 0) goto La
            r1.set(r8, r0)
            return
        La:
            x4.x0 r9 = (x4.x0) r9
        Lc:
            java.lang.Object r2 = r9.A()
            boolean r3 = r2 instanceof x4.e0
            r4 = 1
            r5 = 0
            r6 = -1
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = x4.x0.c
            if (r3 == 0) goto L36
            r3 = r2
            x4.e0 r3 = (x4.e0) r3
            boolean r3 = r3.c
            if (r3 == 0) goto L21
            goto L4d
        L21:
            x4.e0 r3 = x4.y0.f4235g
        L23:
            boolean r5 = r7.compareAndSet(r9, r2, r3)
            if (r5 == 0) goto L2e
        L29:
            r9.K()
            r5 = 1
            goto L4d
        L2e:
            java.lang.Object r5 = r7.get(r9)
            if (r5 == r2) goto L23
        L34:
            r5 = -1
            goto L4d
        L36:
            boolean r3 = r2 instanceof x4.l0
            if (r3 == 0) goto L4d
            r3 = r2
            x4.l0 r3 = (x4.l0) r3
            x4.a1 r3 = r3.c
        L3f:
            boolean r5 = r7.compareAndSet(r9, r2, r3)
            if (r5 == 0) goto L46
            goto L29
        L46:
            java.lang.Object r5 = r7.get(r9)
            if (r5 == r2) goto L3f
            goto L34
        L4d:
            if (r5 == 0) goto L52
            if (r5 == r4) goto L52
            goto Lc
        L52:
            x4.j r2 = new x4.j
            r2.<init>(r8)
            r3 = 2
            x4.d0 r9 = z3.d.H(r9, r4, r2, r3)
            x4.i r9 = (x4.i) r9
            r1.set(r8, r9)
            java.lang.Object r2 = r8.A()
            boolean r2 = r2 instanceof x4.m0
            r2 = r2 ^ r4
            if (r2 == 0) goto L70
            r9.c()
            r1.set(r8, r0)
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x4.x0.E(x4.p0):void");
    }

    public final Object F(Object obj) {
        Object N;
        m mVar;
        do {
            N = N(A(), obj);
            if (N == y0.f4230a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof m) {
                    mVar = (m) obj;
                } else {
                    mVar = null;
                }
                if (mVar != null) {
                    th = mVar.f4201a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (N == y0.c);
        return N;
    }

    public String G() {
        return getClass().getSimpleName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Throwable, g4.h] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r6v0, types: [x4.x0, java.lang.Object] */
    public final void I(a1 a1Var, Throwable th) {
        Object k5 = a1Var.k();
        h4.i.e(k5, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        c5.m mVar = (c5.m) k5;
        ?? r12 = 0;
        while (!h4.i.b(mVar, a1Var)) {
            if (mVar instanceof r0) {
                t0 t0Var = (t0) mVar;
                try {
                    t0Var.o(th);
                } catch (Throwable th2) {
                    if (r12 != 0) {
                        h4.i.a(r12, th2);
                    } else {
                        r12 = new RuntimeException("Exception in completion handler " + t0Var + " for " + ((Object) this), th2);
                    }
                }
            }
            mVar = mVar.l();
            r12 = r12;
        }
        if (r12 != 0) {
            D(r12);
        }
        s(th);
    }

    public void J(Object obj) {
    }

    public void K() {
    }

    public final void L(t0 t0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        c5.m mVar = new c5.m();
        t0Var.getClass();
        c5.m.f549d.lazySet(mVar, t0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = c5.m.c;
        atomicReferenceFieldUpdater2.lazySet(mVar, t0Var);
        loop0: while (true) {
            if (t0Var.k() == t0Var) {
                while (!atomicReferenceFieldUpdater2.compareAndSet(t0Var, t0Var, mVar)) {
                    if (atomicReferenceFieldUpdater2.get(t0Var) != t0Var) {
                        break;
                    }
                }
                mVar.j(t0Var);
                break loop0;
            }
            break;
        }
        c5.m l5 = t0Var.l();
        do {
            atomicReferenceFieldUpdater = c;
            if (atomicReferenceFieldUpdater.compareAndSet(this, t0Var, l5)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == t0Var);
    }

    public final Object N(Object obj, Object obj2) {
        n0 n0Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        v0 v0Var;
        m mVar;
        j jVar;
        g1.d dVar;
        if (!(obj instanceof m0)) {
            return y0.f4230a;
        }
        if (((obj instanceof e0) || (obj instanceof t0)) && !(obj instanceof j) && !(obj2 instanceof m)) {
            m0 m0Var = (m0) obj;
            g1.d dVar2 = y0.f4230a;
            if (obj2 instanceof m0) {
                n0Var = new n0((m0) obj2);
            } else {
                n0Var = obj2;
            }
            do {
                atomicReferenceFieldUpdater = c;
                if (atomicReferenceFieldUpdater.compareAndSet(this, m0Var, n0Var)) {
                    J(obj2);
                    u(m0Var, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == m0Var);
            return y0.c;
        }
        m0 m0Var2 = (m0) obj;
        a1 z5 = z(m0Var2);
        if (z5 == null) {
            return y0.c;
        }
        j jVar2 = null;
        if (m0Var2 instanceof v0) {
            v0Var = (v0) m0Var2;
        } else {
            v0Var = null;
        }
        if (v0Var == null) {
            v0Var = new v0(z5, null);
        }
        synchronized (v0Var) {
            try {
                if (v0Var.e()) {
                    dVar = y0.f4230a;
                } else {
                    v0.f4221d.set(v0Var, 1);
                    if (v0Var != m0Var2) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = c;
                        while (!atomicReferenceFieldUpdater2.compareAndSet(this, m0Var2, v0Var)) {
                            if (atomicReferenceFieldUpdater2.get(this) != m0Var2) {
                                dVar = y0.c;
                            }
                        }
                    }
                    boolean d6 = v0Var.d();
                    if (obj2 instanceof m) {
                        mVar = (m) obj2;
                    } else {
                        mVar = null;
                    }
                    if (mVar != null) {
                        v0Var.a(mVar.f4201a);
                    }
                    Throwable c6 = v0Var.c();
                    if (!Boolean.valueOf(!d6).booleanValue()) {
                        c6 = null;
                    }
                    if (c6 != null) {
                        I(z5, c6);
                    }
                    if (m0Var2 instanceof j) {
                        jVar = (j) m0Var2;
                    } else {
                        jVar = null;
                    }
                    if (jVar == null) {
                        a1 f6 = m0Var2.f();
                        if (f6 != null) {
                            jVar2 = H(f6);
                        }
                    } else {
                        jVar2 = jVar;
                    }
                    if (jVar2 != null) {
                        while (z3.d.H(jVar2.f4194g, false, new u0(this, v0Var, jVar2, obj2), 1) == b1.c) {
                            jVar2 = H(jVar2);
                            if (jVar2 == null) {
                                return w(v0Var, obj2);
                            }
                        }
                        return y0.f4231b;
                    }
                    return w(v0Var, obj2);
                }
                return dVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // x4.p0
    public void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new q0(t(), null, this);
        }
        r(cancellationException);
    }

    @Override // x4.p0
    public boolean b() {
        Object A = A();
        return (A instanceof m0) && ((m0) A).b();
    }

    @Override // i4.j
    public final i4.j d(i4.i iVar) {
        return z3.d.P(this, iVar);
    }

    @Override // i4.h
    public final i4.i getKey() {
        return t.f4215d;
    }

    public final boolean l(Object obj, a1 a1Var, t0 t0Var) {
        char c6;
        w0 w0Var = new w0(t0Var, this, obj);
        do {
            c5.m i5 = a1Var.i();
            if (i5 == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c5.m.f549d;
                Object obj2 = atomicReferenceFieldUpdater.get(a1Var);
                while (true) {
                    i5 = (c5.m) obj2;
                    if (!i5.m()) {
                        break;
                    }
                    obj2 = atomicReferenceFieldUpdater.get(i5);
                }
            }
            c5.m.f549d.lazySet(t0Var, i5);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = c5.m.c;
            atomicReferenceFieldUpdater2.lazySet(t0Var, a1Var);
            w0Var.c = a1Var;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(i5, a1Var, w0Var)) {
                    if (w0Var.a(i5) == null) {
                        c6 = 1;
                    } else {
                        c6 = 2;
                    }
                } else if (atomicReferenceFieldUpdater2.get(i5) != a1Var) {
                    c6 = 0;
                    break;
                }
            }
            if (c6 == 1) {
                return true;
            }
        } while (c6 != 2);
        return false;
    }

    public void m(Object obj) {
    }

    public void n(Object obj) {
        m(obj);
    }

    public final boolean o(Object obj) {
        g1.d dVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        g1.d dVar2 = y0.f4230a;
        if (this instanceof s0) {
            do {
                Object A = A();
                if ((A instanceof m0) && (!(A instanceof v0) || !((v0) A).e())) {
                    dVar2 = N(A, new m(v(obj), false));
                } else {
                    dVar2 = y0.f4230a;
                    break;
                }
            } while (dVar2 == y0.c);
            if (dVar2 == y0.f4231b) {
                return true;
            }
        }
        if (dVar2 == y0.f4230a) {
            Throwable th = null;
            Throwable th2 = null;
            loop1: while (true) {
                Object A2 = A();
                if (A2 instanceof v0) {
                    synchronized (A2) {
                        try {
                            if (v0.f4223f.get((v0) A2) == y0.f4233e) {
                                dVar = y0.f4232d;
                            } else {
                                boolean d6 = ((v0) A2).d();
                                if (th2 == null) {
                                    th2 = v(obj);
                                }
                                ((v0) A2).a(th2);
                                Throwable c6 = ((v0) A2).c();
                                if (!d6) {
                                    th = c6;
                                }
                                if (th != null) {
                                    I(((v0) A2).c, th);
                                }
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                } else if (A2 instanceof m0) {
                    if (th2 == null) {
                        th2 = v(obj);
                    }
                    m0 m0Var = (m0) A2;
                    if (m0Var.b()) {
                        a1 z5 = z(m0Var);
                        if (z5 == null) {
                            continue;
                        } else {
                            v0 v0Var = new v0(z5, th2);
                            do {
                                atomicReferenceFieldUpdater = c;
                                if (atomicReferenceFieldUpdater.compareAndSet(this, m0Var, v0Var)) {
                                    I(z5, th2);
                                    break loop1;
                                }
                            } while (atomicReferenceFieldUpdater.get(this) == m0Var);
                        }
                    } else {
                        Object N = N(A2, new m(th2, false));
                        if (N != y0.f4230a) {
                            if (N != y0.c) {
                                dVar2 = N;
                                break;
                            }
                        } else {
                            throw new IllegalStateException(("Cannot happen in " + A2).toString());
                        }
                    }
                } else {
                    dVar = y0.f4232d;
                    break;
                }
            }
            dVar = y0.f4230a;
            dVar2 = dVar;
        }
        if (dVar2 != y0.f4230a && dVar2 != y0.f4231b) {
            if (dVar2 == y0.f4232d) {
                return false;
            }
            m(dVar2);
        }
        return true;
    }

    @Override // i4.j
    public final i4.h p(i4.i iVar) {
        return z3.d.s(this, iVar);
    }

    @Override // i4.j
    public final i4.j q(i4.j jVar) {
        return z3.d.Q(this, jVar);
    }

    public void r(CancellationException cancellationException) {
        o(cancellationException);
    }

    public final boolean s(Throwable th) {
        if (this instanceof c5.w) {
            return true;
        }
        boolean z5 = th instanceof CancellationException;
        i iVar = (i) f4227d.get(this);
        if (iVar != null && iVar != b1.c) {
            if (iVar.e(th) || z5) {
                return true;
            }
            return false;
        }
        return z5;
    }

    public String t() {
        return "Job was cancelled";
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(G() + '{' + M(A()) + '}');
        sb.append('@');
        sb.append(x.r(this));
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [g4.h, java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Throwable, g4.h] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r7v0, types: [x4.x0, java.lang.Object] */
    public final void u(m0 m0Var, Object obj) {
        m mVar;
        Throwable th;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4227d;
        i iVar = (i) atomicReferenceFieldUpdater.get(this);
        if (iVar != null) {
            iVar.c();
            atomicReferenceFieldUpdater.set(this, b1.c);
        }
        ?? r12 = 0;
        if (obj instanceof m) {
            mVar = (m) obj;
        } else {
            mVar = null;
        }
        if (mVar != null) {
            th = mVar.f4201a;
        } else {
            th = null;
        }
        if (m0Var instanceof t0) {
            try {
                ((t0) m0Var).o(th);
                return;
            } catch (Throwable th2) {
                D(new RuntimeException("Exception in completion handler " + m0Var + " for " + ((Object) this), th2));
                return;
            }
        }
        a1 f6 = m0Var.f();
        if (f6 != null) {
            Object k5 = f6.k();
            h4.i.e(k5, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            c5.m mVar2 = (c5.m) k5;
            while (!h4.i.b(mVar2, f6)) {
                if (mVar2 instanceof t0) {
                    t0 t0Var = (t0) mVar2;
                    try {
                        t0Var.o(th);
                    } catch (Throwable th3) {
                        if (r12 != 0) {
                            h4.i.a(r12, th3);
                        } else {
                            r12 = new RuntimeException("Exception in completion handler " + t0Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                mVar2 = mVar2.l();
                r12 = r12;
            }
            if (r12 != 0) {
                D(r12);
            }
        }
    }

    public final Throwable v(Object obj) {
        Throwable th;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        x0 x0Var = (x0) ((d1) obj);
        Object A = x0Var.A();
        CancellationException cancellationException = null;
        if (A instanceof v0) {
            th = ((v0) A).c();
        } else if (A instanceof m) {
            th = ((m) A).f4201a;
        } else if (!(A instanceof m0)) {
            th = null;
        } else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + A).toString());
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            cancellationException = new q0("Parent job is ".concat(M(A)), th, x0Var);
        }
        return cancellationException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object w(v0 v0Var, Object obj) {
        m mVar;
        Throwable th;
        Object obj2;
        Throwable th2 = null;
        if (obj instanceof m) {
            mVar = (m) obj;
        } else {
            mVar = null;
        }
        if (mVar != null) {
            th = mVar.f4201a;
        } else {
            th = null;
        }
        synchronized (v0Var) {
            v0Var.d();
            ArrayList<Throwable> g5 = v0Var.g(th);
            if (g5.isEmpty()) {
                if (v0Var.d()) {
                    th2 = new q0(t(), null, this);
                }
            } else {
                Iterator it = g5.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (!(((Throwable) next) instanceof CancellationException)) {
                        th2 = next;
                        break;
                    }
                }
                th2 = th2;
                if (th2 == null) {
                    th2 = (Throwable) g5.get(0);
                }
            }
            if (th2 != null && g5.size() > 1) {
                Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(g5.size()));
                for (Throwable th3 : g5) {
                    if (th3 != th2 && th3 != th2 && !(th3 instanceof CancellationException) && newSetFromMap.add(th3)) {
                        h4.i.a(th2, th3);
                    }
                }
            }
        }
        if (th2 != null && th2 != th) {
            obj = new m(th2, false);
        }
        if (th2 != null && (s(th2) || C(th2))) {
            h4.i.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            m.f4200b.compareAndSet((m) obj, 0, 1);
        }
        J(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
        if (obj instanceof m0) {
            obj2 = new n0((m0) obj);
        } else {
            obj2 = obj;
        }
        while (!atomicReferenceFieldUpdater.compareAndSet(this, v0Var, obj2) && atomicReferenceFieldUpdater.get(this) == v0Var) {
        }
        u(v0Var, obj);
        return obj;
    }

    public final CancellationException x() {
        Object A = A();
        CancellationException cancellationException = null;
        if (A instanceof v0) {
            Throwable c6 = ((v0) A).c();
            if (c6 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c6 instanceof CancellationException) {
                    cancellationException = (CancellationException) c6;
                }
                if (cancellationException == null) {
                    if (concat == null) {
                        concat = t();
                    }
                    return new q0(concat, c6, this);
                }
                return cancellationException;
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        } else if (!(A instanceof m0)) {
            if (A instanceof m) {
                Throwable th = ((m) A).f4201a;
                if (th instanceof CancellationException) {
                    cancellationException = (CancellationException) th;
                }
                if (cancellationException == null) {
                    return new q0(t(), th, this);
                }
                return cancellationException;
            }
            return new q0(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
    }

    public boolean y() {
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [x4.a1, c5.m] */
    public final a1 z(m0 m0Var) {
        a1 f6 = m0Var.f();
        if (f6 == null) {
            if (m0Var instanceof e0) {
                return new c5.m();
            }
            if (m0Var instanceof t0) {
                L((t0) m0Var);
                return null;
            }
            throw new IllegalStateException(("State should have list: " + m0Var).toString());
        }
        return f6;
    }
}
