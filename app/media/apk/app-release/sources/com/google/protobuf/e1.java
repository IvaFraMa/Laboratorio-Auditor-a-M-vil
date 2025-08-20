package com.google.protobuf;

import java.util.Map;
/* loaded from: classes.dex */
public final class e1 {
    public static q.w a(Object obj) {
        return ((c1) obj).f662a;
    }

    public static d1 b(Object obj) {
        return (d1) obj;
    }

    public static int c(Object obj, int i5, Object obj2) {
        d1 d1Var = (d1) obj;
        c1 c1Var = (c1) obj2;
        int i6 = 0;
        if (!d1Var.isEmpty()) {
            for (Map.Entry entry : d1Var.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                c1Var.getClass();
                int k02 = u.k0(i5);
                int a6 = c1.a(c1Var.f662a, key, value);
                i6 += u.m0(a6) + a6 + k02;
            }
        }
        return i6;
    }

    public static boolean d(Object obj) {
        return !((d1) obj).c;
    }

    public static d1 e(Object obj, Object obj2) {
        d1 d1Var = (d1) obj;
        d1 d1Var2 = (d1) obj2;
        if (!d1Var2.isEmpty()) {
            if (!d1Var.c) {
                d1Var = d1Var.c();
            }
            d1Var.b();
            if (!d1Var2.isEmpty()) {
                d1Var.putAll(d1Var2);
            }
        }
        return d1Var;
    }

    public static d1 f() {
        return d1.f670d.c();
    }

    public static void g(Object obj) {
        ((d1) obj).c = false;
    }
}
