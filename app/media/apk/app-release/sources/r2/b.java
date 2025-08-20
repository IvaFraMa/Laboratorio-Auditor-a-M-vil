package r2;

import a1.o;
import android.os.Parcel;
import android.os.RemoteException;
import b1.n;
import g.k;
import java.util.Map;
import y0.p;
import z0.e;
import z0.f;
import z0.i;
import z0.j;
import z0.m;
import z0.u;
import z0.v;
import z0.w;
import z0.x;
/* loaded from: classes.dex */
public final class b extends k implements e, i, j, f {
    @Override // z0.f
    public final void a(n nVar) {
        f fVar;
        a aVar = (a) ((Map) this.c).get(nVar);
        if (aVar != null && (fVar = aVar.f2627d) != null) {
            fVar.a(nVar);
        }
    }

    @Override // z0.j
    public final void g(n nVar) {
        j jVar;
        a aVar = (a) ((Map) this.c).get(nVar);
        if (aVar != null && (jVar = aVar.f2629f) != null) {
            jVar.g(nVar);
        }
    }

    @Override // z0.j
    public final void h(n nVar) {
        j jVar;
        a aVar = (a) ((Map) this.c).get(nVar);
        if (aVar != null && (jVar = aVar.f2629f) != null) {
            jVar.h(nVar);
        }
    }

    @Override // g.k
    public final void n(Object obj) {
        n nVar = (n) obj;
        nVar.getClass();
        try {
            y0.a aVar = (y0.a) nVar.f348a;
            aVar.d(aVar.c(), 1);
        } catch (RemoteException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // g.k
    public final void p() {
        m mVar = (m) this.f1307a;
        if (mVar != null) {
            o oVar = mVar.f4398a;
            try {
                v vVar = new v(this);
                Parcel c = oVar.c();
                p.d(c, vVar);
                oVar.d(c, 32);
                o oVar2 = ((m) this.f1307a).f4398a;
                try {
                    w wVar = new w(this);
                    Parcel c6 = oVar2.c();
                    p.d(c6, wVar);
                    oVar2.d(c6, 84);
                    o oVar3 = ((m) this.f1307a).f4398a;
                    try {
                        z0.p pVar = new z0.p(this);
                        Parcel c7 = oVar3.c();
                        p.d(c7, pVar);
                        oVar3.d(c7, 30);
                        o oVar4 = ((m) this.f1307a).f4398a;
                        try {
                            u uVar = new u(this);
                            Parcel c8 = oVar4.c();
                            p.d(c8, uVar);
                            oVar4.d(c8, 31);
                            o oVar5 = ((m) this.f1307a).f4398a;
                            try {
                                x xVar = new x(this);
                                Parcel c9 = oVar5.c();
                                p.d(c9, xVar);
                                oVar5.d(c9, 33);
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        } catch (RemoteException e7) {
                            throw new RuntimeException(e7);
                        }
                    } catch (RemoteException e8) {
                        throw new RuntimeException(e8);
                    }
                } catch (RemoteException e9) {
                    throw new RuntimeException(e9);
                }
            } catch (RemoteException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    @Override // z0.j
    public final void q(n nVar) {
        j jVar;
        a aVar = (a) ((Map) this.c).get(nVar);
        if (aVar != null && (jVar = aVar.f2629f) != null) {
            jVar.q(nVar);
        }
    }

    @Override // z0.i
    public final boolean s(n nVar) {
        i iVar;
        a aVar = (a) ((Map) this.c).get(nVar);
        if (aVar != null && (iVar = aVar.f2628e) != null) {
            return iVar.s(nVar);
        }
        return false;
    }

    @Override // z0.e
    public final void z(n nVar) {
        e eVar;
        a aVar = (a) ((Map) this.c).get(nVar);
        if (aVar != null && (eVar = aVar.c) != null) {
            eVar.z(nVar);
        }
    }
}
