package x3;

import java.io.Serializable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public final class y2 extends v3.u0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4126a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4127b;
    public final Serializable c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f4128d;

    public y2(n3 n3Var, Throwable th) {
        this.f4126a = 0;
        this.f4128d = n3Var;
        this.c = th;
        v3.y1 f6 = v3.y1.f3323m.g("Panic! This is a bug!").f(th);
        v3.s0 s0Var = v3.s0.f3266e;
        m2.d0.d("drop status shouldn't be OK", !f6.e());
        this.f4127b = new v3.s0(null, null, f6, true);
    }

    @Override // v3.u0
    public final v3.s0 a(q4 q4Var) {
        int i5 = this.f4126a;
        Object obj = this.f4127b;
        Object obj2 = this.f4128d;
        Serializable serializable = this.c;
        switch (i5) {
            case 0:
                return (v3.s0) obj;
            case 1:
                if (((AtomicBoolean) serializable).compareAndSet(false, true)) {
                    v3.d2 n5 = ((k4) obj2).f3819f.n();
                    k4 k4Var = (k4) obj;
                    Objects.requireNonNull(k4Var);
                    n5.execute(new b.a(20, k4Var));
                }
                return v3.s0.f3266e;
            default:
                if (((AtomicBoolean) serializable).compareAndSet(false, true)) {
                    ((o4) obj2).f3938f.n().execute(new v0(9, this));
                }
                return v3.s0.f3266e;
        }
    }

    public final String toString() {
        switch (this.f4126a) {
            case 0:
                g1.f fVar = new g1.f(y2.class.getSimpleName());
                fVar.b((v3.s0) this.f4127b, "panicPickResult");
                return fVar.toString();
            default:
                return super.toString();
        }
    }

    public y2(k4 k4Var, k4 k4Var2) {
        this.f4126a = 1;
        this.f4128d = k4Var;
        this.c = new AtomicBoolean(false);
        m2.d0.j(k4Var2, "pickFirstLeafLoadBalancer");
        this.f4127b = k4Var2;
    }

    public y2(o4 o4Var, v3.f fVar) {
        this.f4126a = 2;
        this.f4128d = o4Var;
        this.c = new AtomicBoolean(false);
        m2.d0.j(fVar, "subchannel");
        this.f4127b = fVar;
    }
}
