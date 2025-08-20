package com.google.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;
/* loaded from: classes.dex */
public final class n2 extends o2 {
    @Override // com.google.protobuf.o2
    public final void c(long j5, byte[] bArr, long j6, long j7) {
        this.f726a.copyMemory((Object) null, j5, bArr, p2.f741f + j6, j7);
    }

    @Override // com.google.protobuf.o2
    public final boolean d(long j5, Object obj) {
        return this.f726a.getBoolean(obj, j5);
    }

    @Override // com.google.protobuf.o2
    public final byte e(long j5) {
        return this.f726a.getByte(j5);
    }

    @Override // com.google.protobuf.o2
    public final byte f(long j5, Object obj) {
        return this.f726a.getByte(obj, j5);
    }

    @Override // com.google.protobuf.o2
    public final double g(long j5, Object obj) {
        return this.f726a.getDouble(obj, j5);
    }

    @Override // com.google.protobuf.o2
    public final float h(long j5, Object obj) {
        return this.f726a.getFloat(obj, j5);
    }

    @Override // com.google.protobuf.o2
    public final void m(Object obj, long j5, boolean z5) {
        this.f726a.putBoolean(obj, j5, z5);
    }

    @Override // com.google.protobuf.o2
    public final void n(Object obj, long j5, byte b6) {
        this.f726a.putByte(obj, j5, b6);
    }

    @Override // com.google.protobuf.o2
    public final void o(Object obj, long j5, double d6) {
        this.f726a.putDouble(obj, j5, d6);
    }

    @Override // com.google.protobuf.o2
    public final void p(Object obj, long j5, float f6) {
        this.f726a.putFloat(obj, j5, f6);
    }

    @Override // com.google.protobuf.o2
    public final boolean t() {
        if (super.t()) {
            try {
                Class<?> cls = this.f726a.getClass();
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getByte", Object.class, cls2);
                cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                cls.getMethod("getBoolean", Object.class, cls2);
                cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                cls.getMethod("getFloat", Object.class, cls2);
                cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                cls.getMethod("getDouble", Object.class, cls2);
                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                return true;
            } catch (Throwable th) {
                p2.a(th);
                return false;
            }
        }
        return false;
    }

    @Override // com.google.protobuf.o2
    public final boolean u() {
        Unsafe unsafe = this.f726a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (p2.e() != null) {
                    try {
                        Class<?> cls3 = unsafe.getClass();
                        cls3.getMethod("getByte", cls2);
                        cls3.getMethod("putByte", cls2, Byte.TYPE);
                        cls3.getMethod("getInt", cls2);
                        cls3.getMethod("putInt", cls2, Integer.TYPE);
                        cls3.getMethod("getLong", cls2);
                        cls3.getMethod("putLong", cls2, cls2);
                        cls3.getMethod("copyMemory", cls2, cls2, cls2);
                        cls3.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                        return true;
                    } catch (Throwable th) {
                        p2.a(th);
                        return false;
                    }
                }
            } catch (Throwable th2) {
                p2.a(th2);
            }
        }
        return false;
    }
}
