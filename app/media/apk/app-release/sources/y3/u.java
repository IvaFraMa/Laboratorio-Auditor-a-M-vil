package y3;

import java.io.IOException;
import java.net.Socket;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import m2.d0;
/* loaded from: classes.dex */
public abstract class u {

    /* renamed from: a  reason: collision with root package name */
    public static final List f4374a = Collections.unmodifiableList(Arrays.asList(z3.l.f4644g));

    public static SSLSocket a(SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, Socket socket, String str, int i5, z3.b bVar) {
        String[] strArr;
        z3.l lVar;
        String str2;
        d0.j(sSLSocketFactory, "sslSocketFactory");
        d0.j(socket, "socket");
        d0.j(bVar, "spec");
        SSLSocket sSLSocket = (SSLSocket) sSLSocketFactory.createSocket(socket, str, i5, true);
        List list = null;
        String[] strArr2 = bVar.f4612b;
        if (strArr2 != null) {
            strArr = (String[]) z3.n.a(strArr2, sSLSocket.getEnabledCipherSuites());
        } else {
            strArr = null;
        }
        String[] strArr3 = (String[]) z3.n.a(bVar.c, sSLSocket.getEnabledProtocols());
        m.a aVar = new m.a(bVar);
        if (aVar.f1948a) {
            if (strArr == null) {
                aVar.c = null;
            } else {
                aVar.c = (String[]) strArr.clone();
            }
            if (aVar.f1948a) {
                if (strArr3 == null) {
                    aVar.f1950d = null;
                } else {
                    aVar.f1950d = (String[]) strArr3.clone();
                }
                z3.b bVar2 = new z3.b(aVar);
                sSLSocket.setEnabledProtocols(bVar2.c);
                String[] strArr4 = bVar2.f4612b;
                if (strArr4 != null) {
                    sSLSocket.setEnabledCipherSuites(strArr4);
                }
                r rVar = r.c;
                boolean z5 = bVar.f4613d;
                List list2 = f4374a;
                if (z5) {
                    list = list2;
                }
                String d6 = rVar.d(sSLSocket, str, list);
                if (d6.equals("http/1.0")) {
                    lVar = z3.l.f4641d;
                } else if (d6.equals("http/1.1")) {
                    lVar = z3.l.f4642e;
                } else if (d6.equals("h2")) {
                    lVar = z3.l.f4644g;
                } else if (d6.equals("spdy/3.1")) {
                    lVar = z3.l.f4643f;
                } else {
                    throw new IOException("Unexpected protocol: ".concat(d6));
                }
                d0.m(d6, "Only " + list2 + " are supported, but negotiated protocol is %s", list2.contains(lVar));
                if (hostnameVerifier == null) {
                    hostnameVerifier = z3.e.f4621a;
                }
                if (str.startsWith("[") && str.endsWith("]")) {
                    str2 = str.substring(1, str.length() - 1);
                } else {
                    str2 = str;
                }
                if (hostnameVerifier.verify(str2, sSLSocket.getSession())) {
                    return sSLSocket;
                }
                throw new SSLPeerUnverifiedException("Cannot verify hostname: ".concat(str));
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }
        throw new IllegalStateException("no cipher suites for cleartext connections");
    }
}
