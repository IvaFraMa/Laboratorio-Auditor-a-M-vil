package h1;

import java.util.Iterator;
/* loaded from: classes.dex */
public final class p extends k {

    /* renamed from: f  reason: collision with root package name */
    public final transient j f1401f;

    /* renamed from: g  reason: collision with root package name */
    public final transient h f1402g;

    public p(j jVar, q qVar) {
        this.f1401f = jVar;
        this.f1402g = qVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f1401f.get(obj) != null;
    }

    @Override // h1.k, h1.d
    public final h f() {
        return this.f1402g;
    }

    @Override // h1.d
    public final int g(int i5, Object[] objArr) {
        return this.f1402g.g(i5, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return this.f1402g.listIterator(0);
    }

    @Override // h1.d
    public final boolean k() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return ((r) this.f1401f).f1409h;
    }
}
