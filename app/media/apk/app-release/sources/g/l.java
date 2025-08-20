package g;

import java.util.ConcurrentModificationException;
import java.util.Map;
/* loaded from: classes.dex */
public class l {

    /* renamed from: f  reason: collision with root package name */
    public static Object[] f1309f;

    /* renamed from: g  reason: collision with root package name */
    public static int f1310g;

    /* renamed from: h  reason: collision with root package name */
    public static Object[] f1311h;

    /* renamed from: i  reason: collision with root package name */
    public static int f1312i;
    public int[] c = d.f1291a;

    /* renamed from: d  reason: collision with root package name */
    public Object[] f1313d = d.f1292b;

    /* renamed from: e  reason: collision with root package name */
    public int f1314e = 0;

    public static void b(int[] iArr, Object[] objArr, int i5) {
        if (iArr.length == 8) {
            synchronized (l.class) {
                try {
                    if (f1312i < 10) {
                        objArr[0] = f1311h;
                        objArr[1] = iArr;
                        for (int i6 = (i5 << 1) - 1; i6 >= 2; i6--) {
                            objArr[i6] = null;
                        }
                        f1311h = objArr;
                        f1312i++;
                    }
                } finally {
                }
            }
        } else if (iArr.length == 4) {
            synchronized (l.class) {
                try {
                    if (f1310g < 10) {
                        objArr[0] = f1309f;
                        objArr[1] = iArr;
                        for (int i7 = (i5 << 1) - 1; i7 >= 2; i7--) {
                            objArr[i7] = null;
                        }
                        f1309f = objArr;
                        f1310g++;
                    }
                } finally {
                }
            }
        }
    }

