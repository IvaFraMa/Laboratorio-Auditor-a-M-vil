package p3;

import e2.m;
import j3.g;
import j3.h;
import u1.d1;
import u1.k;
import u1.p;
import u1.q0;
import u1.r0;
import u1.y0;
import x1.l;
/* loaded from: classes.dex */
public final class c implements h {

    /* renamed from: a  reason: collision with root package name */
    public r0 f2440a;

    /* renamed from: b  reason: collision with root package name */
    public d1 f2441b;
    public y0 c;

    /* renamed from: d  reason: collision with root package name */
    public p f2442d;

    /* renamed from: e  reason: collision with root package name */
    public q0 f2443e;

    @Override // j3.h
    public final void a(g gVar) {
        boolean z5;
        m.c cVar = m.f1088a;
        y0 y0Var = this.c;
        if (y0Var != null) {
            q0 q0Var = this.f2443e;
            if (q0Var != null) {
                m.c cVar2 = cVar;
                k kVar = new k(this, 3, gVar);
                d1 d1Var = this.f2441b;
                d1Var.getClass();
                l lVar = new l();
                y0 y0Var2 = y0.f3101d;
                boolean z6 = true;
                if (y0Var == y0Var2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                lVar.f3461a = z5;
                if (y0Var != y0Var2) {
                    z6 = false;
                }
                lVar.f3462b = z6;
                lVar.c = false;
                lVar.f3463d = q0Var;
                this.f2440a = d1Var.a(cVar2, lVar, null, kVar);
                return;
            }
            throw new NullPointerException("listen source must not be null.");
        }
        throw new NullPointerException("metadataChanges must not be null.");
    }

    @Override // j3.h
    public final void b() {
        r0 r0Var = this.f2440a;
        if (r0Var != null) {
            r0Var.remove();
            this.f2440a = null;
        }
    }
}
