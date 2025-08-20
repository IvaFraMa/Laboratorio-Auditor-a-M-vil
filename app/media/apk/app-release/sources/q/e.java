package q;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
/* loaded from: classes.dex */
public abstract class e implements p2.a {

    /* renamed from: a  reason: collision with root package name */
    public final Object f2465a;

    public e(int i5) {
        if (i5 != 2) {
            this.f2465a = new ReentrantReadWriteLock();
        } else {
            this.f2465a = Collections.newSetFromMap(new IdentityHashMap());
        }
    }

    public abstract void f();

    public abstract void g();

    public final void h() {
        ((ReadWriteLock) this.f2465a).writeLock().unlock();
    }

    public final void i(Object obj, boolean z5) {
        Set set = (Set) this.f2465a;
        int size = set.size();
        if (z5) {
            set.add(obj);
            if (size == 0) {
                f();
            }
        } else if (set.remove(obj) && size == 1) {
            g();
        }
    }
}
