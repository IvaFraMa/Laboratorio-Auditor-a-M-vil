package com.google.protobuf;

import java.util.List;
/* loaded from: classes.dex */
public final class w0 extends x0 {
    @Override // com.google.protobuf.x0
    public final void a(long j5, Object obj) {
        c cVar = (c) ((n0) p2.c.k(j5, obj));
        if (cVar.c) {
            cVar.c = false;
        }
    }

    @Override // com.google.protobuf.x0
    public final void b(long j5, Object obj, Object obj2) {
        o2 o2Var = p2.c;
        n0 n0Var = (n0) o2Var.k(j5, obj);
        n0 n0Var2 = (n0) o2Var.k(j5, obj2);
        int size = n0Var.size();
        int size2 = n0Var2.size();
        if (size > 0 && size2 > 0) {
            if (!((c) n0Var).c) {
                n0Var = n0Var.c(size2 + size);
            }
            n0Var.addAll(n0Var2);
        }
        if (size > 0) {
            n0Var2 = n0Var;
        }
        p2.s(j5, obj, n0Var2);
    }

    @Override // com.google.protobuf.x0
    public final List c(long j5, Object obj) {
        int i5;
        n0 n0Var = (n0) p2.c.k(j5, obj);
        if (!((c) n0Var).c) {
            int size = n0Var.size();
            if (size == 0) {
                i5 = 10;
            } else {
                i5 = size * 2;
            }
            n0 c = n0Var.c(i5);
            p2.s(j5, obj, c);
            return c;
        }
        return n0Var;
    }
}
