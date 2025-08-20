package e4;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import m2.d0;
import v3.s0;
import v3.u0;
import x3.q4;
/* loaded from: classes.dex */
public final class y extends u0 {

    /* renamed from: a  reason: collision with root package name */
    public final List f1176a;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicInteger f1177b;
    public final int c;

    public y(ArrayList arrayList, AtomicInteger atomicInteger) {
        d0.d("empty list", !arrayList.isEmpty());
        this.f1176a = arrayList;
        d0.j(atomicInteger, "index");
        this.f1177b = atomicInteger;
        Iterator it = arrayList.iterator();
        int i5 = 0;
        while (it.hasNext()) {
            i5 += ((u0) it.next()).hashCode();
        }
        this.c = i5;
    }

    @Override // v3.u0
    public final s0 a(q4 q4Var) {
        List list = this.f1176a;
        return ((u0) list.get((this.f1177b.getAndIncrement() & Integer.MAX_VALUE) % list.size())).a(q4Var);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y) {
            y yVar = (y) obj;
            if (yVar == this) {
                return true;
            }
            if (this.c == yVar.c && this.f1177b == yVar.f1177b) {
                List list = this.f1176a;
                int size = list.size();
                List list2 = yVar.f1176a;
                return size == list2.size() && new HashSet(list).containsAll(list2);
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.c;
    }

    public final String toString() {
        g1.f fVar = new g1.f(y.class.getSimpleName());
        fVar.b(this.f1176a, "subchannelPickers");
        return fVar.toString();
    }
}
