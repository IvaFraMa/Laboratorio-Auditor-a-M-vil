package r1;

import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public final class g implements Iterable {
    public final d c;

    public g(List list, Comparator comparator) {
        d b6;
        Map emptyMap = Collections.emptyMap();
        if (list.size() < 25) {
            Collections.sort(list, comparator);
            int size = list.size();
            Object[] objArr = new Object[size];
            Object[] objArr2 = new Object[size];
            int i5 = 0;
            for (Object obj : list) {
                objArr[i5] = obj;
                objArr2[i5] = emptyMap.get(obj);
                i5++;
            }
            b6 = new b(comparator, objArr, objArr2);
        } else {
            b6 = p.b(list, emptyMap, comparator);
        }
        this.c = b6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            return this.c.equals(((g) obj).c);
        }
        return false;
    }

    public final g f(Object obj) {
        return new g(this.c.l(obj, null));
    }

    public final f g(z1.d dVar) {
        return new f(this.c.m(dVar), 0);
    }

    public final g h(Object obj) {
        d dVar = this.c;
        d n5 = dVar.n(obj);
        return n5 == dVar ? this : new g(n5);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new f(this.c.iterator(), 0);
    }

    public g(d dVar) {
        this.c = dVar;
    }
}
