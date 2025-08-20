package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f248a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final Map f249b;

    public a(HashMap hashMap) {
        this.f249b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            k kVar = (k) entry.getValue();
            List list = (List) this.f248a.get(kVar);
            if (list == null) {
                list = new ArrayList();
                this.f248a.put(kVar, list);
            }
            list.add((b) entry.getKey());
        }
    }

    public static void a(List list, r rVar, k kVar, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                b bVar = (b) list.get(size);
                bVar.getClass();
                try {
                    int i5 = bVar.f251a;
                    Method method = bVar.f252b;
                    if (i5 != 0) {
                        if (i5 != 1) {
                            if (i5 == 2) {
                                method.invoke(obj, rVar, kVar);
                            }
                        } else {
                            method.invoke(obj, rVar);
                        }
                    } else {
                        method.invoke(obj, new Object[0]);
                    }
                } catch (IllegalAccessException e6) {
                    throw new RuntimeException(e6);
                } catch (InvocationTargetException e7) {
                    throw new RuntimeException("Failed to call observer method", e7.getCause());
                }
            }
        }
    }
}
