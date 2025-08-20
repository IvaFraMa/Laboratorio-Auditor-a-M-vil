package v3;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class h0 extends SocketAddress {

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ int f3196g = 0;
    public final SocketAddress c;

    /* renamed from: d  reason: collision with root package name */
    public final InetSocketAddress f3197d;

    /* renamed from: e  reason: collision with root package name */
    public final String f3198e;

    /* renamed from: f  reason: collision with root package name */
    public final String f3199f;

    public h0(SocketAddress socketAddress, InetSocketAddress inetSocketAddress, String str, String str2) {
        m2.d0.j(socketAddress, "proxyAddress");
        m2.d0.j(inetSocketAddress, "targetAddress");
        if (socketAddress instanceof InetSocketAddress) {
            m2.d0.m(socketAddress, "The proxy address %s is not resolved", !((InetSocketAddress) socketAddress).isUnresolved());
        }
        this.c = socketAddress;
        this.f3197d = inetSocketAddress;
        this.f3198e = str;
        this.f3199f = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h0) {
            h0 h0Var = (h0) obj;
            return x4.x.n(this.c, h0Var.c) && x4.x.n(this.f3197d, h0Var.f3197d) && x4.x.n(this.f3198e, h0Var.f3198e) && x4.x.n(this.f3199f, h0Var.f3199f);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.c, this.f3197d, this.f3198e, this.f3199f});
    }

    public final String toString() {
        g1.f C = m2.d0.C(this);
        C.b(this.c, "proxyAddr");
        C.b(this.f3197d, "targetAddr");
        C.b(this.f3198e, "username");
        C.c("hasPassword", this.f3199f != null);
        return C.toString();
    }
}
