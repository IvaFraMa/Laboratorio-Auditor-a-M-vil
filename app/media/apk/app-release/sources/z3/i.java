package z3;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.security.Provider;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import javax.net.ssl.SSLSocket;
/* loaded from: classes.dex */
public final class i extends k {

    /* renamed from: e  reason: collision with root package name */
    public final Method f4631e;

    /* renamed from: f  reason: collision with root package name */
    public final Method f4632f;

    /* renamed from: g  reason: collision with root package name */
    public final Method f4633g;

    /* renamed from: h  reason: collision with root package name */
    public final Class f4634h;

    /* renamed from: i  reason: collision with root package name */
    public final Class f4635i;

    public i(Method method, Method method2, Method method3, Class cls, Class cls2, Provider provider) {
        super(provider);
        this.f4631e = method;
        this.f4632f = method2;
        this.f4633g = method3;
        this.f4634h = cls;
        this.f4635i = cls2;
    }

    @Override // z3.k
    public final void a(SSLSocket sSLSocket) {
        try {
            this.f4633g.invoke(null, sSLSocket);
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (InvocationTargetException e6) {
            k.f4638b.log(Level.FINE, "Failed to remove SSLSocket from Jetty ALPN", (Throwable) e6);
        }
    }

    @Override // z3.k
    public final void c(SSLSocket sSLSocket, String str, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            l lVar = (l) list.get(i5);
            if (lVar != l.f4641d) {
                arrayList.add(lVar.c);
            }
        }
        try {
            this.f4631e.invoke(null, sSLSocket, Proxy.newProxyInstance(k.class.getClassLoader(), new Class[]{this.f4634h, this.f4635i}, new j(arrayList)));
        } catch (IllegalAccessException e6) {
            throw new AssertionError(e6);
        } catch (InvocationTargetException e7) {
            throw new AssertionError(e7);
        }
    }

    @Override // z3.k
    public final String d(SSLSocket sSLSocket) {
        try {
            j jVar = (j) Proxy.getInvocationHandler(this.f4632f.invoke(null, sSLSocket));
            boolean z5 = jVar.f4637b;
            if (!z5 && jVar.c == null) {
                k.f4638b.log(Level.INFO, "ALPN callback dropped: SPDY and HTTP/2 are disabled. Is alpn-boot on the boot class path?");
                return null;
            } else if (z5) {
                return null;
            } else {
                return jVar.c;
            }
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (InvocationTargetException unused2) {
            throw new AssertionError();
        }
    }

    @Override // z3.k
    public final int e() {
        return 1;
    }
}
