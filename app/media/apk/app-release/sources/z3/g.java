package z3;

import java.security.Provider;
import java.util.List;
import javax.net.ssl.SSLSocket;
/* loaded from: classes.dex */
public final class g extends k {

    /* renamed from: e  reason: collision with root package name */
    public final x3.k f4624e;

    /* renamed from: f  reason: collision with root package name */
    public final x3.k f4625f;

    /* renamed from: g  reason: collision with root package name */
    public final x3.k f4626g;

    /* renamed from: h  reason: collision with root package name */
    public final x3.k f4627h;

    /* renamed from: i  reason: collision with root package name */
    public final int f4628i;

    public g(x3.k kVar, x3.k kVar2, x3.k kVar3, x3.k kVar4, Provider provider, int i5) {
        super(provider);
        this.f4624e = kVar;
        this.f4625f = kVar2;
        this.f4626g = kVar3;
        this.f4627h = kVar4;
        this.f4628i = i5;
    }

    @Override // z3.k
    public final void c(SSLSocket sSLSocket, String str, List list) {
        if (str != null) {
            this.f4624e.g(sSLSocket, Boolean.TRUE);
            this.f4625f.g(sSLSocket, str);
        }
        x3.k kVar = this.f4627h;
        kVar.getClass();
        if (kVar.c(sSLSocket.getClass()) != null) {
            kVar.h(sSLSocket, k.b(list));
        }
    }

    @Override // z3.k
    public final String d(SSLSocket sSLSocket) {
        boolean z5;
        byte[] bArr;
        x3.k kVar = this.f4626g;
        kVar.getClass();
        if (kVar.c(sSLSocket.getClass()) != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5 || (bArr = (byte[]) kVar.h(sSLSocket, new Object[0])) == null) {
            return null;
        }
        return new String(bArr, n.f4653b);
    }

    @Override // z3.k
    public final int e() {
        return this.f4628i;
    }
}
