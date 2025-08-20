package c5;

import java.util.concurrent.CancellationException;
import x4.g1;
import x4.h0;
import x4.p0;
import x4.x0;
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    public static final g1.d f541a = new g1.d("UNDEFINED", 2);

    /* renamed from: b  reason: collision with root package name */
    public static final g1.d f542b = new g1.d("REUSABLE_CLAIMED", 2);

    public static final void a(i4.e eVar, Object obj, p4.l lVar) {
        Object mVar;
        if (eVar instanceof h) {
            h hVar = (h) eVar;
            Throwable a6 = g4.e.a(obj);
            if (a6 == null) {
                if (lVar != null) {
                    mVar = new x4.n(obj, lVar);
                } else {
                    mVar = obj;
                }
            } else {
                mVar = new x4.m(a6, false);
            }
            i4.e eVar2 = hVar.f538g;
            eVar2.f();
            x4.s sVar = hVar.f537f;
            if (sVar.P()) {
                hVar.f539h = mVar;
                hVar.f4174e = 1;
                sVar.O(eVar2.f(), hVar);
                return;
            }
            h0 a7 = g1.a();
            if (a7.f4189e >= 4294967296L) {
                hVar.f539h = mVar;
                hVar.f4174e = 1;
                h4.g gVar = a7.f4191g;
                if (gVar == null) {
                    gVar = new h4.g();
                    a7.f4191g = gVar;
                }
                gVar.addLast(hVar);
                return;
            }
            a7.S(true);
            try {
                p0 p0Var = (p0) eVar2.f().p(x4.t.f4215d);
                if (p0Var != null && !p0Var.b()) {
                    CancellationException x5 = ((x0) p0Var).x();
                    hVar.b(mVar, x5);
                    hVar.j(t0.a.t(x5));
                } else {
                    Object obj2 = hVar.f540i;
                    i4.j f6 = eVar2.f();
                    Object c = b0.c(f6, obj2);
                    if (c != b0.f525a) {
                        h4.i.A(eVar2, f6);
                    }
                    eVar2.j(obj);
                    b0.a(f6, c);
                }
                do {
                } while (a7.T());
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        eVar.j(obj);
    }
}
