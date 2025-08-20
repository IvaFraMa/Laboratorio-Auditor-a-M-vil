package y3;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import m2.d0;
import x3.t1;
/* loaded from: classes.dex */
public class r {

    /* renamed from: b  reason: collision with root package name */
    public static final Logger f4372b = Logger.getLogger(r.class.getName());
    public static final r c;

    /* renamed from: a  reason: collision with root package name */
    public final z3.k f4373a;

    static {
        r rVar;
        z3.k kVar = z3.k.f4639d;
        ClassLoader classLoader = r.class.getClassLoader();
        try {
            classLoader.loadClass("com.android.org.conscrypt.OpenSSLSocketImpl");
        } catch (ClassNotFoundException e6) {
            Level level = Level.FINE;
            Logger logger = f4372b;
            logger.log(level, "Unable to find Conscrypt. Skipping", (Throwable) e6);
            try {
                classLoader.loadClass("org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl");
            } catch (ClassNotFoundException e7) {
                logger.log(Level.FINE, "Unable to find any OpenSSLSocketImpl. Skipping", (Throwable) e7);
                rVar = new r(kVar);
            }
        }
        rVar = new r(kVar);
        c = rVar;
    }

    public r(z3.k kVar) {
        d0.j(kVar, "platform");
        this.f4373a = kVar;
    }

    public static boolean c(String str) {
        boolean z5;
        if (str.contains("_")) {
            return false;
        }
        try {
            if (t1.a(str).getAuthority().indexOf(64) == -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            d0.c(str, "Userinfo must not be present on authority: '%s'", z5);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public void a(SSLSocket sSLSocket, String str, List list) {
        this.f4373a.c(sSLSocket, str, list);
    }

    public String b(SSLSocket sSLSocket) {
        return this.f4373a.d(sSLSocket);
    }

    public String d(SSLSocket sSLSocket, String str, List list) {
        z3.k kVar = this.f4373a;
        if (list != null) {
            a(sSLSocket, str, list);
        }
        try {
            sSLSocket.startHandshake();
            String b6 = b(sSLSocket);
            if (b6 != null) {
                return b6;
            }
            throw new RuntimeException("TLS ALPN negotiation failed with protocols: " + list);
        } finally {
            kVar.a(sSLSocket);
        }
    }
}
