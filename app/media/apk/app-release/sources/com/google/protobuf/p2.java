package com.google.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;
/* loaded from: classes.dex */
public abstract class p2 {

    /* renamed from: a  reason: collision with root package name */
    public static final Unsafe f737a;

    /* renamed from: b  reason: collision with root package name */
    public static final Class f738b;
    public static final o2 c;

    /* renamed from: d  reason: collision with root package name */
    public static final boolean f739d;

    /* renamed from: e  reason: collision with root package name */
    public static final boolean f740e;

    /* renamed from: f  reason: collision with root package name */
    public static final long f741f;

    /* renamed from: g  reason: collision with root package name */
    public static final long f742g;

    /* renamed from: h  reason: collision with root package name */
    public static final boolean f743h;

    static {
        boolean u5;
        boolean t5;
        long j5;
        Unsafe j6 = j();
        f737a = j6;
        f738b = d.f667a;
        boolean f6 = f(Long.TYPE);
        boolean f7 = f(Integer.TYPE);
        boolean z5 = true;
        o2 o2Var = null;
        if (j6 != null) {
            if (d.a()) {
                if (f6) {
                    o2Var = new m2(j6, 1);
                } else if (f7) {
                    o2Var = new m2(j6, 0);
                }
            } else {
                o2Var = new o2(j6);
            }
        }
        c = o2Var;
        if (o2Var == null) {
            u5 = false;
        } else {
            u5 = o2Var.u();
        }
        f739d = u5;
        if (o2Var == null) {
            t5 = false;
        } else {
            t5 = o2Var.t();
        }
        f740e = t5;
        f741f = c(byte[].class);
        c(boolean[].class);
        d(boolean[].class);
        c(int[].class);
        d(int[].class);
        c(long[].class);
        d(long[].class);
        c(float[].class);
        d(float[].class);
        c(double[].class);
        d(double[].class);
        c(Object[].class);
        d(Object[].class);
        Field e6 = e();
        if (e6 != null && o2Var != null) {
            j5 = o2Var.l(e6);
        } else {
            j5 = -1;
        }
        f742g = j5;
        if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) {
            z5 = false;
        }
        f743h = z5;
    }

    public static void a(Throwable th) {
        Logger logger = Logger.getLogger(p2.class.getName());
        Level level = Level.WARNING;
        logger.log(level, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    public static Object b(Class cls) {
        try {
            return f737a.allocateInstance(cls);
        } catch (InstantiationException e6) {
            throw new IllegalStateException(e6);
        }
    }

    public static int c(Class cls) {
        if (f740e) {
            return c.a(cls);
        }
        return -1;
    }

    public static void d(Class cls) {
        if (f740e) {
            c.b(cls);
        }
    }

    public static Field e() {
        Field field;
        Field field2;
        if (d.a()) {
            try {
                field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                field2 = null;
            }
            if (field2 != null) {
                return field2;
            }
        }
        try {
            field = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            field = null;
        }
        if (field == null || field.getType() != Long.TYPE) {
            return null;
        }
        return field;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean f(Class cls) {
        if (d.a()) {
            try {
                Class cls2 = f738b;
                Class cls3 = Boolean.TYPE;
                cls2.getMethod("peekLong", cls, cls3);
                cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
                Class cls4 = Integer.TYPE;
                cls2.getMethod("pokeInt", cls, cls4, cls3);
                cls2.getMethod("peekInt", cls, cls3);
                cls2.getMethod("pokeByte", cls, Byte.TYPE);
                cls2.getMethod("peekByte", cls);
                cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
                cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
        return false;
    }

    public static byte g(byte[] bArr, long j5) {
        return c.f(f741f + j5, bArr);
    }

    public static byte h(long j5, Object obj) {
        return (byte) ((c.i((-4) & j5, obj) >>> ((int) (((~j5) & 3) << 3))) & 255);
    }

    public static byte i(long j5, Object obj) {
        return (byte) ((c.i((-4) & j5, obj) >>> ((int) ((j5 & 3) << 3))) & 255);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.security.PrivilegedExceptionAction] */
    public static Unsafe j() {
        try {
            return (Unsafe) AccessController.doPrivileged((PrivilegedExceptionAction<Object>) new Object());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void k(Object obj, long j5, boolean z5) {
        c.m(obj, j5, z5);
    }

    public static void l(byte[] bArr, long j5, byte b6) {
        c.n(bArr, f741f + j5, b6);
    }

    public static void m(Object obj, long j5, byte b6) {
        long j6 = (-4) & j5;
        int i5 = c.i(j6, obj);
        int i6 = ((~((int) j5)) & 3) << 3;
        q(((255 & b6) << i6) | (i5 & (~(255 << i6))), j6, obj);
    }

    public static void n(Object obj, long j5, byte b6) {
        long j6 = (-4) & j5;
        int i5 = (((int) j5) & 3) << 3;
        q(((255 & b6) << i5) | (c.i(j6, obj) & (~(255 << i5))), j6, obj);
    }

    public static void o(Object obj, long j5, double d6) {
        c.o(obj, j5, d6);
    }

    public static void p(Object obj, long j5, float f6) {
        c.p(obj, j5, f6);
    }

    public static void q(int i5, long j5, Object obj) {
        c.q(i5, j5, obj);
    }

    public static void r(Object obj, long j5, long j6) {
        c.r(obj, j5, j6);
    }

    public static void s(long j5, Object obj, Object obj2) {
        c.s(j5, obj, obj2);
    }
}
