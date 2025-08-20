package b5;

import c5.w;
import g4.i;
import i4.j;
import i4.k;
import java.util.ArrayList;
import o3.e0;
import x4.m;
import x4.m0;
import x4.n0;
import x4.y0;
import z4.p;
/* loaded from: classes.dex */
public abstract class e implements a5.c {

    /* renamed from: a  reason: collision with root package name */
    public final j f477a;

    /* renamed from: b  reason: collision with root package name */
    public final int f478b;
    public final int c;

    public e(j jVar, int i5, int i6) {
        this.f477a = jVar;
        this.f478b = i5;
        this.c = i6;
    }

    @Override // a5.c
    public Object a(a5.d dVar, i4.e eVar) {
        Object mVar;
        Object F;
        m0 m0Var;
        n0 n0Var = null;
        c cVar = new c(null, dVar, this);
        w wVar = new w(eVar, eVar.f());
        try {
            z3.d.b(2, cVar);
            mVar = cVar.g(wVar, wVar);
        } catch (Throwable th) {
            mVar = new m(th, false);
        }
        j4.a aVar = j4.a.c;
        if (mVar == aVar || (F = wVar.F(mVar)) == y0.f4231b) {
            F = aVar;
        } else if (!(F instanceof m)) {
            if (F instanceof n0) {
                n0Var = (n0) F;
            }
            if (n0Var != null && (m0Var = n0Var.f4204a) != null) {
                F = m0Var;
            }
        } else {
            throw ((m) F).f4201a;
        }
        if (F != aVar) {
            return i.f1357a;
        }
        return F;
    }

    public abstract Object b(p pVar, i4.e eVar);

    public abstract e c(j jVar, int i5, int i6);

    public final a5.c d(j jVar, int i5, int i6) {
        j jVar2 = this.f477a;
        j q3 = jVar.q(jVar2);
        int i7 = this.c;
        int i8 = this.f478b;
        if (i6 == 1) {
            if (i8 != -3) {
                if (i5 != -3) {
                    if (i8 != -2) {
                        if (i5 != -2) {
                            i5 += i8;
                            if (i5 < 0) {
                                i5 = Integer.MAX_VALUE;
                            }
                        }
                    }
                }
                i5 = i8;
            }
            i6 = i7;
        }
        return (h4.i.b(q3, jVar2) && i5 == i8 && i6 == i7) ? this : c(q3, i5, i6);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        k kVar = k.c;
        j jVar = this.f477a;
        if (jVar != kVar) {
            arrayList.add("context=" + jVar);
        }
        int i5 = this.f478b;
        if (i5 != -3) {
            arrayList.add("capacity=" + i5);
        }
        int i6 = this.c;
        if (i6 != 1) {
            arrayList.add("onBufferOverflow=".concat(e0.v(i6)));
        }
        return getClass().getSimpleName() + '[' + h4.m.I(arrayList, null, null, null, 62) + ']';
    }
}
