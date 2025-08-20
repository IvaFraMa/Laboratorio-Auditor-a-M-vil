package h1;

import java.util.Iterator;
/* loaded from: classes.dex */
public final class s extends k {

    /* renamed from: k  reason: collision with root package name */
    public static final Object[] f1410k = null;

    /* renamed from: l  reason: collision with root package name */
    public static final s f1411l;

    /* renamed from: f  reason: collision with root package name */
    public final transient Object[] f1412f;

    /* renamed from: g  reason: collision with root package name */
    public final transient int f1413g;

    /* renamed from: h  reason: collision with root package name */
    public final transient Object[] f1414h;

    /* renamed from: i  reason: collision with root package name */
    public final transient int f1415i;

    /* renamed from: j  reason: collision with root package name */
    public final transient int f1416j;

    static {
        Object[] objArr = new Object[0];
        f1411l = new s(0, 0, 0, objArr, objArr);
    }

    public s(int i5, int i6, int i7, Object[] objArr, Object[] objArr2) {
        this.f1412f = objArr;
        this.f1413g = i5;
        this.f1414h = objArr2;
        this.f1415i = i6;
        this.f1416j = i7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f1414h;
            if (objArr.length != 0) {
                int Q = t0.a.Q(obj.hashCode());
                while (true) {
                    int i5 = Q & this.f1415i;
                    Object obj2 = objArr[i5];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    Q = i5 + 1;
                }
            }
        }
        return false;
    }

    @Override // h1.d
    public final int g(int i5, Object[] objArr) {
        Object[] objArr2 = this.f1412f;
        int i6 = this.f1416j;
        System.arraycopy(objArr2, 0, objArr, i5, i6);
        return i5 + i6;
    }

    @Override // h1.d
    public final Object[] h() {
        return this.f1412f;
    }

    @Override // h1.k, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f1413g;
    }

    @Override // h1.d
    public final int i() {
        return this.f1416j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return f().listIterator(0);
    }

    @Override // h1.d
    public final int j() {
        return 0;
    }

    @Override // h1.d
    public final boolean k() {
        return false;
    }

    @Override // h1.k
    public final h n() {
        return h.l(this.f1416j, this.f1412f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f1416j;
    }
}
