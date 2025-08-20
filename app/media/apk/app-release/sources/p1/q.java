package p1;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public final class q implements g2.c {

    /* renamed from: a  reason: collision with root package name */
    public volatile Set f2412a;

    /* renamed from: b  reason: collision with root package name */
    public volatile Set f2413b;

    public final synchronized void a() {
        try {
            for (g2.c cVar : this.f2412a) {
                this.f2413b.add(cVar.get());
            }
            this.f2412a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // g2.c
    public final Object get() {
        if (this.f2413b == null) {
            synchronized (this) {
                try {
                    if (this.f2413b == null) {
                        this.f2413b = Collections.newSetFromMap(new ConcurrentHashMap());
                        a();
                    }
                } finally {
                }
            }
        }
        return Collections.unmodifiableSet(this.f2413b);
    }
}
