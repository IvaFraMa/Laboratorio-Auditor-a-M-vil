package x1;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import m2.h2;
import v3.c1;
import v3.q1;
import v3.u1;
import v3.x0;
import v3.y0;
/* loaded from: classes.dex */
public final class h0 implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3430a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f3431b;

    public /* synthetic */ h0(int i5, Object obj) {
        this.f3430a = i5;
        this.f3431b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i5;
        boolean z5;
        int a6;
        int b6;
        int G;
        int G2;
        int i6 = this.f3430a;
        Object obj3 = this.f3431b;
        switch (i6) {
            case 0:
                a2.g gVar = (a2.g) obj;
                a2.g gVar2 = (a2.g) obj2;
                Iterator it = ((List) obj3).iterator();
                do {
                    i5 = 0;
                    if (it.hasNext()) {
                        g0 g0Var = (g0) it.next();
                        g0Var.getClass();
                        a2.m mVar = a2.m.f43d;
                        a2.m mVar2 = g0Var.f3427b;
                        boolean equals = mVar2.equals(mVar);
                        int i7 = g0Var.f3426a;
                        if (equals) {
                            a6 = o3.e0.a(i7);
                            b6 = ((a2.n) gVar).f45b.compareTo(((a2.n) gVar2).f45b);
                        } else {
                            h2 f6 = ((a2.n) gVar).f48f.f(mVar2);
                            h2 f7 = ((a2.n) gVar2).f48f.f(mVar2);
                            if (f6 != null && f7 != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            z3.d.x("Trying to compare documents on fields that don't exist.", z5, new Object[0]);
                            a6 = o3.e0.a(i7);
                            b6 = a2.r.b(f6, f7);
                        }
                        i5 = b6 * a6;
                    }
                    return i5;
                } while (i5 == 0);
                return i5;
            case 1:
                return ((c1) obj).c() - ((c1) obj2).c();
            default:
                x0 x0Var = (x0) ((u1) obj3);
                switch (x0Var.f3306a) {
                    case 1:
                        G = ((y0) obj).G();
                        break;
                    case 2:
                        G = ((c1) obj).c();
                        break;
                    default:
                        G = ((q1) obj).Y();
                        break;
                }
                switch (x0Var.f3306a) {
                    case 1:
                        G2 = ((y0) obj2).G();
                        break;
                    case 2:
                        G2 = ((c1) obj2).c();
                        break;
                    default:
                        G2 = ((q1) obj2).Y();
                        break;
                }
                int i8 = G - G2;
                if (i8 == 0) {
                    return obj.getClass().getName().compareTo(obj2.getClass().getName());
                }
                return i8;
        }
    }

    public h0(List list) {
        boolean z5;
        this.f3430a = 0;
        Iterator it = list.iterator();
        loop0: while (true) {
            while (it.hasNext()) {
                z5 = z5 || ((g0) it.next()).f3427b.equals(a2.m.f43d);
            }
        }
        if (!z5) {
            throw new IllegalArgumentException("QueryComparator needs to have a key ordering");
        }
        this.f3431b = list;
    }
}
