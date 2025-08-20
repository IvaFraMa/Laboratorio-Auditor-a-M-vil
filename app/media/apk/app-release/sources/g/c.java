package g;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
/* loaded from: classes.dex */
public final class c implements Collection, Set {

    /* renamed from: g  reason: collision with root package name */
    public static final int[] f1282g = new int[0];

    /* renamed from: h  reason: collision with root package name */
    public static final Object[] f1283h = new Object[0];

    /* renamed from: i  reason: collision with root package name */
    public static Object[] f1284i;

    /* renamed from: j  reason: collision with root package name */
    public static int f1285j;

    /* renamed from: k  reason: collision with root package name */
    public static Object[] f1286k;

    /* renamed from: l  reason: collision with root package name */
    public static int f1287l;
    public int[] c;

    /* renamed from: d  reason: collision with root package name */
    public Object[] f1288d;

    /* renamed from: e  reason: collision with root package name */
    public int f1289e;

    /* renamed from: f  reason: collision with root package name */
    public a f1290f;

    public c(int i5) {
        if (i5 == 0) {
            this.c = f1282g;
            this.f1288d = f1283h;
        } else {
            f(i5);
        }
        this.f1289e = 0;
    }

    public static void g(int[] iArr, Object[] objArr, int i5) {
        if (iArr.length == 8) {
            synchronized (c.class) {
                try {
                    if (f1287l < 10) {
                        objArr[0] = f1286k;
                        objArr[1] = iArr;
                        for (int i6 = i5 - 1; i6 >= 2; i6--) {
                            objArr[i6] = null;
                        }
                        f1286k = objArr;
                        f1287l++;
                    }
                } finally {
                }
            }
        } else if (iArr.length == 4) {
            synchronized (c.class) {
                try {
                    if (f1285j < 10) {
                        objArr[0] = f1284i;
                        objArr[1] = iArr;
                        for (int i7 = i5 - 1; i7 >= 2; i7--) {
                            objArr[i7] = null;
                        }
                        f1284i = objArr;
                        f1285j++;
                    }
                } finally {
                }
            }
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i5;
        int h5;
        if (obj == null) {
            h5 = i();
            i5 = 0;
        } else {
            int hashCode = obj.hashCode();
            i5 = hashCode;
            h5 = h(hashCode, obj);
        }
        if (h5 >= 0) {
            return false;
        }
        int i6 = ~h5;
        int i7 = this.f1289e;
        int[] iArr = this.c;
        if (i7 >= iArr.length) {
            int i8 = 8;
            if (i7 >= 8) {
                i8 = (i7 >> 1) + i7;
            } else if (i7 < 4) {
                i8 = 4;
            }
            Object[] objArr = this.f1288d;
            f(i8);
            int[] iArr2 = this.c;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f1288d, 0, objArr.length);
            }
            g(iArr, objArr, this.f1289e);
        }
        int i9 = this.f1289e;
        if (i6 < i9) {
            int[] iArr3 = this.c;
            int i10 = i6 + 1;
            System.arraycopy(iArr3, i6, iArr3, i10, i9 - i6);
            Object[] objArr2 = this.f1288d;
            System.arraycopy(objArr2, i6, objArr2, i10, this.f1289e - i6);
        }
        this.c[i6] = i5;
        this.f1288d[i6] = obj;
        this.f1289e++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int size = collection.size() + this.f1289e;
        int[] iArr = this.c;
        boolean z5 = false;
        if (iArr.length < size) {
            Object[] objArr = this.f1288d;
            f(size);
            int i5 = this.f1289e;
            if (i5 > 0) {
                System.arraycopy(iArr, 0, this.c, 0, i5);
                System.arraycopy(objArr, 0, this.f1288d, 0, this.f1289e);
            }
            g(iArr, objArr, this.f1289e);
        }
        for (Object obj : collection) {
            z5 |= add(obj);
        }
        return z5;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i5 = this.f1289e;
        if (i5 != 0) {
            g(this.c, this.f1288d, i5);
            this.c = f1282g;
            this.f1288d = f1283h;
            this.f1289e = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        for (Object obj : collection) {
            if (!contains(obj)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.f1289e != set.size()) {
                return false;
            }
            for (int i5 = 0; i5 < this.f1289e; i5++) {
                try {
                    if (!set.contains(this.f1288d[i5])) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public final void f(int i5) {
        if (i5 == 8) {
            synchronized (c.class) {
                try {
                    Object[] objArr = f1286k;
                    if (objArr != null) {
                        this.f1288d = objArr;
                        f1286k = (Object[]) objArr[0];
                        this.c = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f1287l--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i5 == 4) {
            synchronized (c.class) {
                try {
                    Object[] objArr2 = f1284i;
                    if (objArr2 != null) {
                        this.f1288d = objArr2;
                        f1284i = (Object[]) objArr2[0];
                        this.c = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f1285j--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.c = new int[i5];
        this.f1288d = new Object[i5];
    }

    public final int h(int i5, Object obj) {
        int i6 = this.f1289e;
        if (i6 == 0) {
            return -1;
        }
        int a6 = d.a(this.c, i6, i5);
        if (a6 >= 0 && !obj.equals(this.f1288d[a6])) {
            int i7 = a6 + 1;
            while (i7 < i6 && this.c[i7] == i5) {
                if (obj.equals(this.f1288d[i7])) {
                    return i7;
                }
                i7++;
            }
            for (int i8 = a6 - 1; i8 >= 0 && this.c[i8] == i5; i8--) {
                if (obj.equals(this.f1288d[i8])) {
                    return i8;
                }
            }
            return ~i7;
        }
        return a6;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.c;
        int i5 = this.f1289e;
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            i6 += iArr[i7];
        }
        return i6;
    }

    public final int i() {
        int i5 = this.f1289e;
        if (i5 == 0) {
            return -1;
        }
        int a6 = d.a(this.c, i5, 0);
        if (a6 >= 0 && this.f1288d[a6] != null) {
            int i6 = a6 + 1;
            while (i6 < i5 && this.c[i6] == 0) {
                if (this.f1288d[i6] == null) {
                    return i6;
                }
                i6++;
            }
            for (int i7 = a6 - 1; i7 >= 0 && this.c[i7] == 0; i7--) {
                if (this.f1288d[i7] == null) {
                    return i7;
                }
            }
            return ~i6;
        }
        return a6;
    }

    public final int indexOf(Object obj) {
        return obj == null ? i() : h(obj.hashCode(), obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f1289e <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        if (this.f1290f == null) {
            this.f1290f = new a(1, this);
        }
        a aVar = this.f1290f;
        if (((h) aVar.f1308b) == null) {
            aVar.f1308b = new h(aVar, 1);
        }
        return ((h) aVar.f1308b).iterator();
    }

    public final void j(int i5) {
        Object[] objArr = this.f1288d;
        Object obj = objArr[i5];
        int i6 = this.f1289e;
        if (i6 <= 1) {
            g(this.c, objArr, i6);
            this.c = f1282g;
            this.f1288d = f1283h;
            this.f1289e = 0;
            return;
        }
        int[] iArr = this.c;
        if (iArr.length <= 8 || i6 >= iArr.length / 3) {
            int i7 = i6 - 1;
            this.f1289e = i7;
            if (i5 < i7) {
                int i8 = i5 + 1;
                System.arraycopy(iArr, i8, iArr, i5, i7 - i5);
                Object[] objArr2 = this.f1288d;
                System.arraycopy(objArr2, i8, objArr2, i5, this.f1289e - i5);
            }
            this.f1288d[this.f1289e] = null;
            return;
        }
        f(i6 > 8 ? i6 + (i6 >> 1) : 8);
        this.f1289e--;
        if (i5 > 0) {
            System.arraycopy(iArr, 0, this.c, 0, i5);
            System.arraycopy(objArr, 0, this.f1288d, 0, i5);
        }
        int i9 = this.f1289e;
        if (i5 < i9) {
            int i10 = i5 + 1;
            System.arraycopy(iArr, i10, this.c, i5, i9 - i5);
            System.arraycopy(objArr, i10, this.f1288d, i5, this.f1289e - i5);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            j(indexOf);
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        boolean z5 = false;
        for (Object obj : collection) {
            z5 |= remove(obj);
        }
        return z5;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        boolean z5 = false;
        for (int i5 = this.f1289e - 1; i5 >= 0; i5--) {
            if (!collection.contains(this.f1288d[i5])) {
                j(i5);
                z5 = true;
            }
        }
        return z5;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f1289e;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        int i5 = this.f1289e;
        Object[] objArr = new Object[i5];
        System.arraycopy(this.f1288d, 0, objArr, 0, i5);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f1289e * 14);
        sb.append('{');
        for (int i5 = 0; i5 < this.f1289e; i5++) {
            if (i5 > 0) {
                sb.append(", ");
            }
            Object obj = this.f1288d[i5];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        if (objArr.length < this.f1289e) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f1289e);
        }
        System.arraycopy(this.f1288d, 0, objArr, 0, this.f1289e);
        int length = objArr.length;
        int i5 = this.f1289e;
        if (length > i5) {
            objArr[i5] = null;
        }
        return objArr;
    }
}
