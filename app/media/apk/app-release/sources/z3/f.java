package z3;

import java.lang.reflect.Method;
import java.security.PrivilegedExceptionAction;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
/* loaded from: classes.dex */
public final class f implements PrivilegedExceptionAction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4623a;

    public /* synthetic */ f(int i5) {
        this.f4623a = i5;
    }

    public final Method a() {
        switch (this.f4623a) {
            case 0:
                return SSLEngine.class.getMethod("getApplicationProtocol", new Class[0]);
            case 1:
                return SSLParameters.class.getMethod("setApplicationProtocols", String[].class);
            default:
                return SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]);
        }
    }

    @Override // java.security.PrivilegedExceptionAction
    public final /* bridge */ /* synthetic */ Object run() {
        switch (this.f4623a) {
            case 0:
                return a();
            case 1:
                return a();
            default:
                return a();
        }
    }
}
