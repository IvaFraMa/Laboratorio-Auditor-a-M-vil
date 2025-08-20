package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
/* loaded from: classes.dex */
public final class t0 extends c implements u0, RandomAccess {

    /* renamed from: d  reason: collision with root package name */
    public final List f790d;

    static {
        new t0();
    }

    public t0() {
        super(false);
        this.f790d = Collections.emptyList();
    }

    @Override // com.google.protobuf.u0
    public final u0 a() {
        if (this.c) {
            return new k2(this);
        }
        return this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        f();
        this.f790d.add(i5, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public final boolean addAll(int i5, Collection collection) {
        f();
        if (collection instanceof u0) {
            collection = ((u0) collection).e();
        }
        boolean addAll = this.f790d.addAll(i5, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // com.google.protobuf.u0
    public final Object b(int i5) {
        return this.f790d.get(i5);
    }

    @Override // com.google.protobuf.n0
    public final n0 c(int i5) {
        List list = this.f790d;
        if (i5 >= list.size()) {
            ArrayList arrayList = new ArrayList(i5);
            arrayList.addAll(list);
            return new t0(arrayList);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        f();
        this.f790d.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.u0
    public final void d(n nVar) {
        f();
        this.f790d.add(nVar);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.u0
    public final List e() {
        return Collections.unmodifiableList(this.f790d);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        String str;
        List list = this.f790d;
        Object obj = list.get(i5);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            nVar.getClass();
            Charset charset = o0.f724a;
            if (nVar.size() == 0) {
                str = "";
            } else {
                str = nVar.v(charset);
            }
            if (nVar.p()) {
                list.set(i5, str);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, o0.f724a);
            if (s2.f785a.W(0, 0, bArr.length, bArr) == 0) {
                list.set(i5, str);
            }
        }
        return str;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public final Object remove(int i5) {
        f();
        Object remove = this.f790d.remove(i5);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof n) {
            n nVar = (n) remove;
            nVar.getClass();
            Charset charset = o0.f724a;
            if (nVar.size() == 0) {
                return "";
            }
            return nVar.v(charset);
        }
        return new String((byte[]) remove, o0.f724a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        f();
        Object obj2 = this.f790d.set(i5, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof n) {
            n nVar = (n) obj2;
            nVar.getClass();
            Charset charset = o0.f724a;
            if (nVar.size() == 0) {
                return "";
            }
            return nVar.v(charset);
        }
        return new String((byte[]) obj2, o0.f724a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f790d.size();
    }

    public t0(int i5) {
        this(new ArrayList(i5));
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f790d.size(), collection);
    }

    public t0(ArrayList arrayList) {
        super(true);
        this.f790d = arrayList;
    }
}
