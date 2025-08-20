package g;

import java.util.Collection;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class j implements Collection {
    public final /* synthetic */ k c;

    public j(k kVar) {
        this.c = kVar;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.c.b();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.c.i(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        for (Object obj : collection) {
            if (!contains(obj)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.c.e() == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new g(this.c, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        k kVar = this.c;
        int i5 = kVar.i(obj);
        if (i5 >= 0) {
            kVar.k(i5);
            return true;
        }
        return false;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        k kVar = this.c;
        int e6 = kVar.e();
        int i5 = 0;
        boolean z5 = false;
        while (i5 < e6) {
            if (collection.contains(kVar.c(i5, 1))) {
                kVar.k(i5);
                i5--;
                e6--;
                z5 = true;
            }
            i5++;
        }
        return z5;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        k kVar = this.c;
        int e6 = kVar.e();
        int i5 = 0;
        boolean z5 = false;
        while (i5 < e6) {
            if (!collection.contains(kVar.c(i5, 1))) {
                kVar.k(i5);
                i5--;
                e6--;
                z5 = true;
            }
            i5++;
        }
        return z5;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.c.e();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        k kVar = this.c;
        int e6 = kVar.e();
        Object[] objArr = new Object[e6];
        for (int i5 = 0; i5 < e6; i5++) {
            objArr[i5] = kVar.c(i5, 1);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.c.r(1, objArr);
    }
}