    public final void a(int i5) {
        if (i5 == 8) {
            synchronized (l.class) {
                try {
                    Object[] objArr = f1311h;
                    if (objArr != null) {
                        this.f1313d = objArr;
                        f1311h = (Object[]) objArr[0];
                        this.c = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f1312i--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i5 == 4) {
            synchronized (l.class) {
                try {
                    Object[] objArr2 = f1309f;
                    if (objArr2 != null) {
                        this.f1313d = objArr2;
                        f1309f = (Object[]) objArr2[0];
                        this.c = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f1310g--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.c = new int[i5];
        this.f1313d = new Object[i5 << 1];
    }

    public final int c(int i5, Object obj) {
        int i6 = this.f1314e;
        if (i6 == 0) {
            return -1;
        }
        try {
            int a6 = d.a(this.c, i6, i5);
            if (a6 < 0) {
                return a6;
            }
            if (obj.equals(this.f1313d[a6 << 1])) {
                return a6;
            }
            int i7 = a6 + 1;
            while (i7 < i6 && this.c[i7] == i5) {
                if (obj.equals(this.f1313d[i7 << 1])) {
                    return i7;
                }
                i7++;
            }
            for (int i8 = a6 - 1; i8 >= 0 && this.c[i8] == i5; i8--) {
                if (obj.equals(this.f1313d[i8 << 1])) {
                    return i8;
                }
            }
            return ~i7;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final void clear() {
        int i5 = this.f1314e;
        if (i5 > 0) {
            int[] iArr = this.c;
            Object[] objArr = this.f1313d;
            this.c = d.f1291a;
            this.f1313d = d.f1292b;
            this.f1314e = 0;
            b(iArr, objArr, i5);
        }
        if (this.f1314e > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean containsKey(Object obj) {
        return d(obj) >= 0;
    }

    public final boolean containsValue(Object obj) {
        return f(obj) >= 0;
    }

    public final int d(Object obj) {
        return obj == null ? e() : c(obj.hashCode(), obj);
    }

    public final int e() {
        int i5 = this.f1314e;
        if (i5 == 0) {
            return -1;
        }
        try {
            int a6 = d.a(this.c, i5, 0);
            if (a6 < 0) {
                return a6;
            }
            if (this.f1313d[a6 << 1] == null) {
                return a6;
            }
            int i6 = a6 + 1;
            while (i6 < i5 && this.c[i6] == 0) {
                if (this.f1313d[i6 << 1] == null) {
                    return i6;
                }
                i6++;
            }
            for (int i7 = a6 - 1; i7 >= 0 && this.c[i7] == 0; i7--) {
                if (this.f1313d[i7 << 1] == null) {
                    return i7;
                }
            }
            return ~i6;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f1314e != lVar.f1314e) {
                return false;
            }
            for (int i5 = 0; i5 < this.f1314e; i5++) {
                try {
                    Object[] objArr = this.f1313d;
                    int i6 = i5 << 1;
                    Object obj2 = objArr[i6];
                    Object obj3 = objArr[i6 + 1];
                    Object orDefault = lVar.getOrDefault(obj2, null);
                    if (obj3 == null) {
                        if (orDefault != null || !lVar.containsKey(obj2)) {
                            return false;
                        }
                    } else if (!obj3.equals(orDefault)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.f1314e != map.size()) {
                return false;
            }
            for (int i7 = 0; i7 < this.f1314e; i7++) {
                try {
                    Object[] objArr2 = this.f1313d;
                    int i8 = i7 << 1;
                    Object obj4 = objArr2[i8];
                    Object obj5 = objArr2[i8 + 1];
                    Object obj6 = map.get(obj4);
                    if (obj5 == null) {
                        if (obj6 != null || !map.containsKey(obj4)) {
                            return false;
                        }
                    } else if (!obj5.equals(obj6)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(Object obj) {
        int i5 = this.f1314e * 2;
        Object[] objArr = this.f1313d;
        if (obj == null) {
            for (int i6 = 1; i6 < i5; i6 += 2) {
                if (objArr[i6] == null) {
                    return i6 >> 1;
                }
            }
            return -1;
        }
        for (int i7 = 1; i7 < i5; i7 += 2) {
            if (obj.equals(objArr[i7])) {
                return i7 >> 1;
            }
        }
        return -1;
    }

    public final Object g(int i5) {
        Object[] objArr = this.f1313d;
        int i6 = i5 << 1;
        Object obj = objArr[i6 + 1];
        int i7 = this.f1314e;
        int i8 = 0;
        if (i7 <= 1) {
            b(this.c, objArr, i7);
            this.c = d.f1291a;
            this.f1313d = d.f1292b;
        } else {
            int i9 = i7 - 1;
            int[] iArr = this.c;
            if (iArr.length <= 8 || i7 >= iArr.length / 3) {
                if (i5 < i9) {
                    int i10 = i5 + 1;
                    int i11 = i9 - i5;
                    System.arraycopy(iArr, i10, iArr, i5, i11);
                    Object[] objArr2 = this.f1313d;
                    System.arraycopy(objArr2, i10 << 1, objArr2, i6, i11 << 1);
                }
                Object[] objArr3 = this.f1313d;
                int i12 = i9 << 1;
                objArr3[i12] = null;
                objArr3[i12 + 1] = null;
            } else {
                a(i7 > 8 ? i7 + (i7 >> 1) : 8);
                if (i7 != this.f1314e) {
                    throw new ConcurrentModificationException();
                }
                if (i5 > 0) {
                    System.arraycopy(iArr, 0, this.c, 0, i5);
                    System.arraycopy(objArr, 0, this.f1313d, 0, i6);
                }
                if (i5 < i9) {
                    int i13 = i5 + 1;
                    int i14 = i9 - i5;
                    System.arraycopy(iArr, i13, this.c, i5, i14);
                    System.arraycopy(objArr, i13 << 1, this.f1313d, i6, i14 << 1);
                }
            }
            i8 = i9;
        }
        if (i7 == this.f1314e) {
            this.f1314e = i8;
            return obj;
        }
        throw new ConcurrentModificationException();
    }

    public final Object get(Object obj) {
        return getOrDefault(obj, null);
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int d6 = d(obj);
        return d6 >= 0 ? this.f1313d[(d6 << 1) + 1] : obj2;
    }

    public final int hashCode() {
        int[] iArr = this.c;
        Object[] objArr = this.f1313d;
        int i5 = this.f1314e;
        int i6 = 1;
        int i7 = 0;
        int i8 = 0;
        while (i7 < i5) {
            Object obj = objArr[i6];
            i8 += (obj == null ? 0 : obj.hashCode()) ^ iArr[i7];
            i7++;
            i6 += 2;
        }
        return i8;
    }

    public final boolean isEmpty() {
        return this.f1314e <= 0;
    }

    public final Object put(Object obj, Object obj2) {
        int i5;
        int c;
        int i6 = this.f1314e;
        if (obj == null) {
            c = e();
            i5 = 0;
        } else {
            int hashCode = obj.hashCode();
            i5 = hashCode;
            c = c(hashCode, obj);
        }
        if (c >= 0) {
            int i7 = (c << 1) + 1;
            Object[] objArr = this.f1313d;
            Object obj3 = objArr[i7];
            objArr[i7] = obj2;
            return obj3;
        }
        int i8 = ~c;
        int[] iArr = this.c;
        if (i6 >= iArr.length) {
            int i9 = 8;
            if (i6 >= 8) {
                i9 = (i6 >> 1) + i6;
            } else if (i6 < 4) {
                i9 = 4;
            }
            Object[] objArr2 = this.f1313d;
            a(i9);
            if (i6 != this.f1314e) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.c;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f1313d, 0, objArr2.length);
            }
            b(iArr, objArr2, i6);
        }
        if (i8 < i6) {
            int[] iArr3 = this.c;
            int i10 = i8 + 1;
            System.arraycopy(iArr3, i8, iArr3, i10, i6 - i8);
            Object[] objArr3 = this.f1313d;
            System.arraycopy(objArr3, i8 << 1, objArr3, i10 << 1, (this.f1314e - i8) << 1);
        }
        int i11 = this.f1314e;
        if (i6 == i11) {
            int[] iArr4 = this.c;
            if (i8 < iArr4.length) {
                iArr4[i8] = i5;
                Object[] objArr4 = this.f1313d;
                int i12 = i8 << 1;
                objArr4[i12] = obj;
                objArr4[i12 + 1] = obj2;
                this.f1314e = i11 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object orDefault = getOrDefault(obj, null);
        if (orDefault == null) {
            return put(obj, obj2);
        }
        return orDefault;
    }

    public final Object remove(Object obj) {
        int d6 = d(obj);
        if (d6 >= 0) {
            return g(d6);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int d6 = d(obj);
        if (d6 >= 0) {
            int i5 = (d6 << 1) + 1;
            Object[] objArr = this.f1313d;
            Object obj3 = objArr[i5];
            objArr[i5] = obj2;
            return obj3;
        }
        return null;
    }

    public final int size() {
        return this.f1314e;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f1314e * 28);
        sb.append('{');
        for (int i5 = 0; i5 < this.f1314e; i5++) {
            if (i5 > 0) {
                sb.append(", ");
            }
            int i6 = i5 << 1;
            Object obj = this.f1313d[i6];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object obj2 = this.f1313d[i6 + 1];
            if (obj2 != this) {
                sb.append(obj2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final boolean remove(Object obj, Object obj2) {
        int d6 = d(obj);
        if (d6 >= 0) {
            Object obj3 = this.f1313d[(d6 << 1) + 1];
            if (obj2 == obj3 || (obj2 != null && obj2.equals(obj3))) {
                g(d6);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int d6 = d(obj);
        if (d6 >= 0) {
            int i5 = (d6 << 1) + 1;
            Object obj4 = this.f1313d[i5];
            if (obj4 == obj2 || (obj2 != null && obj2.equals(obj4))) {
                Object[] objArr = this.f1313d;
                Object obj5 = objArr[i5];
                objArr[i5] = obj3;
                return true;
            }
            return false;
        }
        return false;
    }
}
