package com.google.protobuf;
/* loaded from: classes.dex */
public final class d0 implements h1 {

    /* renamed from: a  reason: collision with root package name */
    public static final d0 f669a = new Object();

    @Override // com.google.protobuf.h1
    public final boolean a(Class cls) {
        return g0.class.isAssignableFrom(cls);
    }

    @Override // com.google.protobuf.h1
    public final g1 b(Class cls) {
        if (g0.class.isAssignableFrom(cls)) {
            try {
                return (g1) g0.k(cls.asSubclass(g0.class)).j(3);
            } catch (Exception e6) {
                throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e6);
            }
        }
        throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
    }
}
