package x3;

import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class s4 implements v3.s1 {

    /* renamed from: d  reason: collision with root package name */
    public static final Logger f4019d = Logger.getLogger(s4.class.getName());

    /* renamed from: e  reason: collision with root package name */
    public static final r4 f4020e = new Object();

    /* renamed from: f  reason: collision with root package name */
    public static final a.a f4021f = new a.a(1);

    /* renamed from: a  reason: collision with root package name */
    public final g1.j f4022a;

    /* renamed from: b  reason: collision with root package name */
    public final r4 f4023b;
    public final InetSocketAddress c;

    public s4() {
        int i5;
        String str = System.getenv("GRPC_PROXY_EXP");
        a.a aVar = f4021f;
        aVar.getClass();
        this.f4022a = aVar;
        r4 r4Var = f4020e;
        r4Var.getClass();
        this.f4023b = r4Var;
        if (str != null) {
            String[] split = str.split(":", 2);
            if (split.length > 1) {
                i5 = Integer.parseInt(split[1]);
            } else {
                i5 = 80;
            }
            f4019d.warning("Detected GRPC_PROXY_EXP and will honor it, but this feature will be removed in a future release. Use the JVM flags \"-Dhttps.proxyHost=HOST -Dhttps.proxyPort=PORT\" to set the https proxy for this JVM.");
            this.c = new InetSocketAddress(split[0], i5);
            return;
        }
        this.c = null;
    }

    @Override // v3.s1
    public final v3.h0 a(InetSocketAddress inetSocketAddress) {
        Level level;
        String str;
        URL url;
        v3.h0 h0Var;
        String str2 = null;
        if (!(inetSocketAddress instanceof InetSocketAddress)) {
            return null;
        }
        InetSocketAddress inetSocketAddress2 = this.c;
        if (inetSocketAddress2 != null) {
            int i5 = v3.h0.f3196g;
            m2.d0.j(inetSocketAddress, "targetAddress");
            return new v3.h0(inetSocketAddress2, inetSocketAddress, null, null);
        }
        Logger logger = f4019d;
        try {
        } catch (Throwable th) {
            e = th;
            level = Level.WARNING;
            str = "Failed to get host for proxy lookup, proceeding without proxy";
        }
        try {
            URI uri = new URI("https", null, t1.d(inetSocketAddress), inetSocketAddress.getPort(), null, null, null);
            ProxySelector proxySelector = (ProxySelector) this.f4022a.get();
            if (proxySelector == null) {
                logger.log(Level.FINE, "proxy selector is null, so continuing without proxy lookup");
                return null;
            }
            List<Proxy> select = proxySelector.select(uri);
            if (select.size() > 1) {
                logger.warning("More than 1 proxy detected, gRPC will select the first one");
            }
            Proxy proxy = select.get(0);
            if (proxy.type() == Proxy.Type.DIRECT) {
                return null;
            }
            InetSocketAddress inetSocketAddress3 = (InetSocketAddress) proxy.address();
            String d6 = t1.d(inetSocketAddress3);
            InetAddress address = inetSocketAddress3.getAddress();
            int port = inetSocketAddress3.getPort();
            this.f4023b.getClass();
            try {
                url = new URL("https", d6, port, "");
            } catch (MalformedURLException unused) {
                logger.log(Level.WARNING, "failed to create URL for Authenticator: {0} {1}", new Object[]{"https", d6});
                url = null;
            }
            PasswordAuthentication requestPasswordAuthentication = Authenticator.requestPasswordAuthentication(d6, address, port, "https", "", null, url, Authenticator.RequestorType.PROXY);
            if (inetSocketAddress3.isUnresolved()) {
                inetSocketAddress3 = new InetSocketAddress(InetAddress.getByName(inetSocketAddress3.getHostName()), inetSocketAddress3.getPort());
            }
            int i6 = v3.h0.f3196g;
            if (requestPasswordAuthentication == null) {
                h0Var = new v3.h0(inetSocketAddress3, inetSocketAddress, null, null);
            } else {
                String userName = requestPasswordAuthentication.getUserName();
                if (requestPasswordAuthentication.getPassword() != null) {
                    str2 = new String(requestPasswordAuthentication.getPassword());
                }
                h0Var = new v3.h0(inetSocketAddress3, inetSocketAddress, userName, str2);
            }
            return h0Var;
        } catch (URISyntaxException e6) {
            e = e6;
            level = Level.WARNING;
            str = "Failed to construct URI for proxy lookup, proceeding without proxy";
            logger.log(level, str, (Throwable) e);
            return null;
        }
    }
}
