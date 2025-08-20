package h1;

import java.util.Arrays;
import java.util.Objects;
import java.util.Set;
import m2.d0;
import q.c0;
/* loaded from: classes.dex */
public abstract class k extends d implements Set {

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ int f1390e = 0;

    /* renamed from: d  reason: collision with root package name */
    public transient h f1391d;

    public static int l(int i5) {
        int max = Math.max(i5, 2);
        if (max >= 751619276) {
            d0.d("collection too large", max < 1073741824);
            return 1073741824;
        }
        int highestOneBit = Integer.highestOneBit(max - 1) << 1;
        while (highestOneBit * 0.7d < max) {
            highestOneBit <<= 1;
        }
        return highestOneBit;
    }

    public static k m(int i5, Object... objArr) {
        if (i5 != 0) {
            if (i5 != 1) {
                int l5 = l(i5);
                Object[] objArr2 = new Object[l5];
                int i6 = l5 - 1;
                int i7 = 0;
                int i8 = 0;
                for (int i9 = 0; i9 < i5; i9++) {
                    Object obj = objArr[i9];
                    if (obj != null) {
                        int hashCode = obj.hashCode();
                        int Q = t0.a.Q(hashCode);
                        while (true) {
                            int i10 = Q & i6;
                            Object obj2 = objArr2[i10];
                            if (obj2 == null) {
                                objArr[i8] = obj;
                                objArr2[i10] = obj;
                                i7 += hashCode;
                                i8++;
                                break;
                            } else if (obj2.equals(obj)) {
                                break;
                            } else {
                                Q++;
                            }
                        }
                    } else {
                        throw new NullPointerException(c0.c("at index ", i9));
                    }
                }
                Arrays.fill(objArr, i8, i5, (Object) null);
                if (i8 == 1) {
                    Object obj3 = objArr[0];
                    Objects.requireNonNull(obj3);
                    return new t(obj3);
                } else if (l(i8) < l5 / 2) {
                    return m(i8, objArr);
                } else {
                    int length = objArr.length;
                    if (i8 < (length >> 1) + (length >> 2)) {
                        objArr = Arrays.copyOf(objArr, i8);
                    }
                    return new s(i7, i6, i8, objArr, objArr2);
                }
            }
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new t(obj4);
        }
        return s.f1411l;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof k) && (this instanceof s)) {
            k kVar = (k) obj;
            kVar.getClass();
            if ((kVar instanceof s) && hashCode() != obj.hashCode()) {
                return false;
            }
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    if (containsAll(set)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // h1.d
    public h f() {
        h hVar = this.f1391d;
        if (hVar == null) {
            h n5 = n();
            this.f1391d = n5;
            return n5;
        }
        return hVar;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int i5;
        int i6 = 0;
        for (Object obj : this) {
            if (obj != null) {
                i5 = obj.hashCode();
            } else {
                i5 = 0;
            }
            i6 = ~(~(i6 + i5));
        }
        return i6;
    }

    public h n() {
        Object[] array = toArray(d.c);
        f fVar = h.f1385d;
        return h.l(array.length, array);
    }
}
