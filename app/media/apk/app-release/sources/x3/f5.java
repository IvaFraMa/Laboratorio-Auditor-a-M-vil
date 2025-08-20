package x3;
/* loaded from: classes.dex */
public final class f5 extends v3.l {

    /* renamed from: k  reason: collision with root package name */
    public final m5 f3712k;

    /* renamed from: l  reason: collision with root package name */
    public long f3713l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ a3 f3714m;

    public f5(a3 a3Var, m5 m5Var) {
        this.f3714m = a3Var;
        this.f3712k = m5Var;
    }

    @Override // m2.d0
    public final void z(long j5) {
        j0.b bVar;
        if (this.f3714m.f3594o.f3785f != null) {
            return;
        }
        synchronized (this.f3714m.f3588i) {
            try {
                if (this.f3714m.f3594o.f3785f == null) {
                    m5 m5Var = this.f3712k;
                    if (!m5Var.f3881b) {
                        long j6 = this.f3713l + j5;
                        this.f3713l = j6;
                        a3 a3Var = this.f3714m;
                        long j7 = a3Var.f3598t;
                        if (j6 <= j7) {
                            return;
                        }
                        if (j6 > a3Var.f3590k) {
                            m5Var.c = true;
                        } else {
                            long addAndGet = a3Var.f3589j.f3974a.addAndGet(j6 - j7);
                            a3 a3Var2 = this.f3714m;
                            a3Var2.f3598t = this.f3713l;
                            if (addAndGet > a3Var2.f3591l) {
                                this.f3712k.c = true;
                            }
                        }
                        m5 m5Var2 = this.f3712k;
                        if (m5Var2.c) {
                            bVar = this.f3714m.q(m5Var2);
                        } else {
                            bVar = null;
                        }
                        if (bVar != null) {
                            bVar.run();
                        }
                    }
                }
            } finally {
            }
        }
    }
}
