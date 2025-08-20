package z3;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.Socket;
import java.security.AccessController;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivilegedActionException;
import java.security.Provider;
import java.security.Security;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
/* loaded from: classes.dex */
public class k {

    /* renamed from: b  reason: collision with root package name */
    public static final Logger f4638b = Logger.getLogger(k.class.getName());
    public static final String[] c = {"com.google.android.gms.org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLProvider", "org.apache.harmony.xnet.provider.jsse.OpenSSLProvider", "com.google.android.libraries.stitch.sslguard.SslGuardProvider"};

    /* renamed from: d  reason: collision with root package name */
    public static final k f4639d;

    /* renamed from: a  reason: collision with root package name */
    public final Provider f4640a;

    static {
        Logger logger;
        Provider provider;
        k kVar;
        k kVar2;
        int i5;
        String[] strArr;
        Provider[] providers = Security.getProviders();
        int length = providers.length;
        int i6 = 0;
        loop0: while (true) {
            logger = f4638b;
            if (i6 < length) {
                Provider provider2 = providers[i6];
                for (String str : c) {
                    if (str.equals(provider2.getClass().getName())) {
                        logger.log(Level.FINE, "Found registered provider {0}", str);
                        provider = provider2;
                        break loop0;
                    }
                }
                i6++;
            } else {
                logger.log(Level.WARNING, "Unable to find Conscrypt");
                provider = null;
                break;
            }
        }
        if (provider != null) {
            x3.k kVar3 = new x3.k((Object) null, "setUseSessionTickets", new Class[]{Boolean.TYPE});
            x3.k kVar4 = new x3.k((Object) null, "setHostname", new Class[]{String.class});
            x3.k kVar5 = new x3.k(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
            x3.k kVar6 = new x3.k((Object) null, "setAlpnProtocols", new Class[]{byte[].class});
            try {
                Class<?> cls = Class.forName("android.net.TrafficStats");
                cls.getMethod("tagSocket", Socket.class);
                cls.getMethod("untagSocket", Socket.class);
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
            }
            if (!provider.getName().equals("GmsCore_OpenSSL") && !provider.getName().equals("Conscrypt") && !provider.getName().equals("Ssl_Guard")) {
                try {
                    k.class.getClassLoader().loadClass("android.net.Network");
                } catch (ClassNotFoundException e6) {
                    logger.log(Level.FINE, "Can't find class", (Throwable) e6);
                    try {
                        k.class.getClassLoader().loadClass("android.app.ActivityOptions");
                        i5 = 2;
                    } catch (ClassNotFoundException e7) {
                        logger.log(Level.FINE, "Can't find class", (Throwable) e7);
                        i5 = 3;
                    }
                }
            }
            i5 = 1;
            kVar2 = new g(kVar3, kVar4, kVar5, kVar6, provider, i5);
        } else {
            try {
                Provider provider3 = SSLContext.getDefault().getProvider();
                try {
                    SSLContext sSLContext = SSLContext.getInstance("TLS", provider3);
                    sSLContext.init(null, null, null);
                    ((Method) AccessController.doPrivileged(new f(0))).invoke(sSLContext.createSSLEngine(), new Object[0]);
                    kVar2 = new h(provider3, (Method) AccessController.doPrivileged(new f(1)), (Method) AccessController.doPrivileged(new f(2)));
                } catch (IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException unused2) {
                    try {
                        Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN");
                        kVar = new i(cls2.getMethod("put", SSLSocket.class, Class.forName("org.eclipse.jetty.alpn.ALPN$Provider")), cls2.getMethod("get", SSLSocket.class), cls2.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"), provider3);
                    } catch (ClassNotFoundException | NoSuchMethodException unused3) {
                        kVar = new k(provider3);
                    }
                    kVar2 = kVar;
                }
            } catch (NoSuchAlgorithmException e8) {
                throw new RuntimeException(e8);
            }
        }
        f4639d = kVar2;
    }

    public k(Provider provider) {
        this.f4640a = provider;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [e5.e, java.lang.Object] */
    public static byte[] b(List list) {
        ?? obj = new Object();
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            l lVar = (l) list.get(i5);
            if (lVar != l.f4641d) {
                obj.R(lVar.c.length());
                obj.V(lVar.c);
            }
        }
        return obj.p(obj.f1197d);
    }

    public void a(SSLSocket sSLSocket) {
    }

    public void c(SSLSocket sSLSocket, String str, List list) {
    }

    public String d(SSLSocket sSLSocket) {
        return null;
    }

    public int e() {
        return 3;
    }
}
