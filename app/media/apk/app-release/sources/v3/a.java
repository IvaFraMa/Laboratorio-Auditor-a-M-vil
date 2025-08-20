package v3;

import java.util.IdentityHashMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public c f3145a;

    /* renamed from: b  reason: collision with root package name */
    public IdentityHashMap f3146b;

    public a(c cVar) {
        this.f3145a = cVar;
    }

    public final c a() {
        if (this.f3146b != null) {
            for (Map.Entry entry : this.f3145a.f3156a.entrySet()) {
                if (!this.f3146b.containsKey(entry.getKey())) {
                    this.f3146b.put((b) entry.getKey(), entry.getValue());
                }
            }
            this.f3145a = new c(this.f3146b);
            this.f3146b = null;
        }
        return this.f3145a;
    }

    public final void b(b bVar) {
        if (this.f3145a.f3156a.containsKey(bVar)) {
            IdentityHashMap identityHashMap = new IdentityHashMap(this.f3145a.f3156a);
            identityHashMap.remove(bVar);
            this.f3145a = new c(identityHashMap);
        }
        IdentityHashMap identityHashMap2 = this.f3146b;
        if (identityHashMap2 != null) {
            identityHashMap2.remove(bVar);
        }
    }

    public final void c(b bVar, Object obj) {
        if (this.f3146b == null) {
            this.f3146b = new IdentityHashMap(1);
        }
        this.f3146b.put(bVar, obj);
    }
}
