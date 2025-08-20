package p1;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class n implements t1.c, t1.b {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f2408a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public ArrayDeque f2409b = new ArrayDeque();

    @Override // t1.b
    public final void a(t1.a aVar) {
        aVar.getClass();
        synchronized (this) {
            try {
                ArrayDeque arrayDeque = this.f2409b;
                if (arrayDeque != null) {
                    arrayDeque.add(aVar);
                    return;
                }
                for (Map.Entry entry : b(aVar)) {
                    ((Executor) entry.getValue()).execute(new q.b(entry, 8, aVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized Set b(t1.a aVar) {
        Set entrySet;
        try {
            HashMap hashMap = this.f2408a;
            aVar.getClass();
            Map map = (Map) hashMap.get(l1.b.class);
            if (map == null) {
                entrySet = Collections.emptySet();
            } else {
                entrySet = map.entrySet();
            }
        } catch (Throwable th) {
            throw th;
        }
        return entrySet;
    }
}
