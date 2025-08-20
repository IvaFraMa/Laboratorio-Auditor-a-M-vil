package com.google.protobuf;
/* loaded from: classes.dex */
public final class a1 implements h1 {

    /* renamed from: a  reason: collision with root package name */
    public h1[] f651a;

    @Override // com.google.protobuf.h1
    public final boolean a(Class cls) {
        for (h1 h1Var : this.f651a) {
            if (h1Var.a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.protobuf.h1
    public final g1 b(Class cls) {
        h1[] h1VarArr;
        for (h1 h1Var : this.f651a) {
            if (h1Var.a(cls)) {
                return h1Var.b(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
