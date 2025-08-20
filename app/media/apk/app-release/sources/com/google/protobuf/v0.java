package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class v0 extends x0 {
    public static final Class c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    public static List d(int i5, long j5, Object obj) {
        List c6;
        t0 t0Var;
        List list = (List) p2.c.k(j5, obj);
        if (list.isEmpty()) {
            if (list instanceof u0) {
                c6 = new t0(i5);
            } else if ((list instanceof p1) && (list instanceof n0)) {
                c6 = ((n0) list).c(i5);
            } else {
                c6 = new ArrayList(i5);
            }
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                ArrayList arrayList = new ArrayList(list.size() + i5);
                arrayList.addAll(list);
                t0Var = arrayList;
            } else if (list instanceof k2) {
                t0 t0Var2 = new t0(list.size() + i5);
                t0Var2.addAll((k2) list);
                t0Var = t0Var2;
            } else if ((list instanceof p1) && (list instanceof n0)) {
                n0 n0Var = (n0) list;
                if (!((c) n0Var).c) {
                    c6 = n0Var.c(list.size() + i5);
                } else {
                    return list;
                }
            } else {
                return list;
            }
            p2.s(j5, obj, t0Var);
            return t0Var;
        }
        p2.s(j5, obj, c6);
        return c6;
    }

    @Override // com.google.protobuf.x0
    public final void a(long j5, Object obj) {
        Object unmodifiableList;
        List list = (List) p2.c.k(j5, obj);
        if (list instanceof u0) {
            unmodifiableList = ((u0) list).a();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof p1) && (list instanceof n0)) {
                c cVar = (c) ((n0) list);
                boolean z5 = cVar.c;
                if (z5 && z5) {
                    cVar.c = false;
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        p2.s(j5, obj, unmodifiableList);
    }

    @Override // com.google.protobuf.x0
    public final void b(long j5, Object obj, Object obj2) {
        List list = (List) p2.c.k(j5, obj2);
        List d6 = d(list.size(), j5, obj);
        int size = d6.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            d6.addAll(list);
        }
        if (size > 0) {
            list = d6;
        }
        p2.s(j5, obj, list);
    }

    @Override // com.google.protobuf.x0
    public final List c(long j5, Object obj) {
        return d(10, j5, obj);
    }
}
