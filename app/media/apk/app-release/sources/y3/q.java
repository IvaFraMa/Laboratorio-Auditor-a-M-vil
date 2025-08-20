package y3;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
/* loaded from: classes.dex */
public final class q extends r {

    /* renamed from: d  reason: collision with root package name */
    public static final x3.k f4360d;

    /* renamed from: e  reason: collision with root package name */
    public static final x3.k f4361e;

    /* renamed from: f  reason: collision with root package name */
    public static final x3.k f4362f;

    /* renamed from: g  reason: collision with root package name */
    public static final x3.k f4363g;

    /* renamed from: h  reason: collision with root package name */
    public static final x3.k f4364h;

    /* renamed from: i  reason: collision with root package name */
    public static final x3.k f4365i;

    /* renamed from: j  reason: collision with root package name */
    public static final Method f4366j;

    /* renamed from: k  reason: collision with root package name */
    public static final Method f4367k;

    /* renamed from: l  reason: collision with root package name */
    public static final Method f4368l;

    /* renamed from: m  reason: collision with root package name */
    public static final Method f4369m;

    /* renamed from: n  reason: collision with root package name */
    public static final Method f4370n;

    /* renamed from: o  reason: collision with root package name */
    public static final Method f4371o;
    public static final Constructor p;

    static {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Method method6;
        Constructor<?> constructor;
        Class<?> cls;
        Logger logger = r.f4372b;
        Class<?> cls2 = Boolean.TYPE;
        f4360d = new x3.k((Object) null, "setUseSessionTickets", new Class[]{cls2});
        f4361e = new x3.k((Object) null, "setHostname", new Class[]{String.class});
        f4362f = new x3.k(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
        f4363g = new x3.k((Object) null, "setAlpnProtocols", new Class[]{byte[].class});
        f4364h = new x3.k(byte[].class, "getNpnSelectedProtocol", new Class[0]);
        f4365i = new x3.k((Object) null, "setNpnProtocols", new Class[]{byte[].class});
        try {
            method = SSLParameters.class.getMethod("setApplicationProtocols", String[].class);
            try {
                method2 = SSLParameters.class.getMethod("getApplicationProtocols", new Class[0]);
            } catch (ClassNotFoundException e6) {
                e = e6;
                method2 = null;
                method3 = null;
                method4 = null;
                logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", e);
                method5 = null;
                f4368l = method;
                f4369m = method2;
                f4370n = method4;
                f4366j = method3;
                f4367k = method5;
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                try {
                    constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                } catch (ClassNotFoundException e7) {
                    e = e7;
                    logger.log(Level.FINER, "Failed to find Android 7.0+ APIs", e);
                    constructor = null;
                    f4371o = method6;
                    p = constructor;
                } catch (NoSuchMethodException e8) {
                    e = e8;
                    logger.log(Level.FINER, "Failed to find Android 7.0+ APIs", e);
                    constructor = null;
                    f4371o = method6;
                    p = constructor;
                }
                f4371o = method6;
                p = constructor;
            } catch (NoSuchMethodException e9) {
                e = e9;
                method2 = null;
                method3 = null;
                method4 = null;
                logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", e);
                method5 = null;
                f4368l = method;
                f4369m = method2;
                f4370n = method4;
                f4366j = method3;
                f4367k = method5;
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                f4371o = method6;
                p = constructor;
            }
            try {
                method4 = SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]);
                try {
                    cls = Class.forName("android.net.ssl.SSLSockets");
                    method3 = cls.getMethod("isSupportedSocket", SSLSocket.class);
                } catch (ClassNotFoundException | NoSuchMethodException e10) {
                    e = e10;
                    method3 = null;
                }
            } catch (ClassNotFoundException e11) {
                e = e11;
                method3 = null;
                method4 = null;
                logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", e);
                method5 = null;
                f4368l = method;
                f4369m = method2;
                f4370n = method4;
                f4366j = method3;
                f4367k = method5;
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                f4371o = method6;
                p = constructor;
            } catch (NoSuchMethodException e12) {
                e = e12;
                method3 = null;
                method4 = null;
                logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", e);
                method5 = null;
                f4368l = method;
                f4369m = method2;
                f4370n = method4;
                f4366j = method3;
                f4367k = method5;
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                f4371o = method6;
                p = constructor;
            }
            try {
                method5 = cls.getMethod("setUseSessionTickets", SSLSocket.class, cls2);
            } catch (ClassNotFoundException e13) {
                e = e13;
                logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", e);
                method5 = null;
                f4368l = method;
                f4369m = method2;
                f4370n = method4;
                f4366j = method3;
                f4367k = method5;
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                f4371o = method6;
                p = constructor;
            } catch (NoSuchMethodException e14) {
                e = e14;
                logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", e);
                method5 = null;
                f4368l = method;
                f4369m = method2;
                f4370n = method4;
                f4366j = method3;
                f4367k = method5;
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                f4371o = method6;
                p = constructor;
            }
        } catch (ClassNotFoundException e15) {
            e = e15;
            method = null;
        } catch (NoSuchMethodException e16) {
            e = e16;
            method = null;
        }
        f4368l = method;
        f4369m = method2;
        f4370n = method4;
        f4366j = method3;
        f4367k = method5;
        try {
            method6 = SSLParameters.class.getMethod("setServerNames", List.class);
            constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
        } catch (ClassNotFoundException | NoSuchMethodException e17) {
            e = e17;
            method6 = null;
        }
        f4371o = method6;
        p = constructor;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f5  */
    @Override // y3.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(javax.net.ssl.SSLSocket r9, java.lang.String r10, java.util.List r11) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.q.a(javax.net.ssl.SSLSocket, java.lang.String, java.util.List):void");
    }

    @Override // y3.r
    public final String b(SSLSocket sSLSocket) {
        Logger logger = r.f4372b;
        Method method = f4370n;
        if (method != null) {
            try {
                return (String) method.invoke(sSLSocket, new Object[0]);
            } catch (IllegalAccessException e6) {
                throw new RuntimeException(e6);
            } catch (InvocationTargetException e7) {
                if (!(e7.getTargetException() instanceof UnsupportedOperationException)) {
                    throw new RuntimeException(e7);
                }
                logger.log(Level.FINER, "Socket unsupported for getApplicationProtocol, will try old methods");
            }
        }
        z3.k kVar = this.f4373a;
        if (kVar.e() == 1) {
            try {
                byte[] bArr = (byte[]) f4362f.h(sSLSocket, new Object[0]);
                if (bArr != null) {
                    return new String(bArr, z3.n.f4653b);
                }
            } catch (Exception e8) {
                logger.log(Level.FINE, "Failed calling getAlpnSelectedProtocol()", (Throwable) e8);
            }
        }
        if (kVar.e() != 3) {
            try {
                byte[] bArr2 = (byte[]) f4364h.h(sSLSocket, new Object[0]);
                if (bArr2 != null) {
                    return new String(bArr2, z3.n.f4653b);
                }
                return null;
            } catch (Exception e9) {
                logger.log(Level.FINE, "Failed calling getNpnSelectedProtocol()", (Throwable) e9);
                return null;
            }
        }
        return null;
    }

    @Override // y3.r
    public final String d(SSLSocket sSLSocket, String str, List list) {
        String b6 = b(sSLSocket);
        return b6 == null ? super.d(sSLSocket, str, list) : b6;
    }
}
