package h4;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import v3.x0;
/* loaded from: classes.dex */
public final class g extends e {

    /* renamed from: f  reason: collision with root package name */
    public static final Object[] f1425f = new Object[0];
    public int c;

    /* renamed from: d  reason: collision with root package name */
    public Object[] f1426d = f1425f;

    /* renamed from: e  reason: collision with root package name */
    public int f1427e;

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        int i6;
        x0.c(i5, this.f1427e);
        int i7 = this.f1427e;
        if (i5 == i7) {
            addLast(obj);
        } else if (i5 == 0) {
            addFirst(obj);
        } else {
            g(i7 + 1);
            int i8 = i(this.c + i5);
            int i9 = this.f1427e;
            if (i5 < ((i9 + 1) >> 1)) {
                if (i8 == 0) {
                    Object[] objArr = this.f1426d;
                    i.g(objArr, "<this>");
                    i8 = objArr.length;
                }
                int i10 = i8 - 1;
                int i11 = this.c;
                if (i11 == 0) {
                    Object[] objArr2 = this.f1426d;
                    i.g(objArr2, "<this>");
                    i6 = objArr2.length - 1;
                } else {
                    i6 = i11 - 1;
                }
                int i12 = this.c;
                Object[] objArr3 = this.f1426d;
                if (i10 >= i12) {
                    objArr3[i6] = objArr3[i12];
                    h.a0(i12, i12 + 1, i10 + 1, objArr3, objArr3);
                } else {
                    h.a0(i12 - 1, i12, objArr3.length, objArr3, objArr3);
                    Object[] objArr4 = this.f1426d;
                    objArr4[objArr4.length - 1] = objArr4[0];
                    h.a0(0, 1, i10 + 1, objArr4, objArr4);
                }
                this.f1426d[i10] = obj;
                this.c = i6;
            } else {
                int i13 = i(this.c + i9);
                Object[] objArr5 = this.f1426d;
                if (i8 < i13) {
                    h.a0(i8 + 1, i8, i13, objArr5, objArr5);
                } else {
                    h.a0(1, 0, i13, objArr5, objArr5);
                    Object[] objArr6 = this.f1426d;
                    objArr6[0] = objArr6[objArr6.length - 1];
                    h.a0(i8 + 1, i8, objArr6.length - 1, objArr6, objArr6);
                }
                this.f1426d[i8] = obj;
            }
            this.f1427e++;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i5, Collection collection) {
        i.g(collection, "elements");
        x0.c(i5, this.f1427e);
        if (collection.isEmpty()) {
            return false;
        }
        int i6 = this.f1427e;
        if (i5 == i6) {
            return addAll(collection);
        }
        g(collection.size() + i6);
        int i7 = i(this.c + this.f1427e);
        int i8 = i(this.c + i5);
        int size = collection.size();
        if (i5 < ((this.f1427e + 1) >> 1)) {
            int i9 = this.c;
            int i10 = i9 - size;
            if (i8 < i9) {
                Object[] objArr = this.f1426d;
                h.a0(i10, i9, objArr.length, objArr, objArr);
                Object[] objArr2 = this.f1426d;
                if (size >= i8) {
                    h.a0(objArr2.length - size, 0, i8, objArr2, objArr2);
                } else {
                    h.a0(objArr2.length - size, 0, size, objArr2, objArr2);
                    Object[] objArr3 = this.f1426d;
                    h.a0(0, size, i8, objArr3, objArr3);
                }
            } else if (i10 >= 0) {
                Object[] objArr4 = this.f1426d;
                h.a0(i10, i9, i8, objArr4, objArr4);
            } else {
                Object[] objArr5 = this.f1426d;
                i10 += objArr5.length;
                int i11 = i8 - i9;
                int length = objArr5.length - i10;
                if (length >= i11) {
                    h.a0(i10, i9, i8, objArr5, objArr5);
                } else {
                    h.a0(i10, i9, i9 + length, objArr5, objArr5);
                    Object[] objArr6 = this.f1426d;
                    h.a0(0, this.c + length, i8, objArr6, objArr6);
                }
            }
            this.c = i10;
            i8 -= size;
            if (i8 < 0) {
                i8 += this.f1426d.length;
            }
        } else {
            int i12 = i8 + size;
            if (i8 < i7) {
                int i13 = size + i7;
                Object[] objArr7 = this.f1426d;
                if (i13 > objArr7.length) {
                    if (i12 >= objArr7.length) {
                        i12 -= objArr7.length;
                    } else {
                        int length2 = i7 - (i13 - objArr7.length);
                        h.a0(0, length2, i7, objArr7, objArr7);
                        Object[] objArr8 = this.f1426d;
                        h.a0(i12, i8, length2, objArr8, objArr8);
                    }
                }
                h.a0(i12, i8, i7, objArr7, objArr7);
            } else {
                Object[] objArr9 = this.f1426d;
                h.a0(size, 0, i7, objArr9, objArr9);
                Object[] objArr10 = this.f1426d;
                if (i12 >= objArr10.length) {
                    h.a0(i12 - objArr10.length, i8, objArr10.length, objArr10, objArr10);
                } else {
                    h.a0(0, objArr10.length - size, objArr10.length, objArr10, objArr10);
                    Object[] objArr11 = this.f1426d;
                    h.a0(i12, i8, objArr11.length - size, objArr11, objArr11);
                }
            }
        }
        f(i8, collection);
        return true;
    }

