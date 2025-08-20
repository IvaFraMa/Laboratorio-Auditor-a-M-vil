package com.google.protobuf;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public abstract class b {
    protected int memoizedHashCode;

    public static void b(List list, n0 n0Var) {
        Charset charset = o0.f724a;
        list.getClass();
        if (list instanceof u0) {
            List e6 = ((u0) list).e();
            u0 u0Var = (u0) n0Var;
            int size = n0Var.size();
            for (Object obj : e6) {
                if (obj == null) {
                    String str = "Element at index " + (u0Var.size() - size) + " is null.";
                    for (int size2 = u0Var.size() - 1; size2 >= size; size2--) {
                        u0Var.remove(size2);
                    }
                    throw new NullPointerException(str);
                } else if (obj instanceof n) {
                    u0Var.d((n) obj);
                } else {
                    u0Var.add((String) obj);
                }
            }
        } else if (list instanceof p1) {
            n0Var.addAll(list);
        } else {
            if (n0Var instanceof ArrayList) {
                ((ArrayList) n0Var).ensureCapacity(list.size() + n0Var.size());
            }
            int size3 = n0Var.size();
            for (Object obj2 : list) {
                if (obj2 == null) {
                    String str2 = "Element at index " + (n0Var.size() - size3) + " is null.";
                    for (int size4 = n0Var.size() - 1; size4 >= size3; size4--) {
                        n0Var.remove(size4);
                    }
                    throw new NullPointerException(str2);
                }
                n0Var.add(obj2);
            }
        }
    }

    public abstract int c(v1 v1Var);

    public final byte[] d() {
        try {
            int c = ((g0) this).c(null);
            byte[] bArr = new byte[c];
            Logger logger = u.f792d;
            s sVar = new s(bArr, 0, c);
            e(sVar);
            if (sVar.K0() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e6) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e6);
        }
    }

    public abstract void e(u uVar);
}
