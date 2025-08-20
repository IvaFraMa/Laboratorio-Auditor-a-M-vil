package com.google.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public abstract class w1 {

    /* renamed from: a  reason: collision with root package name */
    public static final Class f801a;

    /* renamed from: b  reason: collision with root package name */
    public static final i2 f802b;
    public static final i2 c;

    /* JADX WARN: Type inference failed for: r0v2, types: [com.google.protobuf.i2, java.lang.Object] */
    static {
        Class<?> cls;
        Class<?> cls2;
        i2 i2Var = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f801a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                i2Var = (i2) cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Throwable unused3) {
            }
        }
        f802b = i2Var;
        c = new Object();
    }

    public static void A(i2 i2Var, Object obj, Object obj2) {
        i2Var.getClass();
        g0 g0Var = (g0) obj;
        h2 h2Var = g0Var.unknownFields;
        h2 h2Var2 = ((g0) obj2).unknownFields;
        h2 h2Var3 = h2.f680f;
        if (!h2Var3.equals(h2Var2)) {
            if (h2Var3.equals(h2Var)) {
                int i5 = h2Var.f681a + h2Var2.f681a;
                int[] copyOf = Arrays.copyOf(h2Var.f682b, i5);
                System.arraycopy(h2Var2.f682b, 0, copyOf, h2Var.f681a, h2Var2.f681a);
                Object[] copyOf2 = Arrays.copyOf(h2Var.c, i5);
                System.arraycopy(h2Var2.c, 0, copyOf2, h2Var.f681a, h2Var2.f681a);
                h2Var = new h2(i5, copyOf, copyOf2, true);
            } else {
                h2Var.getClass();
                if (!h2Var2.equals(h2Var3)) {
                    if (h2Var.f684e) {
                        int i6 = h2Var.f681a + h2Var2.f681a;
                        h2Var.a(i6);
                        System.arraycopy(h2Var2.f682b, 0, h2Var.f682b, h2Var.f681a, h2Var2.f681a);
                        System.arraycopy(h2Var2.c, 0, h2Var.c, h2Var.f681a, h2Var2.f681a);
                        h2Var.f681a = i6;
                    } else {
                        throw new UnsupportedOperationException();
                    }
                }
            }
        }
        g0Var.unknownFields = h2Var;
    }

    public static boolean B(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static void C(int i5, List list, l0.j jVar, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i6 = 0;
            if (z5) {
                ((u) jVar.f1897b).F0(i5, 2);
                int i7 = 0;
                for (int i8 = 0; i8 < list.size(); i8++) {
                    ((Boolean) list.get(i8)).booleanValue();
                    Logger logger = u.f792d;
                    i7++;
                }
                ((u) jVar.f1897b).H0(i7);
                while (i6 < list.size()) {
                    ((u) jVar.f1897b).q0(((Boolean) list.get(i6)).booleanValue() ? (byte) 1 : (byte) 0);
                    i6++;
                }
                return;
            }
            jVar.getClass();
            while (i6 < list.size()) {
                ((u) jVar.f1897b).r0(i5, ((Boolean) list.get(i6)).booleanValue());
                i6++;
            }
        }
    }

    public static void D(int i5, List list, l0.j jVar) {
        if (list != null && !list.isEmpty()) {
            jVar.getClass();
            for (int i6 = 0; i6 < list.size(); i6++) {
                ((u) jVar.f1897b).t0(i5, (n) list.get(i6));
            }
        }
    }

    public static void E(int i5, List list, l0.j jVar, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i6 = 0;
            if (z5) {
                ((u) jVar.f1897b).F0(i5, 2);
                int i7 = 0;
                for (int i8 = 0; i8 < list.size(); i8++) {
                    ((Double) list.get(i8)).doubleValue();
                    Logger logger = u.f792d;
                    i7 += 8;
                }
                ((u) jVar.f1897b).H0(i7);
                while (i6 < list.size()) {
                    u uVar = (u) jVar.f1897b;
                    double doubleValue = ((Double) list.get(i6)).doubleValue();
                    uVar.getClass();
                    uVar.y0(Double.doubleToRawLongBits(doubleValue));
                    i6++;
                }
                return;
            }
            jVar.getClass();
            while (i6 < list.size()) {
                u uVar2 = (u) jVar.f1897b;
                double doubleValue2 = ((Double) list.get(i6)).doubleValue();
                uVar2.getClass();
                uVar2.x0(Double.doubleToRawLongBits(doubleValue2), i5);
                i6++;
            }
        }
    }

    public static void F(int i5, List list, l0.j jVar, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i6 = 0;
            if (z5) {
                ((u) jVar.f1897b).F0(i5, 2);
                int i7 = 0;
                for (int i8 = 0; i8 < list.size(); i8++) {
                    i7 += u.c0(((Integer) list.get(i8)).intValue());
                }
                ((u) jVar.f1897b).H0(i7);
                while (i6 < list.size()) {
                    ((u) jVar.f1897b).A0(((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            jVar.getClass();
            while (i6 < list.size()) {
                ((u) jVar.f1897b).z0(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
        }
    }

    public static void G(int i5, List list, l0.j jVar, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i6 = 0;
            if (z5) {
                ((u) jVar.f1897b).F0(i5, 2);
                int i7 = 0;
                for (int i8 = 0; i8 < list.size(); i8++) {
                    ((Integer) list.get(i8)).intValue();
                    Logger logger = u.f792d;
                    i7 += 4;
                }
                ((u) jVar.f1897b).H0(i7);
                while (i6 < list.size()) {
                    ((u) jVar.f1897b).w0(((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            jVar.getClass();
            while (i6 < list.size()) {
                ((u) jVar.f1897b).v0(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
        }
    }

    public static void H(int i5, List list, l0.j jVar, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i6 = 0;
            if (z5) {
                ((u) jVar.f1897b).F0(i5, 2);
                int i7 = 0;
                for (int i8 = 0; i8 < list.size(); i8++) {
                    ((Long) list.get(i8)).longValue();
                    Logger logger = u.f792d;
                    i7 += 8;
                }
                ((u) jVar.f1897b).H0(i7);
                while (i6 < list.size()) {
                    ((u) jVar.f1897b).y0(((Long) list.get(i6)).longValue());
                    i6++;
                }
                return;
            }
            jVar.getClass();
            while (i6 < list.size()) {
                ((u) jVar.f1897b).x0(((Long) list.get(i6)).longValue(), i5);
                i6++;
            }
        }
    }

    public static void I(int i5, List list, l0.j jVar, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i6 = 0;
            if (z5) {
                ((u) jVar.f1897b).F0(i5, 2);
                int i7 = 0;
                for (int i8 = 0; i8 < list.size(); i8++) {
                    ((Float) list.get(i8)).floatValue();
                    Logger logger = u.f792d;
                    i7 += 4;
                }
                ((u) jVar.f1897b).H0(i7);
                while (i6 < list.size()) {
                    u uVar = (u) jVar.f1897b;
                    float floatValue = ((Float) list.get(i6)).floatValue();
                    uVar.getClass();
                    uVar.w0(Float.floatToRawIntBits(floatValue));
                    i6++;
                }
                return;
            }
            jVar.getClass();
            while (i6 < list.size()) {
                u uVar2 = (u) jVar.f1897b;
                float floatValue2 = ((Float) list.get(i6)).floatValue();
                uVar2.getClass();
                uVar2.v0(i5, Float.floatToRawIntBits(floatValue2));
                i6++;
            }
        }
    }

    public static void J(int i5, List list, l0.j jVar, v1 v1Var) {
        if (list != null && !list.isEmpty()) {
            jVar.getClass();
            for (int i6 = 0; i6 < list.size(); i6++) {
                jVar.S(i5, v1Var, list.get(i6));
            }
        }
    }

    public static void K(int i5, List list, l0.j jVar, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i6 = 0;
            if (z5) {
                ((u) jVar.f1897b).F0(i5, 2);
                int i7 = 0;
                for (int i8 = 0; i8 < list.size(); i8++) {
                    i7 += u.c0(((Integer) list.get(i8)).intValue());
                }
                ((u) jVar.f1897b).H0(i7);
                while (i6 < list.size()) {
                    ((u) jVar.f1897b).A0(((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            jVar.getClass();
            while (i6 < list.size()) {
                ((u) jVar.f1897b).z0(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
        }
    }

    public static void L(int i5, List list, l0.j jVar, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i6 = 0;
            if (z5) {
                ((u) jVar.f1897b).F0(i5, 2);
                int i7 = 0;
                for (int i8 = 0; i8 < list.size(); i8++) {
                    i7 += u.o0(((Long) list.get(i8)).longValue());
                }
                ((u) jVar.f1897b).H0(i7);
                while (i6 < list.size()) {
                    ((u) jVar.f1897b).J0(((Long) list.get(i6)).longValue());
                    i6++;
                }
                return;
            }
            jVar.getClass();
            while (i6 < list.size()) {
                ((u) jVar.f1897b).I0(((Long) list.get(i6)).longValue(), i5);
                i6++;
            }
        }
    }

    public static void M(int i5, List list, l0.j jVar, v1 v1Var) {
        if (list != null && !list.isEmpty()) {
            jVar.getClass();
            for (int i6 = 0; i6 < list.size(); i6++) {
                jVar.V(i5, v1Var, list.get(i6));
            }
        }
    }

    public static void N(int i5, List list, l0.j jVar, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i6 = 0;
            if (z5) {
                ((u) jVar.f1897b).F0(i5, 2);
                int i7 = 0;
                for (int i8 = 0; i8 < list.size(); i8++) {
                    ((Integer) list.get(i8)).intValue();
                    Logger logger = u.f792d;
                    i7 += 4;
                }
                ((u) jVar.f1897b).H0(i7);
                while (i6 < list.size()) {
                    ((u) jVar.f1897b).w0(((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            jVar.getClass();
            while (i6 < list.size()) {
                ((u) jVar.f1897b).v0(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
        }
    }

    public static void O(int i5, List list, l0.j jVar, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i6 = 0;
            if (z5) {
                ((u) jVar.f1897b).F0(i5, 2);
                int i7 = 0;
                for (int i8 = 0; i8 < list.size(); i8++) {
                    ((Long) list.get(i8)).longValue();
                    Logger logger = u.f792d;
                    i7 += 8;
                }
                ((u) jVar.f1897b).H0(i7);
                while (i6 < list.size()) {
                    ((u) jVar.f1897b).y0(((Long) list.get(i6)).longValue());
                    i6++;
                }
                return;
            }
            jVar.getClass();
            while (i6 < list.size()) {
                ((u) jVar.f1897b).x0(((Long) list.get(i6)).longValue(), i5);
                i6++;
            }
        }
    }

    public static void P(int i5, List list, l0.j jVar, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i6 = 0;
            if (z5) {
                ((u) jVar.f1897b).F0(i5, 2);
                int i7 = 0;
                for (int i8 = 0; i8 < list.size(); i8++) {
                    int intValue = ((Integer) list.get(i8)).intValue();
                    i7 += u.m0((intValue >> 31) ^ (intValue << 1));
                }
                ((u) jVar.f1897b).H0(i7);
                while (i6 < list.size()) {
                    int intValue2 = ((Integer) list.get(i6)).intValue();
                    ((u) jVar.f1897b).H0((intValue2 >> 31) ^ (intValue2 << 1));
                    i6++;
                }
                return;
            }
            jVar.getClass();
            while (i6 < list.size()) {
                int intValue3 = ((Integer) list.get(i6)).intValue();
                ((u) jVar.f1897b).G0(i5, (intValue3 >> 31) ^ (intValue3 << 1));
                i6++;
            }
        }
    }

    public static void Q(int i5, List list, l0.j jVar, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i6 = 0;
            if (z5) {
                ((u) jVar.f1897b).F0(i5, 2);
                int i7 = 0;
                for (int i8 = 0; i8 < list.size(); i8++) {
                    long longValue = ((Long) list.get(i8)).longValue();
                    i7 += u.o0((longValue >> 63) ^ (longValue << 1));
                }
                ((u) jVar.f1897b).H0(i7);
                while (i6 < list.size()) {
                    long longValue2 = ((Long) list.get(i6)).longValue();
                    ((u) jVar.f1897b).J0((longValue2 >> 63) ^ (longValue2 << 1));
                    i6++;
                }
                return;
            }
            jVar.getClass();
            while (i6 < list.size()) {
                long longValue3 = ((Long) list.get(i6)).longValue();
                ((u) jVar.f1897b).I0((longValue3 >> 63) ^ (longValue3 << 1), i5);
                i6++;
            }
        }
    }

    public static void R(int i5, List list, l0.j jVar) {
        if (list != null && !list.isEmpty()) {
            jVar.getClass();
            int i6 = 0;
            if (list instanceof u0) {
                u0 u0Var = (u0) list;
                while (i6 < list.size()) {
                    Object b6 = u0Var.b(i6);
                    if (b6 instanceof String) {
                        ((u) jVar.f1897b).D0((String) b6, i5);
                    } else {
                        ((u) jVar.f1897b).t0(i5, (n) b6);
                    }
                    i6++;
                }
                return;
            }
            while (i6 < list.size()) {
                ((u) jVar.f1897b).D0((String) list.get(i6), i5);
                i6++;
            }
        }
    }

    public static void S(int i5, List list, l0.j jVar, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i6 = 0;
            if (z5) {
                ((u) jVar.f1897b).F0(i5, 2);
                int i7 = 0;
                for (int i8 = 0; i8 < list.size(); i8++) {
                    i7 += u.m0(((Integer) list.get(i8)).intValue());
                }
                ((u) jVar.f1897b).H0(i7);
                while (i6 < list.size()) {
                    ((u) jVar.f1897b).H0(((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            jVar.getClass();
            while (i6 < list.size()) {
                ((u) jVar.f1897b).G0(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
        }
    }

    public static void T(int i5, List list, l0.j jVar, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i6 = 0;
            if (z5) {
                ((u) jVar.f1897b).F0(i5, 2);
                int i7 = 0;
                for (int i8 = 0; i8 < list.size(); i8++) {
                    i7 += u.o0(((Long) list.get(i8)).longValue());
                }
                ((u) jVar.f1897b).H0(i7);
                while (i6 < list.size()) {
                    ((u) jVar.f1897b).J0(((Long) list.get(i6)).longValue());
                    i6++;
                }
                return;
            }
            jVar.getClass();
            while (i6 < list.size()) {
                ((u) jVar.f1897b).I0(((Long) list.get(i6)).longValue(), i5);
                i6++;
            }
        }
    }

    public static int a(int i5, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return u.T(i5) * size;
    }

    public static int b(List list) {
        return list.size();
    }

    public static int c(int i5, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int k02 = u.k0(i5) * size;
        for (int i6 = 0; i6 < list.size(); i6++) {
            int size2 = ((n) list.get(i6)).size();
            k02 += u.m0(size2) + size2;
        }
        return k02;
    }

    public static int d(int i5, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (u.k0(i5) * size) + e(list);
    }

    public static int e(List list) {
        int i5;
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof k0) {
            k0 k0Var = (k0) list;
            i5 = 0;
            while (i6 < size) {
                k0Var.i(i6);
                i5 += u.c0(k0Var.f704d[i6]);
                i6++;
            }
        } else {
            i5 = 0;
            while (i6 < size) {
                i5 += u.c0(((Integer) list.get(i6)).intValue());
                i6++;
            }
        }
        return i5;
    }

    public static int f(int i5, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return u.X(i5) * size;
    }

    public static int g(List list) {
        return list.size() * 4;
    }

    public static int h(int i5, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return u.Y(i5) * size;
    }

    public static int i(List list) {
        return list.size() * 8;
    }

    public static int j(int i5, List list, v1 v1Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            i6 += u.a0(i5, (b) list.get(i7), v1Var);
        }
        return i6;
    }

    public static int k(int i5, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (u.k0(i5) * size) + l(list);
    }

    public static int l(List list) {
        int i5;
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof k0) {
            k0 k0Var = (k0) list;
            i5 = 0;
            while (i6 < size) {
                k0Var.i(i6);
                i5 += u.c0(k0Var.f704d[i6]);
                i6++;
            }
        } else {
            i5 = 0;
            while (i6 < size) {
                i5 += u.c0(((Integer) list.get(i6)).intValue());
                i6++;
            }
        }
        return i5;
    }

    public static int m(int i5, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (u.k0(i5) * list.size()) + n(list);
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof y0) {
            y0 y0Var = (y0) list;
            if (size <= 0) {
                return 0;
            }
            y0Var.i(0);
            y0Var.getClass();
            throw null;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += u.o0(((Long) list.get(i6)).longValue());
        }
        return i5;
    }

    public static int o(int i5, v1 v1Var, Object obj) {
        int k02 = u.k0(i5);
        int c6 = ((b) obj).c(v1Var);
        return u.m0(c6) + c6 + k02;
    }

    public static int p(int i5, List list, v1 v1Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int k02 = u.k0(i5) * size;
        for (int i6 = 0; i6 < size; i6++) {
            int c6 = ((b) list.get(i6)).c(v1Var);
            k02 += u.m0(c6) + c6;
        }
        return k02;
    }

    public static int q(int i5, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (u.k0(i5) * size) + r(list);
    }

    public static int r(List list) {
        int i5;
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof k0) {
            k0 k0Var = (k0) list;
            i5 = 0;
            while (i6 < size) {
                k0Var.i(i6);
                int i7 = k0Var.f704d[i6];
                i5 += u.m0((i7 >> 31) ^ (i7 << 1));
                i6++;
            }
        } else {
            i5 = 0;
            while (i6 < size) {
                int intValue = ((Integer) list.get(i6)).intValue();
                i5 += u.m0((intValue >> 31) ^ (intValue << 1));
                i6++;
            }
        }
        return i5;
    }

    public static int s(int i5, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (u.k0(i5) * size) + t(list);
    }

    public static int t(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof y0) {
            y0 y0Var = (y0) list;
            if (size <= 0) {
                return 0;
            }
            y0Var.i(0);
            y0Var.getClass();
            throw null;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            long longValue = ((Long) list.get(i6)).longValue();
            i5 += u.o0((longValue >> 63) ^ (longValue << 1));
        }
        return i5;
    }

    public static int u(int i5, List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        int k02 = u.k0(i5) * size;
        if (list instanceof u0) {
            u0 u0Var = (u0) list;
            while (i6 < size) {
                Object b6 = u0Var.b(i6);
                if (b6 instanceof n) {
                    int size2 = ((n) b6).size();
                    k02 = u.m0(size2) + size2 + k02;
                } else {
                    k02 = u.j0((String) b6) + k02;
                }
                i6++;
            }
        } else {
            while (i6 < size) {
                Object obj = list.get(i6);
                if (obj instanceof n) {
                    int size3 = ((n) obj).size();
                    k02 = u.m0(size3) + size3 + k02;
                } else {
                    k02 = u.j0((String) obj) + k02;
                }
                i6++;
            }
        }
        return k02;
    }

    public static int v(int i5, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (u.k0(i5) * size) + w(list);
    }

    public static int w(List list) {
        int i5;
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof k0) {
            k0 k0Var = (k0) list;
            i5 = 0;
            while (i6 < size) {
                k0Var.i(i6);
                i5 += u.m0(k0Var.f704d[i6]);
                i6++;
            }
        } else {
            i5 = 0;
            while (i6 < size) {
                i5 += u.m0(((Integer) list.get(i6)).intValue());
                i6++;
            }
        }
        return i5;
    }

    public static int x(int i5, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (u.k0(i5) * size) + y(list);
    }

    public static int y(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof y0) {
            y0 y0Var = (y0) list;
            if (size <= 0) {
                return 0;
            }
            y0Var.i(0);
            y0Var.getClass();
            throw null;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += u.o0(((Long) list.get(i6)).longValue());
        }
        return i5;
    }

    public static Object z(Object obj, int i5, List list, Object obj2, i2 i2Var) {
        return obj2;
    }
}
