package z4;

import java.util.concurrent.CancellationException;
import x4.q0;
import x4.v0;
/* loaded from: classes.dex */
public final class o extends x4.a implements p, g {

    /* renamed from: f  reason: collision with root package name */
    public final g f4695f;

    public o(i4.j jVar, c cVar) {
        super(jVar, true);
        this.f4695f = cVar;
    }

    @Override // x4.a
    public final void O(Throwable th, boolean z5) {
        if (this.f4695f.g(th) || z5) {
            return;
        }
        z3.d.v(this.f4172e, th);
    }

    @Override // x4.a
    public final void P(Object obj) {
        g4.i iVar = (g4.i) obj;
        this.f4695f.g(null);
    }

    @Override // x4.x0, x4.p0
    public final void a(CancellationException cancellationException) {
        Object A = A();
        if (!(A instanceof x4.m)) {
            if (!(A instanceof v0) || !((v0) A).d()) {
                if (cancellationException == null) {
                    cancellationException = new q0(t(), null, this);
                }
                r(cancellationException);
            }
        }
    }

    @Override // x4.a, x4.x0, x4.p0
    public final boolean b() {
        return super.b();
    }

    @Override // z4.r
    public final void c(q.g gVar) {
        this.f4695f.c(gVar);
    }

    @Override // z4.r
    public final boolean g(Throwable th) {
        return this.f4695f.g(th);
    }

    @Override // z4.r
    public final Object h(Object obj) {
        return this.f4695f.h(obj);
    }

    @Override // z4.q
    public final a iterator() {
        return this.f4695f.iterator();
    }

    @Override // z4.r
    public final boolean k() {
        return this.f4695f.k();
    }

    @Override // x4.x0
    public final void r(CancellationException cancellationException) {
        this.f4695f.a(cancellationException);
        o(cancellationException);
    }
}
