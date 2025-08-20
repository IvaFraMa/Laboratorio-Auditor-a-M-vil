package z3;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
/* loaded from: classes.dex */
public final class h extends k {

    /* renamed from: e  reason: collision with root package name */
    public final Method f4629e;

    /* renamed from: f  reason: collision with root package name */
    public final Method f4630f;

    public h(Provider provider, Method method, Method method2) {
        super(provider);
        this.f4629e = method;
        this.f4630f = method2;
    }

    @Override // z3.k
    public final void c(SSLSocket sSLSocket, String str, List list) {
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            l lVar = (l) it.next();
            if (lVar != l.f4641d) {
                arrayList.add(lVar.c);
            }
        }
        try {
            this.f4629e.invoke(sSLParameters, arrayList.toArray(new String[arrayList.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException e6) {
            throw new RuntimeException(e6);
        } catch (InvocationTargetException e7) {
            throw new RuntimeException(e7);
        }
    }

    @Override // z3.k
    public final String d(SSLSocket sSLSocket) {
        try {
            return (String) this.f4630f.invoke(sSLSocket, new Object[0]);
        } catch (IllegalAccessException e6) {
            throw new RuntimeException(e6);
        } catch (InvocationTargetException e7) {
            throw new RuntimeException(e7);
        }
    }

    @Override // z3.k
    public final int e() {
        return 1;
    }
}
