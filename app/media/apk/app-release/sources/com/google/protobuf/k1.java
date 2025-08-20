package com.google.protobuf;
/* loaded from: classes.dex */
public final class k1 implements v1 {

    /* renamed from: a  reason: collision with root package name */
    public final b f706a;

    /* renamed from: b  reason: collision with root package name */
    public final i2 f707b;
    public final y c;

    public k1(i2 i2Var, y yVar, b bVar) {
        this.f707b = i2Var;
        yVar.getClass();
        this.c = yVar;
        this.f706a = bVar;
    }

    @Override // com.google.protobuf.v1
    public final boolean a(Object obj) {
        this.c.getClass();
        a2.l.u(obj);
        throw null;
    }

    @Override // com.google.protobuf.v1
    public final void b(Object obj, Object obj2) {
        w1.A(this.f707b, obj, obj2);
    }

    @Override // com.google.protobuf.v1
    public final void c(Object obj, o.d dVar, x xVar) {
        this.f707b.getClass();
        i2.a(obj);
        this.c.getClass();
        a2.l.u(obj);
        throw null;
    }

    @Override // com.google.protobuf.v1
    public final void d(Object obj, l0.j jVar) {
        this.c.getClass();
        a2.l.u(obj);
        throw null;
    }

    @Override // com.google.protobuf.v1
    public final boolean e(Object obj, Object obj2) {
        i2 i2Var = this.f707b;
        i2Var.getClass();
        h2 h2Var = ((g0) obj).unknownFields;
        i2Var.getClass();
        if (!h2Var.equals(((g0) obj2).unknownFields)) {
            return false;
        }
        return true;
    }

    @Override // com.google.protobuf.v1
    public final void f(Object obj, byte[] bArr, int i5, int i6, f fVar) {
        g0 g0Var = (g0) obj;
        if (g0Var.unknownFields == h2.f680f) {
            g0Var.unknownFields = h2.c();
        }
        a2.l.u(obj);
        throw null;
    }

    @Override // com.google.protobuf.v1
    public final int g(Object obj) {
        this.f707b.getClass();
        h2 h2Var = ((g0) obj).unknownFields;
        int i5 = h2Var.f683d;
        if (i5 == -1) {
            int i6 = 0;
            for (int i7 = 0; i7 < h2Var.f681a; i7++) {
                int l02 = u.l0(2, h2Var.f682b[i7] >>> 3);
                i6 += u.U(3, (n) h2Var.c[i7]) + l02 + (u.k0(1) * 2);
            }
            h2Var.f683d = i6;
            return i6;
        }
        return i5;
    }

    @Override // com.google.protobuf.v1
    public final g0 h() {
        b bVar = this.f706a;
        if (bVar instanceof g0) {
            return ((g0) bVar).q();
        }
        return ((e0) ((g0) bVar).j(5)).c();
    }

    @Override // com.google.protobuf.v1
    public final void i(Object obj) {
        this.f707b.getClass();
        i2.b(obj);
        this.c.getClass();
        a2.l.u(obj);
        throw null;
    }

    @Override // com.google.protobuf.v1
    public final int j(Object obj) {
        this.f707b.getClass();
        return ((g0) obj).unknownFields.hashCode();
    }
}
