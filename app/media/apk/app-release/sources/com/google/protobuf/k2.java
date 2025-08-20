package com.google.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
/* loaded from: classes.dex */
public final class k2 extends AbstractList implements u0, RandomAccess {
    public final u0 c;

    public k2(u0 u0Var) {
        this.c = u0Var;
    }

    @Override // com.google.protobuf.u0
    public final u0 a() {
        return this;
    }

    @Override // com.google.protobuf.u0
    public final Object b(int i5) {
        return this.c.b(i5);
    }

    @Override // com.google.protobuf.u0
    public final void d(n nVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.u0
    public final List e() {
        return this.c.e();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        return (String) this.c.get(i5);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new u1.f1(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i5) {
        return new j2(this, i5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}
