package a2;

import e2.s;
import java.util.Comparator;
import java.util.Map;
import x1.i0;
import x1.u0;
/* loaded from: classes.dex */
public final /* synthetic */ class j implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f40a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f41b;

    public /* synthetic */ j(int i5, Object obj) {
        this.f40a = i5;
        this.f41b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i5 = this.f40a;
        Object obj3 = this.f41b;
        switch (i5) {
            case 0:
                g gVar = (g) obj;
                g gVar2 = (g) obj2;
                int compare = ((Comparator) obj3).compare(gVar, gVar2);
                if (compare == 0) {
                    return g.f36a.compare(gVar, gVar2);
                }
                return compare;
            case 1:
                o.c cVar = s.f1098a;
                return ((Comparator) obj3).compare(((Map.Entry) obj).getValue(), ((Map.Entry) obj2).getValue());
            default:
                u0 u0Var = (u0) obj3;
                x1.k kVar = (x1.k) obj;
                x1.k kVar2 = (x1.k) obj2;
                u0Var.getClass();
                int d6 = s.d(u0.b(kVar), u0.b(kVar2));
                if (d6 == 0) {
                    return ((i0) u0Var.f3539b).a().compare(kVar.f3458b, kVar2.f3458b);
                }
                return d6;
        }
    }
}
