package j2;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final String f1828a;

    /* renamed from: b  reason: collision with root package name */
    public final c f1829b;

    public b(Set set, c cVar) {
        this.f1828a = b(set);
        this.f1829b = cVar;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            sb.append(aVar.f1826a);
            sb.append('/');
            sb.append(aVar.f1827b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        c cVar = this.f1829b;
        synchronized (cVar.f1831a) {
            unmodifiableSet = Collections.unmodifiableSet(cVar.f1831a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.f1828a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(cVar.a());
    }
}
