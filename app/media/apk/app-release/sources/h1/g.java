package h1;

import java.util.Iterator;
import java.util.ListIterator;
import m2.d0;
/* loaded from: classes.dex */
public final class g extends h {

    /* renamed from: e  reason: collision with root package name */
    public final transient int f1382e;

    /* renamed from: f  reason: collision with root package name */
    public final transient int f1383f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ h f1384g;

    public g(h hVar, int i5, int i6) {
        this.f1384g = hVar;
        this.f1382e = i5;
        this.f1383f = i6;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        d0.h(i5, this.f1383f);
        return this.f1384g.get(i5 + this.f1382e);
    }

    @Override // h1.d
    public final Object[] h() {
        return this.f1384g.h();
    }

    @Override // h1.d
    public final int i() {
        return this.f1384g.j() + this.f1382e + this.f1383f;
    }

    @Override // h1.h, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // h1.d
    public final int j() {
        return this.f1384g.j() + this.f1382e;
    }

    @Override // h1.d
    public final boolean k() {
        return true;
    }

    @Override // h1.h, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // h1.h, java.util.List
    /* renamed from: n */
    public final h subList(int i5, int i6) {
        d0.l(i5, i6, this.f1383f);
        int i7 = this.f1382e;
        return this.f1384g.subList(i5 + i7, i6 + i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f1383f;
    }

    @Override // h1.h, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i5) {
        return listIterator(i5);
    }
}
