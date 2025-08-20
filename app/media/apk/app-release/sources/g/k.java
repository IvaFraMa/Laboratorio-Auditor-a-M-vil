package g;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a  reason: collision with root package name */
    public Object f1307a;

    /* renamed from: b  reason: collision with root package name */
    public Object f1308b;
    public Object c;

    public static boolean m(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static boolean o(Map map, Collection collection) {
        int size = map.size();
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        return size != map.size();
    }

    public abstract void b();

    public abstract Object c(int i5, int i6);

    public abstract b d();

    public abstract int e();

    public abstract int f(Object obj);

    public abstract int i(Object obj);

    public abstract void j(Object obj, Object obj2);

    public abstract void k(int i5);

    public abstract Object l(int i5, Object obj);

    public abstract void n(Object obj);

    public abstract void p();

    public final Object[] r(int i5, Object[] objArr) {
        int e6 = e();
        if (objArr.length < e6) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), e6);
        }
        for (int i6 = 0; i6 < e6; i6++) {
            objArr[i6] = c(i6, i5);
        }
        if (objArr.length > e6) {
            objArr[e6] = null;
        }
        return objArr;
    }
}
