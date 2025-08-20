package z1;

import java.util.Comparator;
import java.util.Iterator;
import m2.h2;
/* loaded from: classes.dex */
public final /* synthetic */ class c implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4437a;

    public /* synthetic */ c(int i5) {
        this.f4437a = i5;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f4437a) {
            case 0:
                d dVar = (d) obj;
                d dVar2 = (d) obj2;
                int compareTo = dVar.f4449a.compareTo(dVar2.f4449a);
                if (compareTo == 0) {
                    return e2.s.d(dVar.f4450b, dVar2.f4450b);
                }
                return compareTo;
            case 1:
                d dVar3 = (d) obj;
                d dVar4 = (d) obj2;
                int d6 = e2.s.d(dVar3.f4450b, dVar4.f4450b);
                if (d6 == 0) {
                    return dVar3.f4449a.compareTo(dVar4.f4449a);
                }
                return d6;
            case 2:
                return ((Long) obj2).compareTo((Long) obj);
            case 3:
                a2.a aVar = (a2.a) obj;
                a2.a aVar2 = (a2.a) obj2;
                int compare = Long.compare(aVar.f27d.f32a, aVar2.f27d.f32a);
                if (compare == 0) {
                    return aVar.f26b.compareTo(aVar2.f26b);
                }
                return compare;
            case 4:
                return e2.s.d(((b2.i) obj).f411a, ((b2.i) obj2).f411a);
            case 5:
                return ((a2.n) ((a2.g) obj)).f45b.compareTo(((a2.n) ((a2.g) obj2)).f45b);
            case 6:
                return ((a2.i) obj).compareTo((a2.i) obj2);
            case 7:
                a2.a aVar3 = (a2.a) obj;
                a2.a aVar4 = (a2.a) obj2;
                int compareTo2 = aVar3.f26b.compareTo(aVar4.f26b);
                if (compareTo2 == 0) {
                    Iterator it = aVar3.c.iterator();
                    Iterator it2 = aVar4.c.iterator();
                    while (it.hasNext() && it2.hasNext()) {
                        int compareTo3 = ((a2.d) it.next()).compareTo((a2.d) it2.next());
                        if (compareTo3 != 0) {
                            return compareTo3;
                        }
                    }
                    return Boolean.compare(it.hasNext(), it2.hasNext());
                }
                return compareTo2;
            case 8:
                return a2.b.b((a2.n) obj).compareTo(a2.b.b((a2.n) obj2));
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                return ((x1.p) obj).c.compareTo(((x1.p) obj2).c);
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            default:
                o.c cVar = e2.s.f1098a;
                return ((Comparable) obj).compareTo((Comparable) obj2);
        }
    }
}
