package com.google.protobuf;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;
/* loaded from: classes.dex */
public final class j1 implements v1 {

    /* renamed from: n  reason: collision with root package name */
    public static final int[] f687n = new int[0];

    /* renamed from: o  reason: collision with root package name */
    public static final Unsafe f688o = p2.j();

    /* renamed from: a  reason: collision with root package name */
    public final int[] f689a;

    /* renamed from: b  reason: collision with root package name */
    public final Object[] f690b;
    public final int c;

    /* renamed from: d  reason: collision with root package name */
    public final int f691d;

    /* renamed from: e  reason: collision with root package name */
    public final b f692e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f693f;

    /* renamed from: g  reason: collision with root package name */
    public final int[] f694g;

    /* renamed from: h  reason: collision with root package name */
    public final int f695h;

    /* renamed from: i  reason: collision with root package name */
    public final int f696i;

    /* renamed from: j  reason: collision with root package name */
    public final l1 f697j;

    /* renamed from: k  reason: collision with root package name */
    public final x0 f698k;

    /* renamed from: l  reason: collision with root package name */
    public final i2 f699l;

    /* renamed from: m  reason: collision with root package name */
    public final e1 f700m;

    public j1(int[] iArr, Object[] objArr, int i5, int i6, b bVar, int[] iArr2, int i7, int i8, l1 l1Var, x0 x0Var, i2 i2Var, y yVar, e1 e1Var) {
        this.f689a = iArr;
        this.f690b = objArr;
        this.c = i5;
        this.f691d = i6;
        this.f693f = bVar instanceof g0;
        this.f694g = iArr2;
        this.f695h = i7;
        this.f696i = i8;
        this.f697j = l1Var;
        this.f698k = x0Var;
        this.f699l = i2Var;
        this.f692e = bVar;
        this.f700m = e1Var;
    }

