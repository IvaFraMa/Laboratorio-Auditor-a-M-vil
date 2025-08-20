package com.google.protobuf;

import java.util.Collections;
/* loaded from: classes.dex */
public final class x {

    /* renamed from: a  reason: collision with root package name */
    public static volatile x f803a;

    /* renamed from: b  reason: collision with root package name */
    public static final x f804b = new x();

    public x() {
        Collections.emptyMap();
    }

    public static x a() {
        x xVar = f803a;
        if (xVar == null) {
            synchronized (x.class) {
                try {
                    xVar = f803a;
                    if (xVar == null) {
                        Class cls = w.f800a;
                        x xVar2 = null;
                        if (cls != null) {
                            try {
                                xVar2 = (x) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);
                            } catch (Exception unused) {
                            }
                        }
                        if (xVar2 == null) {
                            xVar2 = f804b;
                        }
                        f803a = xVar2;
                        xVar = xVar2;
                    }
                } finally {
                }
            }
        }
        return xVar;
    }
}
