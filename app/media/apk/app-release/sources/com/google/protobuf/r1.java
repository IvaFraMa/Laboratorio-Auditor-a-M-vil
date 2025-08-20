package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
/* loaded from: classes.dex */
public final class r1 extends c implements RandomAccess {

    /* renamed from: f  reason: collision with root package name */
    public static final r1 f765f = new r1(new Object[0], 0, false);

    /* renamed from: d  reason: collision with root package name */
    public Object[] f766d;

    /* renamed from: e  reason: collision with root package name */
    public int f767e;

    public r1(Object[] objArr, int i5, boolean z5) {
        super(z5);
        this.f766d = objArr;
        this.f767e = i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        int i6;
        f();
        if (i5 < 0 || i5 > (i6 = this.f767e)) {
            StringBuilder p = a2.l.p("Index:", i5, ", Size:");
            p.append(this.f767e);
            throw new IndexOutOfBoundsException(p.toString());
        }
        Object[] objArr = this.f766d;
        if (i6 < objArr.length) {
            System.arraycopy(objArr, i5, objArr, i5 + 1, i6 - i5);
        } else {
            Object[] objArr2 = new Object[((i6 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i5);
            System.arraycopy(this.f766d, i5, objArr2, i5 + 1, this.f767e - i5);
            this.f766d = objArr2;
        }
        this.f766d[i5] = obj;
        this.f767e++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.n0
    public final n0 c(int i5) {
        if (i5 >= this.f767e) {
            return new r1(Arrays.copyOf(this.f766d, i5), this.f767e, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        h(i5);
        return this.f766d[i5];
    }

    public final void h(int i5) {
        if (i5 >= 0 && i5 < this.f767e) {
            return;
        }
        StringBuilder p = a2.l.p("Index:", i5, ", Size:");
        p.append(this.f767e);
        throw new IndexOutOfBoundsException(p.toString());
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public final Object remove(int i5) {
        int i6;
        f();
        h(i5);
        Object[] objArr = this.f766d;
        Object obj = objArr[i5];
        if (i5 < this.f767e - 1) {
            System.arraycopy(objArr, i5 + 1, objArr, i5, (i6 - i5) - 1);
        }
        this.f767e--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        f();
        h(i5);
        Object[] objArr = this.f766d;
        Object obj2 = objArr[i5];
        objArr[i5] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f767e;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        f();
        int i5 = this.f767e;
        Object[] objArr = this.f766d;
        if (i5 == objArr.length) {
            this.f766d = Arrays.copyOf(objArr, ((i5 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f766d;
        int i6 = this.f767e;
        this.f767e = i6 + 1;
        objArr2[i6] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
