package g;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final class h implements Set {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ k f1303d;

    public /* synthetic */ h(k kVar, int i5) {
        this.c = i5;
        this.f1303d = kVar;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.c) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.c) {
            case 0:
                k kVar = this.f1303d;
                int e6 = kVar.e();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    kVar.j(entry.getKey(), entry.getValue());
                }
                if (e6 != kVar.e()) {
                    return true;
                }
                return false;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        int i5 = this.c;
        k kVar = this.f1303d;
        switch (i5) {
            case 0:
                kVar.b();
                return;
            default:
                kVar.b();
                return;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        int i5 = this.c;
        k kVar = this.f1303d;
        switch (i5) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                int f6 = kVar.f(entry.getKey());
                if (f6 < 0) {
                    return false;
                }
                Object c = kVar.c(f6, 1);
                Object value = entry.getValue();
                if (c != value && (c == null || !c.equals(value))) {
                    return false;
                }
                return true;
            default:
                if (kVar.f(obj) < 0) {
                    return false;
                }
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.c) {
            case 0:
                for (Object obj : collection) {
                    if (!contains(obj)) {
                        return false;
                    }
                }
                return true;
            default:
                b d6 = this.f1303d.d();
                for (Object obj2 : collection) {
                    if (!d6.containsKey(obj2)) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        switch (this.c) {
            case 0:
                return k.m(this, obj);
            default:
                return k.m(this, obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int i5 = this.c;
        k kVar = this.f1303d;
        switch (i5) {
            case 0:
                int i6 = 0;
                for (int e6 = kVar.e() - 1; e6 >= 0; e6--) {
                    Object c = kVar.c(e6, 0);
                    Object c6 = kVar.c(e6, 1);
                    if (c == null) {
                        hashCode = 0;
                    } else {
                        hashCode = c.hashCode();
                    }
                    if (c6 == null) {
                        hashCode2 = 0;
                    } else {
                        hashCode2 = c6.hashCode();
                    }
                    i6 += hashCode ^ hashCode2;
                }
                return i6;
            default:
                int i7 = 0;
                for (int e7 = kVar.e() - 1; e7 >= 0; e7--) {
                    Object c7 = kVar.c(e7, 0);
                    if (c7 == null) {
                        hashCode3 = 0;
                    } else {
                        hashCode3 = c7.hashCode();
                    }
                    i7 += hashCode3;
                }
                return i7;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        int i5 = this.c;
        k kVar = this.f1303d;
        switch (i5) {
            case 0:
                if (kVar.e() != 0) {
                    return false;
                }
                return true;
            default:
                if (kVar.e() != 0) {
                    return false;
                }
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i5 = this.c;
        k kVar = this.f1303d;
        switch (i5) {
            case 0:
                return new i(kVar);
            default:
                return new g(kVar, 0);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.c) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                k kVar = this.f1303d;
                int f6 = kVar.f(obj);
                if (f6 >= 0) {
                    kVar.k(f6);
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.c) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                b d6 = this.f1303d.d();
                int i5 = d6.f1314e;
                for (Object obj : collection) {
                    d6.remove(obj);
                }
                if (i5 != d6.f1314e) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.c) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                return k.o(this.f1303d.d(), collection);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        int i5 = this.c;
        k kVar = this.f1303d;
        switch (i5) {
            case 0:
                return kVar.e();
            default:
                return kVar.e();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        switch (this.c) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                k kVar = this.f1303d;
                int e6 = kVar.e();
                Object[] objArr = new Object[e6];
                for (int i5 = 0; i5 < e6; i5++) {
                    objArr[i5] = kVar.c(i5, 0);
                }
                return objArr;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.c) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                return this.f1303d.r(0, objArr);
        }
    }
}