    public final void addFirst(Object obj) {
        g(this.f1427e + 1);
        int i5 = this.c;
        if (i5 == 0) {
            Object[] objArr = this.f1426d;
            i.g(objArr, "<this>");
            i5 = objArr.length;
        }
        int i6 = i5 - 1;
        this.c = i6;
        this.f1426d[i6] = obj;
        this.f1427e++;
    }

    public final void addLast(Object obj) {
        g(this.f1427e + 1);
        this.f1426d[i(this.c + this.f1427e)] = obj;
        this.f1427e++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int i5 = i(this.c + this.f1427e);
        int i6 = this.c;
        if (i6 < i5) {
            Object[] objArr = this.f1426d;
            i.g(objArr, "<this>");
            Arrays.fill(objArr, i6, i5, (Object) null);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f1426d;
            Arrays.fill(objArr2, this.c, objArr2.length, (Object) null);
            Object[] objArr3 = this.f1426d;
            i.g(objArr3, "<this>");
            Arrays.fill(objArr3, 0, i5, (Object) null);
        }
        this.c = 0;
        this.f1427e = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void f(int i5, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f1426d.length;
        while (i5 < length && it.hasNext()) {
            this.f1426d[i5] = it.next();
            i5++;
        }
        int i6 = this.c;
        for (int i7 = 0; i7 < i6 && it.hasNext(); i7++) {
            this.f1426d[i7] = it.next();
        }
        this.f1427e = collection.size() + this.f1427e;
    }

    public final void g(int i5) {
        if (i5 >= 0) {
            Object[] objArr = this.f1426d;
            if (i5 <= objArr.length) {
                return;
            }
            if (objArr == f1425f) {
                if (i5 < 10) {
                    i5 = 10;
                }
                this.f1426d = new Object[i5];
                return;
            }
            int length = objArr.length;
            int i6 = length + (length >> 1);
            if (i6 - i5 < 0) {
                i6 = i5;
            }
            if (i6 - 2147483639 > 0) {
                if (i5 > 2147483639) {
                    i6 = Integer.MAX_VALUE;
                } else {
                    i6 = 2147483639;
                }
            }
            Object[] objArr2 = new Object[i6];
            h.a0(0, this.c, objArr.length, objArr, objArr2);
            Object[] objArr3 = this.f1426d;
            int length2 = objArr3.length;
            int i7 = this.c;
            h.a0(length2 - i7, 0, i7, objArr3, objArr2);
            this.c = 0;
            this.f1426d = objArr2;
            return;
        }
        throw new IllegalStateException("Deque is too big.");
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        x0.b(i5, this.f1427e);
        return this.f1426d[i(this.c + i5)];
    }

    public final int h(int i5) {
        Object[] objArr = this.f1426d;
        i.g(objArr, "<this>");
        if (i5 == objArr.length - 1) {
            return 0;
        }
        return i5 + 1;
    }

    public final int i(int i5) {
        Object[] objArr = this.f1426d;
        return i5 >= objArr.length ? i5 - objArr.length : i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i5 = i(this.c + this.f1427e);
        int i6 = this.c;
        if (i6 < i5) {
            while (i6 < i5) {
                if (!i.b(obj, this.f1426d[i6])) {
                    i6++;
                }
            }
            return -1;
        } else if (i6 >= i5) {
            int length = this.f1426d.length;
            while (true) {
                if (i6 < length) {
                    if (i.b(obj, this.f1426d[i6])) {
                        break;
                    }
                    i6++;
                } else {
                    for (int i7 = 0; i7 < i5; i7++) {
                        if (i.b(obj, this.f1426d[i7])) {
                            i6 = i7 + this.f1426d.length;
                        }
                    }
                    return -1;
                }
            }
        } else {
            return -1;
        }
        return i6 - this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f1427e == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i5 = i(this.c + this.f1427e);
        int i6 = this.c;
        if (i6 < i5) {
            length = i5 - 1;
            if (i6 <= length) {
                while (!i.b(obj, this.f1426d[length])) {
                    if (length != i6) {
                        length--;
                    }
                }
                return length - this.c;
            }
            return -1;
        }
        if (i6 > i5) {
            int i7 = i5 - 1;
            while (true) {
                if (-1 < i7) {
                    if (i.b(obj, this.f1426d[i7])) {
                        length = i7 + this.f1426d.length;
                        break;
                    }
                    i7--;
                } else {
                    Object[] objArr = this.f1426d;
                    i.g(objArr, "<this>");
                    length = objArr.length - 1;
                    int i8 = this.c;
                    if (i8 <= length) {
                        while (!i.b(obj, this.f1426d[length])) {
                            if (length != i8) {
                                length--;
                            }
                        }
                    }
                }
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int i5;
        i.g(collection, "elements");
        boolean z5 = false;
        z5 = false;
        z5 = false;
        if (!isEmpty() && this.f1426d.length != 0) {
            int i6 = i(this.c + this.f1427e);
            int i7 = this.c;
            if (i7 < i6) {
                i5 = i7;
                while (i7 < i6) {
                    Object obj = this.f1426d[i7];
                    if (!collection.contains(obj)) {
                        this.f1426d[i5] = obj;
                        i5++;
                    } else {
                        z5 = true;
                    }
                    i7++;
                }
                Object[] objArr = this.f1426d;
                i.g(objArr, "<this>");
                Arrays.fill(objArr, i5, i6, (Object) null);
            } else {
                int length = this.f1426d.length;
                int i8 = i7;
                boolean z6 = false;
                while (i7 < length) {
                    Object[] objArr2 = this.f1426d;
                    Object obj2 = objArr2[i7];
                    objArr2[i7] = null;
                    if (!collection.contains(obj2)) {
                        this.f1426d[i8] = obj2;
                        i8++;
                    } else {
                        z6 = true;
                    }
                    i7++;
                }
                i5 = i(i8);
                for (int i9 = 0; i9 < i6; i9++) {
                    Object[] objArr3 = this.f1426d;
                    Object obj3 = objArr3[i9];
                    objArr3[i9] = null;
                    if (!collection.contains(obj3)) {
                        this.f1426d[i5] = obj3;
                        i5 = h(i5);
                    } else {
                        z6 = true;
                    }
                }
                z5 = z6;
            }
            if (z5) {
                int i10 = i5 - this.c;
                if (i10 < 0) {
                    i10 += this.f1426d.length;
                }
                this.f1427e = i10;
            }
        }
        return z5;
    }

    public final Object removeFirst() {
        if (!isEmpty()) {
            Object[] objArr = this.f1426d;
            int i5 = this.c;
            Object obj = objArr[i5];
            objArr[i5] = null;
            this.c = h(i5);
            this.f1427e--;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final Object removeLast() {
        if (!isEmpty()) {
            int i5 = i((size() - 1) + this.c);
            Object[] objArr = this.f1426d;
            Object obj = objArr[i5];
            objArr[i5] = null;
            this.f1427e--;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int i5;
        i.g(collection, "elements");
        boolean z5 = false;
        z5 = false;
        z5 = false;
        if (!isEmpty() && this.f1426d.length != 0) {
            int i6 = i(this.c + this.f1427e);
            int i7 = this.c;
            if (i7 < i6) {
                i5 = i7;
                while (i7 < i6) {
                    Object obj = this.f1426d[i7];
                    if (collection.contains(obj)) {
                        this.f1426d[i5] = obj;
                        i5++;
                    } else {
                        z5 = true;
                    }
                    i7++;
                }
                Object[] objArr = this.f1426d;
                i.g(objArr, "<this>");
                Arrays.fill(objArr, i5, i6, (Object) null);
            } else {
                int length = this.f1426d.length;
                int i8 = i7;
                boolean z6 = false;
                while (i7 < length) {
                    Object[] objArr2 = this.f1426d;
                    Object obj2 = objArr2[i7];
                    objArr2[i7] = null;
                    if (collection.contains(obj2)) {
                        this.f1426d[i8] = obj2;
                        i8++;
                    } else {
                        z6 = true;
                    }
                    i7++;
                }
                i5 = i(i8);
                for (int i9 = 0; i9 < i6; i9++) {
                    Object[] objArr3 = this.f1426d;
                    Object obj3 = objArr3[i9];
                    objArr3[i9] = null;
                    if (collection.contains(obj3)) {
                        this.f1426d[i5] = obj3;
                        i5 = h(i5);
                    } else {
                        z6 = true;
                    }
                }
                z5 = z6;
            }
            if (z5) {
                int i10 = i5 - this.c;
                if (i10 < 0) {
                    i10 += this.f1426d.length;
                }
                this.f1427e = i10;
            }
        }
        return z5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        x0.b(i5, this.f1427e);
        int i6 = i(this.c + i5);
        Object[] objArr = this.f1426d;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[this.f1427e]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        i.g(objArr, "array");
        int length = objArr.length;
        int i5 = this.f1427e;
        if (length < i5) {
            Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), i5);
            i.e(newInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) newInstance;
        }
        int i6 = i(this.c + this.f1427e);
        int i7 = this.c;
        if (i7 < i6) {
            h.a0(0, i7, i6, this.f1426d, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f1426d;
            h.a0(0, this.c, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.f1426d;
            h.a0(objArr3.length - this.c, 0, i6, objArr3, objArr);
        }
        int i8 = this.f1427e;
        if (i8 < objArr.length) {
            objArr[i8] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        i.g(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        g(collection.size() + this.f1427e);
        f(i(this.c + this.f1427e), collection);
        return true;
    }
}
