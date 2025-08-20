package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public final class q1 {
    public static final q1 c = new q1();

    /* renamed from: b  reason: collision with root package name */
    public final ConcurrentHashMap f753b = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    public final b1 f752a = new b1();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11, types: [com.google.protobuf.k1] */
    /* JADX WARN: Type inference failed for: r4v9, types: [com.google.protobuf.k1] */
    public final v1 a(Class cls) {
        l1 l1Var;
        x0 x0Var;
        i2 i2Var;
        y yVar;
        e1 e1Var;
        j1 B;
        j1 j1Var;
        Class cls2;
        Charset charset = o0.f724a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.f753b;
            v1 v1Var = (v1) concurrentHashMap.get(cls);
            if (v1Var == null) {
                b1 b1Var = this.f752a;
                b1Var.getClass();
                Class cls3 = w1.f801a;
                if (!g0.class.isAssignableFrom(cls) && (cls2 = w1.f801a) != null && !cls2.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
                }
                g1 b6 = b1Var.f659a.b(cls);
                s1 s1Var = (s1) b6;
                if ((s1Var.f784d & 2) == 2) {
                    boolean isAssignableFrom = g0.class.isAssignableFrom(cls);
                    b bVar = s1Var.f782a;
                    if (isAssignableFrom) {
                        j1Var = new k1(w1.c, z.f828a, bVar);
                    } else {
                        i2 i2Var2 = w1.f802b;
                        y yVar2 = z.f829b;
                        if (yVar2 != null) {
                            j1Var = new k1(i2Var2, yVar2, bVar);
                        } else {
                            throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                        }
                    }
                    B = j1Var;
                } else {
                    if (g0.class.isAssignableFrom(cls)) {
                        if (q.c0.d(s1Var.d()) != 1) {
                            l1Var = m1.f710b;
                            x0Var = x0.f806b;
                            i2Var = w1.c;
                            yVar = z.f828a;
                        } else {
                            l1Var = m1.f710b;
                            x0Var = x0.f806b;
                            i2Var = w1.c;
                            yVar = null;
                        }
                        e1Var = f1.f677b;
                    } else if (q.c0.d(s1Var.d()) != 1) {
                        l1Var = m1.f709a;
                        x0Var = x0.f805a;
                        i2 i2Var3 = w1.f802b;
                        yVar = z.f829b;
                        if (yVar != null) {
                            e1Var = f1.f676a;
                            i2Var = i2Var3;
                        } else {
                            throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                        }
                    } else {
                        l1Var = m1.f709a;
                        x0Var = x0.f805a;
                        i2Var = w1.f802b;
                        yVar = null;
                        e1Var = f1.f676a;
                    }
                    B = j1.B(b6, l1Var, x0Var, i2Var, yVar, e1Var);
                }
                v1 v1Var2 = (v1) concurrentHashMap.putIfAbsent(cls, B);
                if (v1Var2 != null) {
                    return v1Var2;
                }
                return B;
            }
            return v1Var;
        }
        throw new NullPointerException("messageType");
    }
}
