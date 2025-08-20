package r1;

import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.EmptyStackException;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes.dex */
public final class e implements Iterator {
    public final ArrayDeque c = new ArrayDeque();

    /* renamed from: d  reason: collision with root package name */
    public final boolean f2608d = false;

    public e(j jVar, Object obj, Comparator comparator) {
        while (!jVar.isEmpty()) {
            int compare = obj != null ? comparator.compare(jVar.getKey(), obj) : 1;
            if (compare < 0) {
                jVar = jVar.a();
            } else if (compare == 0) {
                this.c.push((l) jVar);
                return;
            } else {
                this.c.push((l) jVar);
                jVar = jVar.c();
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c.size() > 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        ArrayDeque arrayDeque = this.c;
        try {
            l lVar = (l) arrayDeque.pop();
            AbstractMap.SimpleEntry simpleEntry = new AbstractMap.SimpleEntry(lVar.f2612a, lVar.f2613b);
            if (this.f2608d) {
                for (j jVar = lVar.c; !jVar.isEmpty(); jVar = jVar.a()) {
                    arrayDeque.push((l) jVar);
                }
            } else {
                for (j jVar2 = lVar.f2614d; !jVar2.isEmpty(); jVar2 = jVar2.c()) {
                    arrayDeque.push((l) jVar2);
                }
            }
            return simpleEntry;
        } catch (EmptyStackException unused) {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("remove called on immutable collection");
    }
}
