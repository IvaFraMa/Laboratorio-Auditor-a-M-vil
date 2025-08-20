package h1;

import java.util.Iterator;
import q.c0;
/* loaded from: classes.dex */
public final class t extends k {

    /* renamed from: f  reason: collision with root package name */
    public final transient Object f1417f;

    public t(Object obj) {
        this.f1417f = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f1417f.equals(obj);
    }

    @Override // h1.k, h1.d
    public final h f() {
        Object[] objArr = {this.f1417f};
        f fVar = h.f1385d;
        for (int i5 = 0; i5 < 1; i5++) {
            if (objArr[i5] == null) {
                throw new NullPointerException(c0.c("at index ", i5));
            }
        }
        return h.l(1, objArr);
    }

    @Override // h1.d
    public final int g(int i5, Object[] objArr) {
        objArr[i5] = this.f1417f;
        return i5 + 1;
    }

    @Override // h1.k, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f1417f.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new l(this.f1417f);
    }

    @Override // h1.d
    public final boolean k() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.f1417f.toString() + ']';
    }
}
