package x3;

import java.util.Collection;
/* loaded from: classes.dex */
public final class v0 implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f4076d;

    public /* synthetic */ v0(int i5, Object obj) {
        this.c = i5;
        this.f4076d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.c;
        Object obj = this.f4076d;
        switch (i5) {
            case 0:
                ((x0) obj).f4104f.b();
                return;
            case 1:
                ((w0) obj).f4083d.m();
                return;
            case 2:
                ((d1) obj).f3650a.b();
                return;
            case 3:
                l2 l2Var = (l2) ((y1) obj).f4125e;
                w3 w3Var = l2Var.f3851s;
                l2Var.f3850r = null;
                l2Var.f3851s = null;
                w3Var.a(v3.y1.f3324n.g("InternalSubchannel closed transport due to address change"));
                return;
            case 4:
                ((n3) ((r0) obj).f3989b).D();
                return;
            case 5:
                n3 n3Var = ((e3) obj).f3684b;
                n3Var.f3908m.d();
                if (n3Var.f3917w) {
                    n3Var.f3916v.n();
                    return;
                }
                return;
            case 6:
                j3 j3Var = (j3) obj;
                Collection collection = j3Var.f3802o.f3817d.B;
                if (collection != null) {
                    collection.remove(j3Var);
                    k3 k3Var = j3Var.f3802o;
                    if (k3Var.f3817d.B.isEmpty()) {
                        n3 n3Var2 = k3Var.f3817d;
                        n3Var2.Z.i(n3Var2.C, false);
                        n3 n3Var3 = k3Var.f3817d;
                        n3Var3.B = null;
                        if (n3Var3.G.get()) {
                            k3Var.f3817d.F.g(n3.f3890g0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                l2 l2Var2 = ((m3) obj).f3874i;
                v3.y1 y1Var = n3.f3891h0;
                l2Var2.getClass();
                l2Var2.f3845l.execute(new c2(l2Var2, y1Var, 0));
                return;
            case 8:
                k4 k4Var = (k4) obj;
                k4Var.f3824k = null;
                if (k4Var.f3821h.b()) {
                    k4Var.e();
                    return;
                }
                return;
            case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                ((v3.f) ((y2) obj).f4127b).o();
                return;
            case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                a3 a3Var = (a3) obj;
                if (!a3Var.f3604z) {
                    a3Var.f3599u.b();
                    return;
                }
                return;
            case 11:
                j5 j5Var = (j5) obj;
                a3 a3Var2 = j5Var.f3807e.f3861b;
                v3.e1 e1Var = a3.E;
                a3Var2.t(j5Var.f3806d);
                return;
            default:
                ((s5) obj).n();
                return;
        }
    }
}
