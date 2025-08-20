package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* loaded from: classes.dex */
public final class k0 extends c implements m0, RandomAccess, p1 {

    /* renamed from: f  reason: collision with root package name */
    public static final k0 f703f = new k0(new int[0], 0, false);

    /* renamed from: d  reason: collision with root package name */
    public int[] f704d;

    /* renamed from: e  reason: collision with root package name */
    public int f705e;

    public k0(int[] iArr, int i5, boolean z5) {
        super(z5);
        this.f704d = iArr;
        this.f705e = i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        int i6;
        int intValue = ((Integer) obj).intValue();
        f();
        if (i5 < 0 || i5 > (i6 = this.f705e)) {
            StringBuilder p = a2.l.p("Index:", i5, ", Size:");
            p.append(this.f705e);
            throw new IndexOutOfBoundsException(p.toString());
        }
        int[] iArr = this.f704d;
        if (i6 < iArr.length) {
            System.arraycopy(iArr, i5, iArr, i5 + 1, i6 - i5);
        } else {
            int[] iArr2 = new int[((i6 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i5);
            System.arraycopy(this.f704d, i5, iArr2, i5 + 1, this.f705e - i5);
            this.f704d = iArr2;
        }
        this.f704d[i5] = intValue;
        this.f705e++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        f();
        Charset charset = o0.f724a;
        collection.getClass();
        if (!(collection instanceof k0)) {
            return super.addAll(collection);
        }
        k0 k0Var = (k0) collection;
        int i5 = k0Var.f705e;
        if (i5 == 0) {
            return false;
        }
        int i6 = this.f705e;
        if (Integer.MAX_VALUE - i6 >= i5) {
            int i7 = i6 + i5;
            int[] iArr = this.f704d;
            if (i7 > iArr.length) {
                this.f704d = Arrays.copyOf(iArr, i7);
            }
            System.arraycopy(k0Var.f704d, 0, this.f704d, this.f705e, k0Var.f705e);
            this.f705e = i7;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // com.google.protobuf.n0
    public final n0 c(int i5) {
        if (i5 >= this.f705e) {
            return new k0(Arrays.copyOf(this.f704d, i5), this.f705e, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k0) {
            k0 k0Var = (k0) obj;
            if (this.f705e != k0Var.f705e) {
                return false;
            }
            int[] iArr = k0Var.f704d;
            for (int i5 = 0; i5 < this.f705e; i5++) {
                if (this.f704d[i5] != iArr[i5]) {
                    return false;
                }
            }
            return true;
        }
        return super.equals(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        i(i5);
        return Integer.valueOf(this.f704d[i5]);
    }

    public final void h(int i5) {
        f();
        int i6 = this.f705e;
        int[] iArr = this.f704d;
        if (i6 == iArr.length) {
            int[] iArr2 = new int[((i6 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i6);
            this.f704d = iArr2;
        }
        int[] iArr3 = this.f704d;
        int i7 = this.f705e;
        this.f705e = i7 + 1;
        iArr3[i7] = i5;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i5 = 1;
        for (int i6 = 0; i6 < this.f705e; i6++) {
            i5 = (i5 * 31) + this.f704d[i6];
        }
        return i5;
    }

    public final void i(int i5) {
        if (i5 >= 0 && i5 < this.f705e) {
            return;
        }
        StringBuilder p = a2.l.p("Index:", i5, ", Size:");
        p.append(this.f705e);
        throw new IndexOutOfBoundsException(p.toString());
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i5 = this.f705e;
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.f704d[i6] == intValue) {
                return i6;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public final Object remove(int i5) {
        int i6;
        f();
        i(i5);
        int[] iArr = this.f704d;
        int i7 = iArr[i5];
        if (i5 < this.f705e - 1) {
            System.arraycopy(iArr, i5 + 1, iArr, i5, (i6 - i5) - 1);
        }
        this.f705e--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i7);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i5, int i6) {
        f();
        if (i6 < i5) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f704d;
        System.arraycopy(iArr, i6, iArr, i5, this.f705e - i6);
        this.f705e -= i6 - i5;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        int intValue = ((Integer) obj).intValue();
        f();
        i(i5);
        int[] iArr = this.f704d;
        int i6 = iArr[i5];
        iArr[i5] = intValue;
        return Integer.valueOf(i6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f705e;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        h(((Integer) obj).intValue());
        return true;
    }
}
