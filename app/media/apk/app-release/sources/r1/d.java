package r1;

import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class d implements Iterable {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (h().equals(dVar.h()) && size() == dVar.size()) {
                Iterator it = iterator();
                Iterator it2 = dVar.iterator();
                while (it.hasNext()) {
                    if (!((Map.Entry) it.next()).equals(it2.next())) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public abstract boolean f(Object obj);

    public abstract Object g(Object obj);

    public abstract Comparator h();

    public final int hashCode() {
        int hashCode = h().hashCode();
        Iterator it = iterator();
        while (it.hasNext()) {
            hashCode = (hashCode * 31) + ((Map.Entry) it.next()).hashCode();
        }
        return hashCode;
    }

    public abstract Object i();

    public abstract boolean isEmpty();

    public abstract Object j();

    public abstract int k(a2.g gVar);

    public abstract d l(Object obj, Object obj2);

    public abstract Iterator m(Object obj);

    public abstract d n(Object obj);

    public abstract int size();

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("{");
        Iterator it = iterator();
        boolean z5 = true;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (z5) {
                z5 = false;
            } else {
                sb.append(", ");
            }
            sb.append("(");
            sb.append(entry.getKey());
            sb.append("=>");
            sb.append(entry.getValue());
            sb.append(")");
        }
        sb.append("};");
        return sb.toString();
    }
}
