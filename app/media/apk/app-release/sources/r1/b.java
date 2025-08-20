package r1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class b extends d {
    public final Object[] c;

    /* renamed from: d  reason: collision with root package name */
    public final Object[] f2605d;

    /* renamed from: e  reason: collision with root package name */
    public final Comparator f2606e;

    public b() {
        z1.c cVar = a2.i.f38d;
        this.c = new Object[0];
        this.f2605d = new Object[0];
        this.f2606e = cVar;
    }

    @Override // r1.d
    public final boolean f(Object obj) {
        return o(obj) != -1;
    }

    @Override // r1.d
    public final Object g(Object obj) {
        int o5 = o(obj);
        if (o5 != -1) {
            return this.f2605d[o5];
        }
        return null;
    }

    @Override // r1.d
    public final Comparator h() {
        return this.f2606e;
    }

    @Override // r1.d
    public final Object i() {
        Object[] objArr = this.c;
        if (objArr.length > 0) {
            return objArr[objArr.length - 1];
        }
        return null;
    }

    @Override // r1.d
    public final boolean isEmpty() {
        return this.c.length == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new a(this, 0);
    }

    @Override // r1.d
    public final Object j() {
        Object[] objArr = this.c;
        if (objArr.length > 0) {
            return objArr[0];
        }
        return null;
    }

    @Override // r1.d
    public final int k(a2.g gVar) {
        return o(gVar);
    }

    @Override // r1.d
    public final d l(Object obj, Object obj2) {
        int o5 = o(obj);
        Comparator comparator = this.f2606e;
        Object[] objArr = this.f2605d;
        Object[] objArr2 = this.c;
        if (o5 != -1) {
            if (objArr2[o5] == obj && objArr[o5] == obj2) {
                return this;
            }
            int length = objArr2.length;
            Object[] objArr3 = new Object[length];
            System.arraycopy(objArr2, 0, objArr3, 0, length);
            objArr3[o5] = obj;
            int length2 = objArr.length;
            Object[] objArr4 = new Object[length2];
            System.arraycopy(objArr, 0, objArr4, 0, length2);
            objArr4[o5] = obj2;
            return new b(comparator, objArr3, objArr4);
        } else if (objArr2.length > 25) {
            HashMap hashMap = new HashMap(objArr2.length + 1);
            for (int i5 = 0; i5 < objArr2.length; i5++) {
                hashMap.put(objArr2[i5], objArr[i5]);
            }
            hashMap.put(obj, obj2);
            return p.b(new ArrayList(hashMap.keySet()), hashMap, comparator);
        } else {
            int i6 = 0;
            while (i6 < objArr2.length && comparator.compare(objArr2[i6], obj) < 0) {
                i6++;
            }
            int length3 = objArr2.length + 1;
            Object[] objArr5 = new Object[length3];
            System.arraycopy(objArr2, 0, objArr5, 0, i6);
            objArr5[i6] = obj;
            int i7 = i6 + 1;
            System.arraycopy(objArr2, i6, objArr5, i7, (length3 - i6) - 1);
            int length4 = objArr.length + 1;
            Object[] objArr6 = new Object[length4];
            System.arraycopy(objArr, 0, objArr6, 0, i6);
            objArr6[i6] = obj2;
            System.arraycopy(objArr, i6, objArr6, i7, (length4 - i6) - 1);
            return new b(comparator, objArr5, objArr6);
        }
    }

    @Override // r1.d
    public final Iterator m(Object obj) {
        int i5 = 0;
        while (true) {
            Object[] objArr = this.c;
            if (i5 >= objArr.length || this.f2606e.compare(objArr[i5], obj) >= 0) {
                break;
            }
            i5++;
        }
        return new a(this, i5);
    }

    @Override // r1.d
    public final d n(Object obj) {
        int o5 = o(obj);
        if (o5 == -1) {
            return this;
        }
        Object[] objArr = this.c;
        int length = objArr.length - 1;
        Object[] objArr2 = new Object[length];
        System.arraycopy(objArr, 0, objArr2, 0, o5);
        int i5 = o5 + 1;
        System.arraycopy(objArr, i5, objArr2, o5, length - o5);
        Object[] objArr3 = this.f2605d;
        int length2 = objArr3.length - 1;
        Object[] objArr4 = new Object[length2];
        System.arraycopy(objArr3, 0, objArr4, 0, o5);
        System.arraycopy(objArr3, i5, objArr4, o5, length2 - o5);
        return new b(this.f2606e, objArr2, objArr4);
    }

    public final int o(Object obj) {
        int i5 = 0;
        for (Object obj2 : this.c) {
            if (this.f2606e.compare(obj, obj2) == 0) {
                return i5;
            }
            i5++;
        }
        return -1;
    }

    @Override // r1.d
    public final int size() {
        return this.c.length;
    }

    public b(Comparator comparator, Object[] objArr, Object[] objArr2) {
        this.c = objArr;
        this.f2605d = objArr2;
        this.f2606e = comparator;
    }
}
