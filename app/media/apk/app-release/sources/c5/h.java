package c5;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import x4.g1;
import x4.h0;
/* loaded from: classes.dex */
public final class h extends x4.b0 implements k4.d, i4.e {

    /* renamed from: j  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f536j = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;

    /* renamed from: f  reason: collision with root package name */
    public final x4.s f537f;

    /* renamed from: g  reason: collision with root package name */
    public final i4.e f538g;

    /* renamed from: h  reason: collision with root package name */
    public Object f539h;

    /* renamed from: i  reason: collision with root package name */
    public final Object f540i;

    public h(x4.s sVar, k4.c cVar) {
        super(-1);
        this.f537f = sVar;
        this.f538g = cVar;
        this.f539h = i.f541a;
        i4.j jVar = cVar.f1878d;
        h4.i.d(jVar);
        this.f540i = b0.b(jVar);
    }

    @Override // x4.b0
    public final void b(Object obj, CancellationException cancellationException) {
        if (obj instanceof x4.n) {
            ((x4.n) obj).f4203b.h(cancellationException);
        }
    }

    @Override // x4.b0
    public final i4.e c() {
        return this;
    }

    @Override // k4.d
    public final k4.d e() {
        i4.e eVar = this.f538g;
        if (eVar instanceof k4.d) {
            return (k4.d) eVar;
        }
        return null;
    }

    @Override // i4.e
    public final i4.j f() {
        return this.f538g.f();
    }

    @Override // x4.b0
    public final Object i() {
        Object obj = this.f539h;
        this.f539h = i.f541a;
        return obj;
    }

    @Override // i4.e
    public final void j(Object obj) {
        Object mVar;
        i4.e eVar = this.f538g;
        i4.j f6 = eVar.f();
        Throwable a6 = g4.e.a(obj);
        if (a6 == null) {
            mVar = obj;
        } else {
            mVar = new x4.m(a6, false);
        }
        x4.s sVar = this.f537f;
        if (sVar.P()) {
            this.f539h = mVar;
            this.f4174e = 0;
            sVar.O(f6, this);
            return;
        }
        h0 a7 = g1.a();
        if (a7.f4189e >= 4294967296L) {
            this.f539h = mVar;
            this.f4174e = 0;
            h4.g gVar = a7.f4191g;
            if (gVar == null) {
                gVar = new h4.g();
                a7.f4191g = gVar;
            }
            gVar.addLast(this);
            return;
        }
        a7.S(true);
        try {
            i4.j f7 = eVar.f();
            Object c = b0.c(f7, this.f540i);
            eVar.j(obj);
            b0.a(f7, c);
            do {
            } while (a7.T());
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f537f + ", " + x4.x.K(this.f538g) + ']';
    }
}
