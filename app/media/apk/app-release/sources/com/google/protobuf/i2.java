package com.google.protobuf;

import java.io.IOException;
/* loaded from: classes.dex */
public final class i2 {
    public static h2 a(Object obj) {
        g0 g0Var = (g0) obj;
        h2 h2Var = g0Var.unknownFields;
        if (h2Var == h2.f680f) {
            h2 c = h2.c();
            g0Var.unknownFields = c;
            return c;
        }
        return h2Var;
    }

    public static void b(Object obj) {
        h2 h2Var = ((g0) obj).unknownFields;
        if (h2Var.f684e) {
            h2Var.f684e = false;
        }
    }

    public static boolean c(int i5, o.d dVar, Object obj) {
        int i6 = dVar.f2163a;
        int i7 = i6 >>> 3;
        int i8 = i6 & 7;
        Object obj2 = dVar.f2165d;
        if (i8 != 0) {
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        if (i8 != 4) {
                            if (i8 == 5) {
                                dVar.x(5);
                                ((h2) obj).d(5 | (i7 << 3), Integer.valueOf(((r) obj2).m()));
                                return true;
                            }
                            throw q0.d();
                        }
                        return false;
                    }
                    h2 c = h2.c();
                    int i9 = i7 << 3;
                    int i10 = i9 | 4;
                    int i11 = i5 + 1;
                    if (i11 < 100) {
                        while (dVar.a() != Integer.MAX_VALUE && c(i11, dVar, c)) {
                        }
                        if (i10 == dVar.f2163a) {
                            if (c.f684e) {
                                c.f684e = false;
                            }
                            ((h2) obj).d(i9 | 3, c);
                            return true;
                        }
                        throw q0.a();
                    }
                    throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                ((h2) obj).d((i7 << 3) | 2, dVar.f());
                return true;
            }
            dVar.x(1);
            ((h2) obj).d((i7 << 3) | 1, Long.valueOf(((r) obj2).n()));
            return true;
        }
        dVar.x(0);
        ((h2) obj).d(i7 << 3, Long.valueOf(((r) obj2).q()));
        return true;
    }
}