    public static j1 B(g1 g1Var, l1 l1Var, x0 x0Var, i2 i2Var, y yVar, e1 e1Var) {
        if (g1Var instanceof s1) {
            return C((s1) g1Var, l1Var, x0Var, i2Var, yVar, e1Var);
        }
        a2.l.u(g1Var);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0279  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.protobuf.j1 C(com.google.protobuf.s1 r31, com.google.protobuf.l1 r32, com.google.protobuf.x0 r33, com.google.protobuf.i2 r34, com.google.protobuf.y r35, com.google.protobuf.e1 r36) {
        /*
            Method dump skipped, instructions count: 1014
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.j1.C(com.google.protobuf.s1, com.google.protobuf.l1, com.google.protobuf.x0, com.google.protobuf.i2, com.google.protobuf.y, com.google.protobuf.e1):com.google.protobuf.j1");
    }

    public static long D(int i5) {
        return i5 & 1048575;
    }

    public static int E(long j5, Object obj) {
        return ((Integer) p2.c.k(j5, obj)).intValue();
    }

    public static long F(long j5, Object obj) {
        return ((Long) p2.c.k(j5, obj)).longValue();
    }

    public static Field O(Class cls, String str) {
        Field[] declaredFields;
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            for (Field field : cls.getDeclaredFields()) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    public static int U(int i5) {
        return (i5 & 267386880) >>> 20;
    }

    public static void l(Object obj) {
        if (t(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    public static int m(byte[] bArr, int i5, int i6, x2 x2Var, Class cls, f fVar) {
        Object valueOf;
        Object valueOf2;
        int L;
        Object valueOf3;
        boolean z5;
        int J;
        Object valueOf4;
        switch (x2Var.ordinal()) {
            case 0:
                valueOf = Double.valueOf(Double.longBitsToDouble(a2.l(i5, bArr)));
                fVar.c = valueOf;
                return i5 + 8;
            case 1:
                valueOf2 = Float.valueOf(Float.intBitsToFloat(a2.j(i5, bArr)));
                fVar.c = valueOf2;
                return i5 + 4;
            case 2:
            case 3:
                L = a2.L(bArr, i5, fVar);
                valueOf3 = Long.valueOf(fVar.f673b);
                fVar.c = valueOf3;
                return L;
            case 4:
            case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
            case 13:
                L = a2.J(bArr, i5, fVar);
                valueOf3 = Integer.valueOf(fVar.f672a);
                fVar.c = valueOf3;
                return L;
            case 5:
            case 15:
                valueOf = Long.valueOf(a2.l(i5, bArr));
                fVar.c = valueOf;
                return i5 + 8;
            case 6:
            case 14:
                valueOf2 = Integer.valueOf(a2.j(i5, bArr));
                fVar.c = valueOf2;
                return i5 + 4;
            case 7:
                L = a2.L(bArr, i5, fVar);
                if (fVar.f673b != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                valueOf3 = Boolean.valueOf(z5);
                fVar.c = valueOf3;
                return L;
            case 8:
                return a2.F(bArr, i5, fVar);
            case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
            default:
                throw new RuntimeException("unsupported field type.");
            case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                v1 a6 = q1.c.a(cls);
                g0 h5 = a6.h();
                int Q = a2.Q(h5, a6, bArr, i5, i6, fVar);
                a6.i(h5);
                fVar.c = h5;
                return Q;
            case 11:
                return a2.f(bArr, i5, fVar);
            case 16:
                J = a2.J(bArr, i5, fVar);
                valueOf4 = Integer.valueOf(r.b(fVar.f672a));
                fVar.c = valueOf4;
                return J;
            case m2.h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                J = a2.L(bArr, i5, fVar);
                valueOf4 = Long.valueOf(r.c(fVar.f673b));
                fVar.c = valueOf4;
                return J;
        }
    }

    public static boolean t(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof g0) {
            return ((g0) obj).n();
        }
        return true;
    }

    public final Object A(int i5, int i6, Object obj) {
        v1 q3 = q(i6);
        if (!u(i5, i6, obj)) {
            return q3.h();
        }
        Object object = f688o.getObject(obj, V(i6) & 1048575);
        if (t(object)) {
            return object;
        }
        g0 h5 = q3.h();
        if (object != null) {
            q3.b(h5, object);
        }
        return h5;
    }

    public final int G(Object obj, byte[] bArr, int i5, int i6, int i7, long j5, f fVar) {
        Object p = p(i7);
        Unsafe unsafe = f688o;
        Object object = unsafe.getObject(obj, j5);
        this.f700m.getClass();
        if (e1.d(object)) {
            d1 f6 = e1.f();
            e1.e(f6, object);
            unsafe.putObject(obj, j5, f6);
            object = f6;
        }
        q.w a6 = e1.a(p);
        d1 b6 = e1.b(object);
        int J = a2.J(bArr, i5, fVar);
        int i8 = fVar.f672a;
        if (i8 >= 0 && i8 <= i6 - J) {
            int i9 = i8 + J;
            Object obj2 = a6.f2502b;
            Object obj3 = a6.f2503d;
            while (J < i9) {
                int i10 = J + 1;
                int i11 = bArr[J];
                if (i11 < 0) {
                    i10 = a2.I(i11, bArr, i10, fVar);
                    i11 = fVar.f672a;
                }
                int i12 = i10;
                int i13 = i11 >>> 3;
                int i14 = i11 & 7;
                if (i13 != 1) {
                    if (i13 == 2) {
                        x2 x2Var = (x2) a6.c;
                        if (i14 == x2Var.f817d) {
                            J = m(bArr, i12, i6, x2Var, a6.f2503d.getClass(), fVar);
                            obj3 = fVar.c;
                        }
                    }
                    J = a2.R(i11, bArr, i12, i6, fVar);
                } else {
                    x2 x2Var2 = (x2) a6.f2501a;
                    if (i14 == x2Var2.f817d) {
                        J = m(bArr, i12, i6, x2Var2, null, fVar);
                        obj2 = fVar.c;
                    } else {
                        J = a2.R(i11, bArr, i12, i6, fVar);
                    }
                }
            }
            if (J == i9) {
                b6.put(obj2, obj3);
                return i9;
            }
            throw q0.g();
        }
        throw q0.h();
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x02f8, code lost:
        if (r0 != r33) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x02fa, code lost:
        r15 = r31;
        r13 = r32;
        r3 = r19;
        r11 = r34;
        r10 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0313, code lost:
        r6 = r19;
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0345, code lost:
        if (r0 != r15) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0365, code lost:
        if (r0 != r15) goto L169;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int H(java.lang.Object r31, byte[] r32, int r33, int r34, int r35, com.google.protobuf.f r36) {
        /*
            Method dump skipped, instructions count: 1026
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.j1.H(java.lang.Object, byte[], int, int, int, com.google.protobuf.f):int");
    }

    public final int I(Object obj, byte[] bArr, int i5, int i6, int i7, int i8, int i9, int i10, int i11, long j5, int i12, f fVar) {
        Object valueOf;
        Object valueOf2;
        int L;
        long j6;
        int i13;
        Object valueOf3;
        Object A;
        int Q;
        long j7 = this.f689a[i12 + 2] & 1048575;
        Unsafe unsafe = f688o;
        switch (i11) {
            case 51:
                if (i9 == 1) {
                    valueOf = Double.valueOf(a2.h(i5, bArr));
                    unsafe.putObject(obj, j5, valueOf);
                    L = i5 + 8;
                    unsafe.putInt(obj, j7, i8);
                    return L;
                }
                return i5;
            case 52:
                if (i9 == 5) {
                    valueOf2 = Float.valueOf(a2.n(i5, bArr));
                    unsafe.putObject(obj, j5, valueOf2);
                    L = i5 + 4;
                    unsafe.putInt(obj, j7, i8);
                    return L;
                }
                return i5;
            case 53:
            case 54:
                if (i9 == 0) {
                    L = a2.L(bArr, i5, fVar);
                    j6 = fVar.f673b;
                    valueOf3 = Long.valueOf(j6);
                    unsafe.putObject(obj, j5, valueOf3);
                    unsafe.putInt(obj, j7, i8);
                    return L;
                }
                return i5;
            case 55:
            case 62:
                if (i9 == 0) {
                    L = a2.J(bArr, i5, fVar);
                    i13 = fVar.f672a;
                    valueOf3 = Integer.valueOf(i13);
                    unsafe.putObject(obj, j5, valueOf3);
                    unsafe.putInt(obj, j7, i8);
                    return L;
                }
                return i5;
            case 56:
            case 65:
                if (i9 == 1) {
                    valueOf = Long.valueOf(a2.l(i5, bArr));
                    unsafe.putObject(obj, j5, valueOf);
                    L = i5 + 8;
                    unsafe.putInt(obj, j7, i8);
                    return L;
                }
                return i5;
            case 57:
            case 64:
                if (i9 == 5) {
                    valueOf2 = Integer.valueOf(a2.j(i5, bArr));
                    unsafe.putObject(obj, j5, valueOf2);
                    L = i5 + 4;
                    unsafe.putInt(obj, j7, i8);
                    return L;
                }
                return i5;
            case 58:
                if (i9 == 0) {
                    L = a2.L(bArr, i5, fVar);
                    valueOf3 = Boolean.valueOf(fVar.f673b != 0);
                    unsafe.putObject(obj, j5, valueOf3);
                    unsafe.putInt(obj, j7, i8);
                    return L;
                }
                return i5;
            case 59:
                if (i9 == 2) {
                    L = a2.J(bArr, i5, fVar);
                    int i14 = fVar.f672a;
                    if (i14 == 0) {
                        valueOf3 = "";
                        unsafe.putObject(obj, j5, valueOf3);
                        unsafe.putInt(obj, j7, i8);
                        return L;
                    } else if ((i10 & 536870912) == 0 || s2.f(bArr, L, L + i14)) {
                        unsafe.putObject(obj, j5, new String(bArr, L, i14, o0.f724a));
                        L += i14;
                        unsafe.putInt(obj, j7, i8);
                        return L;
                    } else {
                        throw q0.c();
                    }
                }
                return i5;
            case 60:
                if (i9 == 2) {
                    A = A(i8, i12, obj);
                    Q = a2.Q(A, q(i12), bArr, i5, i6, fVar);
                    T(i8, i12, obj, A);
                    return Q;
                }
                return i5;
            case 61:
                if (i9 == 2) {
                    L = a2.f(bArr, i5, fVar);
                    valueOf3 = fVar.c;
                    unsafe.putObject(obj, j5, valueOf3);
                    unsafe.putInt(obj, j7, i8);
                    return L;
                }
                return i5;
            case 63:
                if (i9 == 0) {
                    L = a2.J(bArr, i5, fVar);
                    i13 = fVar.f672a;
                    o(i12);
                    valueOf3 = Integer.valueOf(i13);
                    unsafe.putObject(obj, j5, valueOf3);
                    unsafe.putInt(obj, j7, i8);
                    return L;
                }
                return i5;
            case 66:
                if (i9 == 0) {
                    L = a2.J(bArr, i5, fVar);
                    i13 = r.b(fVar.f672a);
                    valueOf3 = Integer.valueOf(i13);
                    unsafe.putObject(obj, j5, valueOf3);
                    unsafe.putInt(obj, j7, i8);
                    return L;
                }
                return i5;
            case 67:
                if (i9 == 0) {
                    L = a2.L(bArr, i5, fVar);
                    j6 = r.c(fVar.f673b);
                    valueOf3 = Long.valueOf(j6);
                    unsafe.putObject(obj, j5, valueOf3);
                    unsafe.putInt(obj, j7, i8);
                    return L;
                }
                return i5;
            case 68:
                if (i9 == 3) {
                    A = A(i8, i12, obj);
                    Q = a2.P(A, q(i12), bArr, i5, i6, (i7 & (-8)) | 4, fVar);
                    T(i8, i12, obj, A);
                    return Q;
                }
                return i5;
            default:
                return i5;
        }
    }

    public final int J(Object obj, byte[] bArr, int i5, int i6, int i7, int i8, int i9, long j5, int i10, long j6, f fVar) {
        int K;
        Unsafe unsafe = f688o;
        c cVar = (c) ((n0) unsafe.getObject(obj, j6));
        boolean g5 = cVar.g();
        n0 n0Var = cVar;
        if (!g5) {
            int size = cVar.size();
            n0 c = cVar.c(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j6, c);
            n0Var = c;
        }
        switch (i10) {
            case m2.h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
            case 35:
                if (i8 == 2) {
                    return a2.s(bArr, i5, n0Var, fVar);
                }
                if (i8 == 1) {
                    return a2.i(i7, bArr, i5, i6, n0Var, fVar);
                }
                break;
            case 19:
            case 36:
                if (i8 == 2) {
                    return a2.v(bArr, i5, n0Var, fVar);
                }
                if (i8 == 5) {
                    return a2.o(i7, bArr, i5, i6, n0Var, fVar);
                }
                break;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i8 == 2) {
                    return a2.z(bArr, i5, n0Var, fVar);
                }
                if (i8 == 0) {
                    return a2.M(i7, bArr, i5, i6, n0Var, fVar);
                }
                break;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i8 == 2) {
                    return a2.y(bArr, i5, n0Var, fVar);
                }
                if (i8 == 0) {
                    return a2.K(i7, bArr, i5, i6, n0Var, fVar);
                }
                break;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i8 == 2) {
                    return a2.u(bArr, i5, n0Var, fVar);
                }
                if (i8 == 1) {
                    return a2.m(i7, bArr, i5, i6, n0Var, fVar);
                }
                break;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i8 == 2) {
                    return a2.t(bArr, i5, n0Var, fVar);
                }
                if (i8 == 5) {
                    return a2.k(i7, bArr, i5, i6, n0Var, fVar);
                }
                break;
            case 25:
            case 42:
                if (i8 == 2) {
                    return a2.r(bArr, i5, n0Var, fVar);
                }
                if (i8 == 0) {
                    return a2.e(i7, bArr, i5, i6, n0Var, fVar);
                }
                break;
            case 26:
                if (i8 == 2) {
                    n0 n0Var2 = n0Var;
                    return (j5 & 536870912) == 0 ? a2.D(i7, bArr, i5, i6, n0Var2, fVar) : a2.E(i7, bArr, i5, i6, n0Var2, fVar);
                }
                break;
            case 27:
                if (i8 == 2) {
                    return a2.q(q(i9), i7, bArr, i5, i6, n0Var, fVar);
                }
                break;
            case 28:
                if (i8 == 2) {
                    return a2.g(i7, bArr, i5, i6, n0Var, fVar);
                }
                break;
            case 30:
            case 44:
                if (i8 == 2) {
                    K = a2.y(bArr, i5, n0Var, fVar);
                } else if (i8 == 0) {
                    K = a2.K(i7, bArr, i5, i6, n0Var, fVar);
                }
                o(i9);
                Class cls = w1.f801a;
                return K;
            case 33:
            case 47:
                if (i8 == 2) {
                    return a2.w(bArr, i5, n0Var, fVar);
                }
                if (i8 == 0) {
                    return a2.A(i7, bArr, i5, i6, n0Var, fVar);
                }
                break;
            case 34:
            case 48:
                if (i8 == 2) {
                    return a2.x(bArr, i5, n0Var, fVar);
                }
                if (i8 == 0) {
                    return a2.B(i7, bArr, i5, i6, n0Var, fVar);
                }
                break;
            case 49:
                if (i8 == 3) {
                    return a2.p(q(i9), i7, bArr, i5, i6, n0Var, fVar);
                }
                break;
        }
        return i5;
    }

    public final void K(Object obj, long j5, o.d dVar, v1 v1Var, x xVar) {
        int x5;
        List c = this.f698k.c(j5, obj);
        int i5 = dVar.f2163a;
        if ((i5 & 7) == 3) {
            do {
                g0 h5 = v1Var.h();
                dVar.c(h5, v1Var, xVar);
                v1Var.i(h5);
                c.add(h5);
                r rVar = (r) dVar.f2165d;
                if (!rVar.e() && dVar.c == 0) {
                    x5 = rVar.x();
                } else {
                    return;
                }
            } while (x5 == i5);
            dVar.c = x5;
            return;
        }
        throw q0.d();
    }

    public final void L(Object obj, int i5, o.d dVar, v1 v1Var, x xVar) {
        int x5;
        List c = this.f698k.c(i5 & 1048575, obj);
        int i6 = dVar.f2163a;
        if ((i6 & 7) == 2) {
            do {
                g0 h5 = v1Var.h();
                dVar.d(h5, v1Var, xVar);
                v1Var.i(h5);
                c.add(h5);
                r rVar = (r) dVar.f2165d;
                if (!rVar.e() && dVar.c == 0) {
                    x5 = rVar.x();
                } else {
                    return;
                }
            } while (x5 == i6);
            dVar.c = x5;
            return;
        }
        throw q0.d();
    }

    public final void M(int i5, o.d dVar, Object obj) {
        boolean z5;
        long j5;
        String v5;
        if ((536870912 & i5) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            j5 = i5 & 1048575;
            dVar.x(2);
            v5 = ((r) dVar.f2165d).w();
        } else if (this.f693f) {
            j5 = i5 & 1048575;
            dVar.x(2);
            v5 = ((r) dVar.f2165d).v();
        } else {
            p2.s(i5 & 1048575, obj, dVar.f());
            return;
        }
        p2.s(j5, obj, v5);
    }

    public final void N(int i5, o.d dVar, Object obj) {
        boolean z5;
        if ((536870912 & i5) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        x0 x0Var = this.f698k;
        if (z5) {
            dVar.t(x0Var.c(i5 & 1048575, obj), true);
        } else {
            dVar.t(x0Var.c(i5 & 1048575, obj), false);
        }
    }

    public final void P(int i5, Object obj) {
        int i6 = this.f689a[i5 + 2];
        long j5 = 1048575 & i6;
        if (j5 == 1048575) {
            return;
        }
        p2.q((1 << (i6 >>> 20)) | p2.c.i(j5, obj), j5, obj);
    }

    public final void Q(int i5, int i6, Object obj) {
        p2.q(i5, this.f689a[i6 + 2] & 1048575, obj);
    }

    public final int R(int i5, int i6) {
        int[] iArr = this.f689a;
        int length = (iArr.length / 3) - 1;
        while (i6 <= length) {
            int i7 = (length + i6) >>> 1;
            int i8 = i7 * 3;
            int i9 = iArr[i8];
            if (i5 == i9) {
                return i8;
            }
            if (i5 < i9) {
                length = i7 - 1;
            } else {
                i6 = i7 + 1;
            }
        }
        return -1;
    }

    public final void S(Object obj, int i5, Object obj2) {
        f688o.putObject(obj, V(i5) & 1048575, obj2);
        P(i5, obj);
    }

    public final void T(int i5, int i6, Object obj, Object obj2) {
        f688o.putObject(obj, V(i6) & 1048575, obj2);
        Q(i5, i6, obj);
    }

    public final int V(int i5) {
        return this.f689a[i5 + 1];
    }

    public final void W(Object obj, l0.j jVar) {
        int i5;
        int i6;
        int i7;
        int[] iArr;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        List list;
        int[] iArr2 = this.f689a;
        int length = iArr2.length;
        int i17 = 1048575;
        int i18 = 0;
        int i19 = 0;
        while (i19 < length) {
            int V = V(i19);
            int i20 = iArr2[i19];
            int U = U(V);
            boolean z5 = true;
            Unsafe unsafe = f688o;
            if (U <= 17) {
                int i21 = iArr2[i19 + 2];
                int i22 = i21 & 1048575;
                if (i22 != i17) {
                    if (i22 == 1048575) {
                        i18 = 0;
                    } else {
                        i18 = unsafe.getInt(obj, i22);
                    }
                    i17 = i22;
                }
                i5 = i17;
                i6 = i18;
                i7 = 1 << (i21 >>> 20);
            } else {
                i5 = i17;
                i6 = i18;
                i7 = 0;
            }
            long j5 = V & 1048575;
            switch (U) {
                case 0:
                    iArr = iArr2;
                    i8 = length;
                    if (s(obj, i19, i5, i6, i7)) {
                        jVar.N(i20, p2.c.g(j5, obj));
                        continue;
                    }
                    i19 += 3;
                    i17 = i5;
                    iArr2 = iArr;
                    i18 = i6;
                    length = i8;
                case 1:
                    iArr = iArr2;
                    i8 = length;
                    if (s(obj, i19, i5, i6, i7)) {
                        jVar.R(p2.c.h(j5, obj), i20);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i17 = i5;
                    iArr2 = iArr;
                    i18 = i6;
                    length = i8;
                case 2:
                    iArr = iArr2;
                    i8 = length;
                    if (s(obj, i19, i5, i6, i7)) {
                        jVar.U(unsafe.getLong(obj, j5), i20);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i17 = i5;
                    iArr2 = iArr;
                    i18 = i6;
                    length = i8;
                case 3:
                    iArr = iArr2;
                    i8 = length;
                    if (s(obj, i19, i5, i6, i7)) {
                        jVar.b0(unsafe.getLong(obj, j5), i20);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i17 = i5;
                    iArr2 = iArr;
                    i18 = i6;
                    length = i8;
                case 4:
                    iArr = iArr2;
                    i8 = length;
                    if (s(obj, i19, i5, i6, i7)) {
                        jVar.T(i20, unsafe.getInt(obj, j5));
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i17 = i5;
                    iArr2 = iArr;
                    i18 = i6;
                    length = i8;
                case 5:
                    iArr = iArr2;
                    i8 = length;
                    if (s(obj, i19, i5, i6, i7)) {
                        jVar.Q(unsafe.getLong(obj, j5), i20);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i17 = i5;
                    iArr2 = iArr;
                    i18 = i6;
                    length = i8;
                case 6:
                    iArr = iArr2;
                    i8 = length;
                    if (s(obj, i19, i5, i6, i7)) {
                        jVar.P(i20, unsafe.getInt(obj, j5));
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i17 = i5;
                    iArr2 = iArr;
                    i18 = i6;
                    length = i8;
                case 7:
                    iArr = iArr2;
                    i8 = length;
                    if (s(obj, i19, i5, i6, i7)) {
                        jVar.L(i20, p2.c.d(j5, obj));
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i17 = i5;
                    iArr2 = iArr;
                    i18 = i6;
                    length = i8;
                case 8:
                    iArr = iArr2;
                    i8 = length;
                    if (s(obj, i19, i5, i6, i7)) {
                        Object object = unsafe.getObject(obj, j5);
                        if (object instanceof String) {
                            ((u) jVar.f1897b).D0((String) object, i20);
                        } else {
                            jVar.M(i20, (n) object);
                        }
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i17 = i5;
                    iArr2 = iArr;
                    i18 = i6;
                    length = i8;
                case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    iArr = iArr2;
                    i8 = length;
                    if (s(obj, i19, i5, i6, i7)) {
                        jVar.V(i20, q(i19), unsafe.getObject(obj, j5));
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i17 = i5;
                    iArr2 = iArr;
                    i18 = i6;
                    length = i8;
                case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    iArr = iArr2;
                    i8 = length;
                    if (s(obj, i19, i5, i6, i7)) {
                        jVar.M(i20, (n) unsafe.getObject(obj, j5));
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i17 = i5;
                    iArr2 = iArr;
                    i18 = i6;
                    length = i8;
                case 11:
                    iArr = iArr2;
                    i8 = length;
                    if (s(obj, i19, i5, i6, i7)) {
                        jVar.a0(i20, unsafe.getInt(obj, j5));
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i17 = i5;
                    iArr2 = iArr;
                    i18 = i6;
                    length = i8;
                case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                    iArr = iArr2;
                    i8 = length;
                    if (s(obj, i19, i5, i6, i7)) {
                        jVar.O(i20, unsafe.getInt(obj, j5));
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i17 = i5;
                    iArr2 = iArr;
                    i18 = i6;
                    length = i8;
                case 13:
                    iArr = iArr2;
                    i8 = length;
                    if (s(obj, i19, i5, i6, i7)) {
                        jVar.W(i20, unsafe.getInt(obj, j5));
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i17 = i5;
                    iArr2 = iArr;
                    i18 = i6;
                    length = i8;
                case 14:
                    iArr = iArr2;
                    i8 = length;
                    if (s(obj, i19, i5, i6, i7)) {
                        jVar.X(unsafe.getLong(obj, j5), i20);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i17 = i5;
                    iArr2 = iArr;
                    i18 = i6;
                    length = i8;
                case 15:
                    iArr = iArr2;
                    i8 = length;
                    if (s(obj, i19, i5, i6, i7)) {
                        jVar.Y(i20, unsafe.getInt(obj, j5));
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i17 = i5;
                    iArr2 = iArr;
                    i18 = i6;
                    length = i8;
                case 16:
                    iArr = iArr2;
                    i8 = length;
                    if (s(obj, i19, i5, i6, i7)) {
                        jVar.Z(unsafe.getLong(obj, j5), i20);
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i17 = i5;
                    iArr2 = iArr;
                    i18 = i6;
                    length = i8;
                case m2.h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    iArr = iArr2;
                    i8 = length;
                    if (s(obj, i19, i5, i6, i7)) {
                        jVar.S(i20, q(i19), unsafe.getObject(obj, j5));
                    } else {
                        continue;
                    }
                    i19 += 3;
                    i17 = i5;
                    iArr2 = iArr;
                    i18 = i6;
                    length = i8;
                case m2.h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                    z5 = false;
                    i9 = iArr2[i19];
                    w1.E(i9, (List) unsafe.getObject(obj, j5), jVar, z5);
                    break;
                case 19:
                    z5 = false;
                    i10 = iArr2[i19];
                    w1.I(i10, (List) unsafe.getObject(obj, j5), jVar, z5);
                    break;
                case 20:
                    z5 = false;
                    i11 = iArr2[i19];
                    w1.L(i11, (List) unsafe.getObject(obj, j5), jVar, z5);
                    break;
                case 21:
                    z5 = false;
                    i12 = iArr2[i19];
                    w1.T(i12, (List) unsafe.getObject(obj, j5), jVar, z5);
                    break;
                case 22:
                    z5 = false;
                    i13 = iArr2[i19];
                    w1.K(i13, (List) unsafe.getObject(obj, j5), jVar, z5);
                    break;
                case 23:
                    z5 = false;
                    i14 = iArr2[i19];
                    w1.H(i14, (List) unsafe.getObject(obj, j5), jVar, z5);
                    break;
                case 24:
                    z5 = false;
                    i15 = iArr2[i19];
                    w1.G(i15, (List) unsafe.getObject(obj, j5), jVar, z5);
                    break;
                case 25:
                    i16 = iArr2[i19];
                    list = (List) unsafe.getObject(obj, j5);
                    z5 = false;
                    w1.C(i16, list, jVar, z5);
                    break;
                case 26:
                    w1.R(iArr2[i19], (List) unsafe.getObject(obj, j5), jVar);
                    break;
                case 27:
                    w1.M(iArr2[i19], (List) unsafe.getObject(obj, j5), jVar, q(i19));
                    break;
                case 28:
                    w1.D(iArr2[i19], (List) unsafe.getObject(obj, j5), jVar);
                    break;
                case 29:
                    w1.S(iArr2[i19], (List) unsafe.getObject(obj, j5), jVar, false);
                    break;
                case 30:
                    w1.F(iArr2[i19], (List) unsafe.getObject(obj, j5), jVar, false);
                    break;
                case 31:
                    w1.N(iArr2[i19], (List) unsafe.getObject(obj, j5), jVar, false);
                    break;
                case 32:
                    w1.O(iArr2[i19], (List) unsafe.getObject(obj, j5), jVar, false);
                    break;
                case 33:
                    w1.P(iArr2[i19], (List) unsafe.getObject(obj, j5), jVar, false);
                    break;
                case 34:
                    w1.Q(iArr2[i19], (List) unsafe.getObject(obj, j5), jVar, false);
                    break;
                case 35:
                    i9 = iArr2[i19];
                    w1.E(i9, (List) unsafe.getObject(obj, j5), jVar, z5);
                    break;
                case 36:
                    i10 = iArr2[i19];
                    w1.I(i10, (List) unsafe.getObject(obj, j5), jVar, z5);
                    break;
                case 37:
                    i11 = iArr2[i19];
                    w1.L(i11, (List) unsafe.getObject(obj, j5), jVar, z5);
                    break;
                case 38:
                    i12 = iArr2[i19];
                    w1.T(i12, (List) unsafe.getObject(obj, j5), jVar, z5);
                    break;
                case 39:
                    i13 = iArr2[i19];
                    w1.K(i13, (List) unsafe.getObject(obj, j5), jVar, z5);
                    break;
                case 40:
                    i14 = iArr2[i19];
                    w1.H(i14, (List) unsafe.getObject(obj, j5), jVar, z5);
                    break;
                case 41:
                    i15 = iArr2[i19];
                    w1.G(i15, (List) unsafe.getObject(obj, j5), jVar, z5);
                    break;
                case 42:
                    i16 = iArr2[i19];
                    list = (List) unsafe.getObject(obj, j5);
                    w1.C(i16, list, jVar, z5);
                    break;
                case 43:
                    w1.S(iArr2[i19], (List) unsafe.getObject(obj, j5), jVar, true);
                    break;
                case 44:
                    w1.F(iArr2[i19], (List) unsafe.getObject(obj, j5), jVar, true);
                    break;
                case 45:
                    w1.N(iArr2[i19], (List) unsafe.getObject(obj, j5), jVar, true);
                    break;
                case 46:
                    w1.O(iArr2[i19], (List) unsafe.getObject(obj, j5), jVar, true);
                    break;
                case 47:
                    w1.P(iArr2[i19], (List) unsafe.getObject(obj, j5), jVar, true);
                    break;
                case 48:
                    w1.Q(iArr2[i19], (List) unsafe.getObject(obj, j5), jVar, true);
                    break;
                case 49:
                    w1.J(iArr2[i19], (List) unsafe.getObject(obj, j5), jVar, q(i19));
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j5);
                    if (object2 != null) {
                        Object p = p(i19);
                        this.f700m.getClass();
                        q.w wVar = ((c1) p).f662a;
                        ((u) jVar.f1897b).getClass();
                        for (Map.Entry entry : ((d1) object2).entrySet()) {
                            ((u) jVar.f1897b).F0(i20, 2);
                            ((u) jVar.f1897b).H0(c1.a(wVar, entry.getKey(), entry.getValue()));
                            c1.b((u) jVar.f1897b, wVar, entry.getKey(), entry.getValue());
                        }
                        break;
                    }
                    break;
                case 51:
                    if (u(i20, i19, obj)) {
                        jVar.N(i20, ((Double) p2.c.k(j5, obj)).doubleValue());
                        break;
                    }
                    break;
                case 52:
                    if (u(i20, i19, obj)) {
                        jVar.R(((Float) p2.c.k(j5, obj)).floatValue(), i20);
                        break;
                    }
                    break;
                case 53:
                    if (u(i20, i19, obj)) {
                        jVar.U(F(j5, obj), i20);
                        break;
                    }
                    break;
                case 54:
                    if (u(i20, i19, obj)) {
                        jVar.b0(F(j5, obj), i20);
                        break;
                    }
                    break;
                case 55:
                    if (u(i20, i19, obj)) {
                        jVar.T(i20, E(j5, obj));
                        break;
                    }
                    break;
                case 56:
                    if (u(i20, i19, obj)) {
                        jVar.Q(F(j5, obj), i20);
                        break;
                    }
                    break;
                case 57:
                    if (u(i20, i19, obj)) {
                        jVar.P(i20, E(j5, obj));
                        break;
                    }
                    break;
                case 58:
                    if (u(i20, i19, obj)) {
                        jVar.L(i20, ((Boolean) p2.c.k(j5, obj)).booleanValue());
                        break;
                    }
                    break;
                case 59:
                    if (u(i20, i19, obj)) {
                        Object object3 = unsafe.getObject(obj, j5);
                        if (object3 instanceof String) {
                            ((u) jVar.f1897b).D0((String) object3, i20);
                            break;
                        } else {
                            jVar.M(i20, (n) object3);
                            break;
                        }
                    }
                    break;
                case 60:
                    if (u(i20, i19, obj)) {
                        jVar.V(i20, q(i19), unsafe.getObject(obj, j5));
                        break;
                    }
                    break;
                case 61:
                    if (u(i20, i19, obj)) {
                        jVar.M(i20, (n) unsafe.getObject(obj, j5));
                        break;
                    }
                    break;
                case 62:
                    if (u(i20, i19, obj)) {
                        jVar.a0(i20, E(j5, obj));
                        break;
                    }
                    break;
                case 63:
                    if (u(i20, i19, obj)) {
                        jVar.O(i20, E(j5, obj));
                        break;
                    }
                    break;
                case 64:
                    if (u(i20, i19, obj)) {
                        jVar.W(i20, E(j5, obj));
                        break;
                    }
                    break;
                case 65:
                    if (u(i20, i19, obj)) {
                        jVar.X(F(j5, obj), i20);
                        break;
                    }
                    break;
                case 66:
                    if (u(i20, i19, obj)) {
                        jVar.Y(i20, E(j5, obj));
                        break;
                    }
                    break;
                case 67:
                    if (u(i20, i19, obj)) {
                        jVar.Z(F(j5, obj), i20);
                        break;
                    }
                    break;
                case 68:
                    if (u(i20, i19, obj)) {
                        jVar.S(i20, q(i19), unsafe.getObject(obj, j5));
                        break;
                    }
                    break;
            }
            iArr = iArr2;
            i8 = length;
            i19 += 3;
            i17 = i5;
            iArr2 = iArr;
            i18 = i6;
            length = i8;
        }
        this.f699l.getClass();
        ((g0) obj).unknownFields.e(jVar);
    }

    @Override // com.google.protobuf.v1
    public final boolean a(Object obj) {
        int i5;
        int i6;
        int i7 = 1048575;
        int i8 = 0;
        int i9 = 0;
        while (i9 < this.f695h) {
            int i10 = this.f694g[i9];
            int[] iArr = this.f689a;
            int i11 = iArr[i10];
            int V = V(i10);
            int i12 = iArr[i10 + 2];
            int i13 = i12 & 1048575;
            int i14 = 1 << (i12 >>> 20);
            if (i13 != i7) {
                if (i13 != 1048575) {
                    i8 = f688o.getInt(obj, i13);
                }
                i6 = i8;
                i5 = i13;
            } else {
                i5 = i7;
                i6 = i8;
            }
            if ((268435456 & V) != 0 && !s(obj, i10, i5, i6, i14)) {
                return false;
            }
            int U = U(V);
            if (U != 9 && U != 17) {
                if (U != 27) {
                    if (U != 60 && U != 68) {
                        if (U != 49) {
                            if (U != 50) {
                                continue;
                            } else {
                                Object k5 = p2.c.k(V & 1048575, obj);
                                this.f700m.getClass();
                                d1 d1Var = (d1) k5;
                                if (!d1Var.isEmpty() && ((x2) ((c1) p(i10)).f662a.c).c == y2.f826l) {
                                    v1 v1Var = null;
                                    for (Object obj2 : d1Var.values()) {
                                        if (v1Var == null) {
                                            v1Var = q1.c.a(obj2.getClass());
                                        }
                                        if (!v1Var.a(obj2)) {
                                            return false;
                                        }
                                    }
                                    continue;
                                }
                            }
                        }
                    } else if (u(i11, i10, obj)) {
                        if (!q(i10).a(p2.c.k(V & 1048575, obj))) {
                            return false;
                        }
                    } else {
                        continue;
                    }
                }
                List list = (List) p2.c.k(V & 1048575, obj);
                if (list.isEmpty()) {
                    continue;
                } else {
                    v1 q3 = q(i10);
                    for (int i15 = 0; i15 < list.size(); i15++) {
                        if (!q3.a(list.get(i15))) {
                            return false;
                        }
                    }
                    continue;
                }
            } else if (s(obj, i10, i5, i6, i14)) {
                if (!q(i10).a(p2.c.k(V & 1048575, obj))) {
                    return false;
                }
            } else {
                continue;
            }
            i9++;
            i7 = i5;
            i8 = i6;
        }
        return true;
    }

    @Override // com.google.protobuf.v1
    public final void b(Object obj, Object obj2) {
        l(obj);
        obj2.getClass();
        int i5 = 0;
        while (true) {
            int[] iArr = this.f689a;
            if (i5 < iArr.length) {
                int V = V(i5);
                long j5 = 1048575 & V;
                int i6 = iArr[i5];
                switch (U(V)) {
                    case 0:
                        if (!r(i5, obj2)) {
                            break;
                        } else {
                            p2.o(obj, j5, p2.c.g(j5, obj2));
                            P(i5, obj);
                            break;
                        }
                    case 1:
                        if (!r(i5, obj2)) {
                            break;
                        } else {
                            p2.p(obj, j5, p2.c.h(j5, obj2));
                            P(i5, obj);
                            break;
                        }
                    case 2:
                        if (!r(i5, obj2)) {
                            break;
                        }
                        p2.r(obj, j5, p2.c.j(j5, obj2));
                        P(i5, obj);
                        break;
                    case 3:
                        if (!r(i5, obj2)) {
                            break;
                        }
                        p2.r(obj, j5, p2.c.j(j5, obj2));
                        P(i5, obj);
                        break;
                    case 4:
                        if (!r(i5, obj2)) {
                            break;
                        }
                        p2.q(p2.c.i(j5, obj2), j5, obj);
                        P(i5, obj);
                        break;
                    case 5:
                        if (!r(i5, obj2)) {
                            break;
                        }
                        p2.r(obj, j5, p2.c.j(j5, obj2));
                        P(i5, obj);
                        break;
                    case 6:
                        if (!r(i5, obj2)) {
                            break;
                        }
                        p2.q(p2.c.i(j5, obj2), j5, obj);
                        P(i5, obj);
                        break;
                    case 7:
                        if (!r(i5, obj2)) {
                            break;
                        } else {
                            p2.k(obj, j5, p2.c.d(j5, obj2));
                            P(i5, obj);
                            break;
                        }
                    case 8:
                        if (!r(i5, obj2)) {
                            break;
                        }
                        p2.s(j5, obj, p2.c.k(j5, obj2));
                        P(i5, obj);
                        break;
                    case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    case m2.h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        x(obj, i5, obj2);
                        break;
                    case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        if (!r(i5, obj2)) {
                            break;
                        }
                        p2.s(j5, obj, p2.c.k(j5, obj2));
                        P(i5, obj);
                        break;
                    case 11:
                        if (!r(i5, obj2)) {
                            break;
                        }
                        p2.q(p2.c.i(j5, obj2), j5, obj);
                        P(i5, obj);
                        break;
                    case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        if (!r(i5, obj2)) {
                            break;
                        }
                        p2.q(p2.c.i(j5, obj2), j5, obj);
                        P(i5, obj);
                        break;
                    case 13:
                        if (!r(i5, obj2)) {
                            break;
                        }
                        p2.q(p2.c.i(j5, obj2), j5, obj);
                        P(i5, obj);
                        break;
                    case 14:
                        if (!r(i5, obj2)) {
                            break;
                        }
                        p2.r(obj, j5, p2.c.j(j5, obj2));
                        P(i5, obj);
                        break;
                    case 15:
                        if (!r(i5, obj2)) {
                            break;
                        }
                        p2.q(p2.c.i(j5, obj2), j5, obj);
                        P(i5, obj);
                        break;
                    case 16:
                        if (!r(i5, obj2)) {
                            break;
                        }
                        p2.r(obj, j5, p2.c.j(j5, obj2));
                        P(i5, obj);
                        break;
                    case m2.h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        this.f698k.b(j5, obj, obj2);
                        break;
                    case 50:
                        Class cls = w1.f801a;
                        o2 o2Var = p2.c;
                        Object k5 = o2Var.k(j5, obj);
                        Object k6 = o2Var.k(j5, obj2);
                        this.f700m.getClass();
                        p2.s(j5, obj, e1.e(k5, k6));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                        if (!u(i6, i5, obj2)) {
                            break;
                        }
                        p2.s(j5, obj, p2.c.k(j5, obj2));
                        Q(i6, i5, obj);
                        break;
                    case 60:
                    case 68:
                        y(obj, i5, obj2);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (!u(i6, i5, obj2)) {
                            break;
                        }
                        p2.s(j5, obj, p2.c.k(j5, obj2));
                        Q(i6, i5, obj);
                        break;
                }
                i5 += 3;
            } else {
                w1.A(this.f699l, obj, obj2);
                return;
            }
        }
    }

    @Override // com.google.protobuf.v1
    public final void c(Object obj, o.d dVar, x xVar) {
        xVar.getClass();
        l(obj);
        v(this.f699l, obj, dVar, xVar);
    }

    @Override // com.google.protobuf.v1
    public final void d(Object obj, l0.j jVar) {
        jVar.getClass();
        W(obj, jVar);
    }

    @Override // com.google.protobuf.v1
    public final boolean e(Object obj, Object obj2) {
        o2 o2Var;
        Object k5;
        int[] iArr = this.f689a;
        int length = iArr.length;
        for (int i5 = 0; i5 < length; i5 += 3) {
            int V = V(i5);
            long j5 = V & 1048575;
            switch (U(V)) {
                case 0:
                    if (k(obj, i5, obj2)) {
                        o2 o2Var2 = p2.c;
                        if (Double.doubleToLongBits(o2Var2.g(j5, obj)) == Double.doubleToLongBits(o2Var2.g(j5, obj2))) {
                            continue;
                        }
                    }
                    return false;
                case 1:
                    if (k(obj, i5, obj2)) {
                        o2 o2Var3 = p2.c;
                        if (Float.floatToIntBits(o2Var3.h(j5, obj)) == Float.floatToIntBits(o2Var3.h(j5, obj2))) {
                            continue;
                        }
                    }
                    return false;
                case 2:
                    if (k(obj, i5, obj2)) {
                        o2 o2Var4 = p2.c;
                        if (o2Var4.j(j5, obj) == o2Var4.j(j5, obj2)) {
                            continue;
                        }
                    }
                    return false;
                case 3:
                    if (k(obj, i5, obj2)) {
                        o2 o2Var5 = p2.c;
                        if (o2Var5.j(j5, obj) == o2Var5.j(j5, obj2)) {
                            continue;
                        }
                    }
                    return false;
                case 4:
                    if (k(obj, i5, obj2)) {
                        o2 o2Var6 = p2.c;
                        if (o2Var6.i(j5, obj) == o2Var6.i(j5, obj2)) {
                            continue;
                        }
                    }
                    return false;
                case 5:
                    if (k(obj, i5, obj2)) {
                        o2 o2Var7 = p2.c;
                        if (o2Var7.j(j5, obj) == o2Var7.j(j5, obj2)) {
                            continue;
                        }
                    }
                    return false;
                case 6:
                    if (k(obj, i5, obj2)) {
                        o2 o2Var8 = p2.c;
                        if (o2Var8.i(j5, obj) == o2Var8.i(j5, obj2)) {
                            continue;
                        }
                    }
                    return false;
                case 7:
                    if (k(obj, i5, obj2)) {
                        o2 o2Var9 = p2.c;
                        if (o2Var9.d(j5, obj) == o2Var9.d(j5, obj2)) {
                            continue;
                        }
                    }
                    return false;
                case 8:
                    if (k(obj, i5, obj2)) {
                        o2 o2Var10 = p2.c;
                        if (w1.B(o2Var10.k(j5, obj), o2Var10.k(j5, obj2))) {
                            continue;
                        }
                    }
                    return false;
                case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    if (k(obj, i5, obj2)) {
                        o2 o2Var11 = p2.c;
                        if (w1.B(o2Var11.k(j5, obj), o2Var11.k(j5, obj2))) {
                            continue;
                        }
                    }
                    return false;
                case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    if (k(obj, i5, obj2)) {
                        o2 o2Var12 = p2.c;
                        if (w1.B(o2Var12.k(j5, obj), o2Var12.k(j5, obj2))) {
                            continue;
                        }
                    }
                    return false;
                case 11:
                    if (k(obj, i5, obj2)) {
                        o2 o2Var13 = p2.c;
                        if (o2Var13.i(j5, obj) == o2Var13.i(j5, obj2)) {
                            continue;
                        }
                    }
                    return false;
                case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                    if (k(obj, i5, obj2)) {
                        o2 o2Var14 = p2.c;
                        if (o2Var14.i(j5, obj) == o2Var14.i(j5, obj2)) {
                            continue;
                        }
                    }
                    return false;
                case 13:
                    if (k(obj, i5, obj2)) {
                        o2 o2Var15 = p2.c;
                        if (o2Var15.i(j5, obj) == o2Var15.i(j5, obj2)) {
                            continue;
                        }
                    }
                    return false;
                case 14:
                    if (k(obj, i5, obj2)) {
                        o2 o2Var16 = p2.c;
                        if (o2Var16.j(j5, obj) == o2Var16.j(j5, obj2)) {
                            continue;
                        }
                    }
                    return false;
                case 15:
                    if (k(obj, i5, obj2)) {
                        o2 o2Var17 = p2.c;
                        if (o2Var17.i(j5, obj) == o2Var17.i(j5, obj2)) {
                            continue;
                        }
                    }
                    return false;
                case 16:
                    if (k(obj, i5, obj2)) {
                        o2 o2Var18 = p2.c;
                        if (o2Var18.j(j5, obj) == o2Var18.j(j5, obj2)) {
                            continue;
                        }
                    }
                    return false;
                case m2.h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    if (k(obj, i5, obj2)) {
                        o2 o2Var19 = p2.c;
                        if (w1.B(o2Var19.k(j5, obj), o2Var19.k(j5, obj2))) {
                            continue;
                        }
                    }
                    return false;
                case m2.h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    o2Var = p2.c;
                    k5 = o2Var.k(j5, obj);
                    break;
                case 50:
                    o2Var = p2.c;
                    k5 = o2Var.k(j5, obj);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long j6 = iArr[i5 + 2] & 1048575;
                    o2 o2Var20 = p2.c;
                    if (o2Var20.i(j6, obj) == o2Var20.i(j6, obj2) && w1.B(o2Var20.k(j5, obj), o2Var20.k(j5, obj2))) {
                        continue;
                    }
                    return false;
                default:
            }
            if (!w1.B(k5, o2Var.k(j5, obj2))) {
                return false;
            }
        }
        this.f699l.getClass();
        if (!((g0) obj).unknownFields.equals(((g0) obj2).unknownFields)) {
            return false;
        }
        return true;
    }

    @Override // com.google.protobuf.v1
    public final void f(Object obj, byte[] bArr, int i5, int i6, f fVar) {
        H(obj, bArr, i5, i6, 0, fVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:175:0x03b8, code lost:
        if ((r0 instanceof com.google.protobuf.n) != false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f0, code lost:
        if ((r0 instanceof com.google.protobuf.n) != false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f2, code lost:
        r0 = com.google.protobuf.u.U(r12, (com.google.protobuf.n) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f8, code lost:
        r11 = r0 + r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00fc, code lost:
        r0 = com.google.protobuf.u.i0((java.lang.String) r0, r12);
     */
    @Override // com.google.protobuf.v1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int g(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 1258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.j1.g(java.lang.Object):int");
    }

    @Override // com.google.protobuf.v1
    public final g0 h() {
        this.f697j.getClass();
        return ((g0) this.f692e).q();
    }

    @Override // com.google.protobuf.v1
    public final void i(Object obj) {
        if (!t(obj)) {
            return;
        }
        if (obj instanceof g0) {
            g0 g0Var = (g0) obj;
            g0Var.h();
            g0Var.g();
            g0Var.o();
        }
        int[] iArr = this.f689a;
        int length = iArr.length;
        for (int i5 = 0; i5 < length; i5 += 3) {
            int V = V(i5);
            long j5 = 1048575 & V;
            int U = U(V);
            Unsafe unsafe = f688o;
            if (U != 9) {
                if (U != 60 && U != 68) {
                    switch (U) {
                        case m2.h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            this.f698k.a(j5, obj);
                            break;
                        case 50:
                            Object object = unsafe.getObject(obj, j5);
                            if (object != null) {
                                this.f700m.getClass();
                                e1.g(object);
                                unsafe.putObject(obj, j5, object);
                                break;
                            } else {
                                break;
                            }
                    }
                } else {
                    if (!u(iArr[i5], i5, obj)) {
                    }
                    q(i5).i(unsafe.getObject(obj, j5));
                }
            }
            if (!r(i5, obj)) {
            }
            q(i5).i(unsafe.getObject(obj, j5));
        }
        this.f699l.getClass();
        i2.b(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b2, code lost:
        if (r4 != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b4, code lost:
        r8 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b6, code lost:
        r3 = r8 + r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0123, code lost:
        if (r4 != null) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0125, code lost:
        r10 = r4.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0129, code lost:
        r3 = (r3 * 53) + r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0158, code lost:
        if (r4 != null) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0169, code lost:
        if (r4 != false) goto L51;
     */
    @Override // com.google.protobuf.v1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int j(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.j1.j(java.lang.Object):int");
    }

    public final boolean k(Object obj, int i5, Object obj2) {
        return r(i5, obj) == r(i5, obj2);
    }

    public final void n(Object obj, int i5, Object obj2) {
        int i6 = this.f689a[i5];
        if (p2.c.k(V(i5) & 1048575, obj) == null) {
            return;
        }
        o(i5);
    }

    public final void o(int i5) {
        a2.l.u(this.f690b[((i5 / 3) * 2) + 1]);
    }

    public final Object p(int i5) {
        return this.f690b[(i5 / 3) * 2];
    }

    public final v1 q(int i5) {
        int i6 = (i5 / 3) * 2;
        Object[] objArr = this.f690b;
        v1 v1Var = (v1) objArr[i6];
        if (v1Var != null) {
            return v1Var;
        }
        v1 a6 = q1.c.a((Class) objArr[i6 + 1]);
        objArr[i6] = a6;
        return a6;
    }

    public final boolean r(int i5, Object obj) {
        int i6 = this.f689a[i5 + 2];
        long j5 = i6 & 1048575;
        if (j5 == 1048575) {
            int V = V(i5);
            long j6 = V & 1048575;
            switch (U(V)) {
                case 0:
                    if (Double.doubleToRawLongBits(p2.c.g(j6, obj)) == 0) {
                        return false;
                    }
                    return true;
                case 1:
                    if (Float.floatToRawIntBits(p2.c.h(j6, obj)) == 0) {
                        return false;
                    }
                    return true;
                case 2:
                    if (p2.c.j(j6, obj) == 0) {
                        return false;
                    }
                    return true;
                case 3:
                    if (p2.c.j(j6, obj) == 0) {
                        return false;
                    }
                    return true;
                case 4:
                    if (p2.c.i(j6, obj) == 0) {
                        return false;
                    }
                    return true;
                case 5:
                    if (p2.c.j(j6, obj) == 0) {
                        return false;
                    }
                    return true;
                case 6:
                    if (p2.c.i(j6, obj) == 0) {
                        return false;
                    }
                    return true;
                case 7:
                    return p2.c.d(j6, obj);
                case 8:
                    Object k5 = p2.c.k(j6, obj);
                    if (k5 instanceof String) {
                        return !((String) k5).isEmpty();
                    }
                    if (k5 instanceof n) {
                        return !n.f712d.equals(k5);
                    }
                    throw new IllegalArgumentException();
                case m2.h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    if (p2.c.k(j6, obj) == null) {
                        return false;
                    }
                    return true;
                case m2.h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    return !n.f712d.equals(p2.c.k(j6, obj));
                case 11:
                    if (p2.c.i(j6, obj) == 0) {
                        return false;
                    }
                    return true;
                case m2.a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                    if (p2.c.i(j6, obj) == 0) {
                        return false;
                    }
                    return true;
                case 13:
                    if (p2.c.i(j6, obj) == 0) {
                        return false;
                    }
                    return true;
                case 14:
                    if (p2.c.j(j6, obj) == 0) {
                        return false;
                    }
                    return true;
                case 15:
                    if (p2.c.i(j6, obj) == 0) {
                        return false;
                    }
                    return true;
                case 16:
                    if (p2.c.j(j6, obj) == 0) {
                        return false;
                    }
                    return true;
                case m2.h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    if (p2.c.k(j6, obj) == null) {
                        return false;
                    }
                    return true;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i6 >>> 20)) & p2.c.i(j5, obj)) == 0) {
            return false;
        } else {
            return true;
        }
    }

    public final boolean s(Object obj, int i5, int i6, int i7, int i8) {
        return i6 == 1048575 ? r(i5, obj) : (i7 & i8) != 0;
    }

    public final boolean u(int i5, int i6, Object obj) {
        if (p2.c.i(this.f689a[i6 + 2] & 1048575, obj) == i5) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x064c A[Catch: all -> 0x0670, TryCatch #0 {all -> 0x0670, blocks: (B:49:0x00c5, B:50:0x00d9, B:140:0x0647, B:142:0x064c, B:143:0x0651, B:51:0x00de, B:52:0x00f7, B:53:0x0111, B:54:0x012b, B:55:0x0147, B:56:0x0161, B:57:0x0172, B:58:0x018c, B:59:0x0195, B:60:0x01af, B:61:0x01ca, B:62:0x01e5, B:63:0x01ff, B:64:0x0219, B:65:0x0233, B:66:0x024e, B:67:0x0269, B:68:0x027e, B:70:0x0294, B:71:0x0299, B:72:0x02a6, B:73:0x02ab, B:74:0x02b8, B:75:0x02bd, B:76:0x02ca, B:77:0x02cf, B:78:0x02dc, B:79:0x02e1, B:80:0x02f4, B:81:0x02f9, B:82:0x0306, B:83:0x030b, B:84:0x0318, B:85:0x031d, B:86:0x032a, B:87:0x032f, B:88:0x033c, B:89:0x0341, B:90:0x034e, B:91:0x0353, B:92:0x0360, B:93:0x0365, B:94:0x0372, B:95:0x0377, B:96:0x0384, B:97:0x0389, B:98:0x0396, B:99:0x039b, B:100:0x03aa, B:101:0x03b9, B:102:0x03c8, B:103:0x03d7, B:104:0x03ec, B:105:0x03fb, B:106:0x040d, B:107:0x0424, B:108:0x042e, B:109:0x043d, B:110:0x044c, B:111:0x045b, B:112:0x046a, B:113:0x0479, B:114:0x0488, B:115:0x0497, B:116:0x04a6, B:117:0x04bc, B:118:0x04c1, B:119:0x04d6, B:120:0x04db, B:121:0x04f1, B:122:0x0508, B:123:0x051f, B:124:0x0538, B:125:0x054e, B:126:0x0560, B:127:0x0578, B:128:0x0582, B:129:0x0599, B:130:0x05b1, B:131:0x05c9, B:132:0x05e0, B:133:0x05f7, B:134:0x060e, B:135:0x0626), top: B:163:0x00c5 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0657 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v(com.google.protobuf.i2 r19, java.lang.Object r20, o.d r21, com.google.protobuf.x r22) {
        /*
            Method dump skipped, instructions count: 1818
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.j1.v(com.google.protobuf.i2, java.lang.Object, o.d, com.google.protobuf.x):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a0, code lost:
        r10.put(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a3, code lost:
        r1.g(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a6, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w(java.lang.Object r9, int r10, java.lang.Object r11, com.google.protobuf.x r12, o.d r13) {
        /*
            r8 = this;
            int r10 = r8.V(r10)
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r10 = r10 & r0
            long r0 = (long) r10
            com.google.protobuf.o2 r10 = com.google.protobuf.p2.c
            java.lang.Object r10 = r10.k(r0, r9)
            com.google.protobuf.e1 r2 = r8.f700m
            r2.getClass()
            if (r10 != 0) goto L20
            com.google.protobuf.d1 r10 = com.google.protobuf.d1.f670d
            com.google.protobuf.d1 r10 = r10.c()
            com.google.protobuf.p2.s(r0, r9, r10)
            goto L33
        L20:
            boolean r3 = com.google.protobuf.e1.d(r10)
            if (r3 == 0) goto L33
            com.google.protobuf.d1 r3 = com.google.protobuf.d1.f670d
            com.google.protobuf.d1 r3 = r3.c()
            com.google.protobuf.e1.e(r3, r10)
            com.google.protobuf.p2.s(r0, r9, r3)
            r10 = r3
        L33:
            r2.getClass()
            com.google.protobuf.d1 r10 = (com.google.protobuf.d1) r10
            com.google.protobuf.c1 r11 = (com.google.protobuf.c1) r11
            q.w r9 = r11.f662a
            r11 = 2
            r13.x(r11)
            java.lang.Object r0 = r13.f2165d
            r1 = r0
            com.google.protobuf.r r1 = (com.google.protobuf.r) r1
            int r2 = r1.y()
            int r2 = r1.h(r2)
            java.lang.Object r3 = r9.f2502b
            java.lang.Object r4 = r9.f2503d
        L51:
            int r5 = r13.a()     // Catch: java.lang.Throwable -> L78
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r5 == r6) goto La0
            r6 = r0
            com.google.protobuf.r r6 = (com.google.protobuf.r) r6     // Catch: java.lang.Throwable -> L78
            boolean r6 = r6.e()     // Catch: java.lang.Throwable -> L78
            if (r6 == 0) goto L64
            goto La0
        L64:
            r6 = 1
            java.lang.String r7 = "Unable to parse map entry."
            if (r5 == r6) goto L89
            if (r5 == r11) goto L7a
            boolean r5 = r13.z()     // Catch: java.lang.Throwable -> L78 com.google.protobuf.p0 -> L93
            if (r5 == 0) goto L72
            goto L51
        L72:
            com.google.protobuf.q0 r5 = new com.google.protobuf.q0     // Catch: java.lang.Throwable -> L78 com.google.protobuf.p0 -> L93
            r5.<init>(r7)     // Catch: java.lang.Throwable -> L78 com.google.protobuf.p0 -> L93
            throw r5     // Catch: java.lang.Throwable -> L78 com.google.protobuf.p0 -> L93
        L78:
            r9 = move-exception
            goto La7
        L7a:
            java.lang.Object r5 = r9.c     // Catch: java.lang.Throwable -> L78 com.google.protobuf.p0 -> L93
            com.google.protobuf.x2 r5 = (com.google.protobuf.x2) r5     // Catch: java.lang.Throwable -> L78 com.google.protobuf.p0 -> L93
            java.lang.Object r6 = r9.f2503d     // Catch: java.lang.Throwable -> L78 com.google.protobuf.p0 -> L93
            java.lang.Class r6 = r6.getClass()     // Catch: java.lang.Throwable -> L78 com.google.protobuf.p0 -> L93
            java.lang.Object r4 = r13.j(r5, r6, r12)     // Catch: java.lang.Throwable -> L78 com.google.protobuf.p0 -> L93
            goto L51
        L89:
            java.lang.Object r5 = r9.f2501a     // Catch: java.lang.Throwable -> L78 com.google.protobuf.p0 -> L93
            com.google.protobuf.x2 r5 = (com.google.protobuf.x2) r5     // Catch: java.lang.Throwable -> L78 com.google.protobuf.p0 -> L93
            r6 = 0
            java.lang.Object r3 = r13.j(r5, r6, r6)     // Catch: java.lang.Throwable -> L78 com.google.protobuf.p0 -> L93
            goto L51
        L93:
            boolean r5 = r13.z()     // Catch: java.lang.Throwable -> L78
            if (r5 == 0) goto L9a
            goto L51
        L9a:
            com.google.protobuf.q0 r9 = new com.google.protobuf.q0     // Catch: java.lang.Throwable -> L78
            r9.<init>(r7)     // Catch: java.lang.Throwable -> L78
            throw r9     // Catch: java.lang.Throwable -> L78
        La0:
            r10.put(r3, r4)     // Catch: java.lang.Throwable -> L78
            r1.g(r2)
            return
        La7:
            r1.g(r2)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.j1.w(java.lang.Object, int, java.lang.Object, com.google.protobuf.x, o.d):void");
    }

    public final void x(Object obj, int i5, Object obj2) {
        if (!r(i5, obj2)) {
            return;
        }
        long V = V(i5) & 1048575;
        Unsafe unsafe = f688o;
        Object object = unsafe.getObject(obj2, V);
        if (object != null) {
            v1 q3 = q(i5);
            if (!r(i5, obj)) {
                if (!t(object)) {
                    unsafe.putObject(obj, V, object);
                } else {
                    g0 h5 = q3.h();
                    q3.b(h5, object);
                    unsafe.putObject(obj, V, h5);
                }
                P(i5, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, V);
            if (!t(object2)) {
                g0 h6 = q3.h();
                q3.b(h6, object2);
                unsafe.putObject(obj, V, h6);
                object2 = h6;
            }
            q3.b(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + this.f689a[i5] + " is present but null: " + obj2);
    }

    public final void y(Object obj, int i5, Object obj2) {
        int[] iArr;
        int i6 = this.f689a[i5];
        if (!u(i6, i5, obj2)) {
            return;
        }
        long V = V(i5) & 1048575;
        Unsafe unsafe = f688o;
        Object object = unsafe.getObject(obj2, V);
        if (object != null) {
            v1 q3 = q(i5);
            if (!u(i6, i5, obj)) {
                if (!t(object)) {
                    unsafe.putObject(obj, V, object);
                } else {
                    g0 h5 = q3.h();
                    q3.b(h5, object);
                    unsafe.putObject(obj, V, h5);
                }
                Q(i6, i5, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, V);
            if (!t(object2)) {
                g0 h6 = q3.h();
                q3.b(h6, object2);
                unsafe.putObject(obj, V, h6);
                object2 = h6;
            }
            q3.b(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + iArr[i5] + " is present but null: " + obj2);
    }

    public final Object z(int i5, Object obj) {
        v1 q3 = q(i5);
        long V = V(i5) & 1048575;
        if (!r(i5, obj)) {
            return q3.h();
        }
        Object object = f688o.getObject(obj, V);
        if (t(object)) {
            return object;
        }
        g0 h5 = q3.h();
        if (object != null) {
            q3.b(h5, object);
        }
        return h5;
    }
}
