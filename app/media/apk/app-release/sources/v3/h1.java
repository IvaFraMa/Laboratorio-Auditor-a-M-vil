package v3;

import java.io.Serializable;
/* loaded from: classes.dex */
public final class h1 extends g1 {

    /* renamed from: e  reason: collision with root package name */
    public final i1 f3200e;

    public h1(String str, boolean z5, i1 i1Var) {
        super(str, z5, i1Var);
        m2.d0.g(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
        this.f3200e = i1Var;
    }

    @Override // v3.g1
    public final Object a(byte[] bArr) {
        return this.f3200e.b(bArr);
    }

    @Override // v3.g1
    public final byte[] b(Serializable serializable) {
        byte[] a6 = this.f3200e.a(serializable);
        m2.d0.j(a6, "null marshaller.toAsciiString()");
        return a6;
    }
}
