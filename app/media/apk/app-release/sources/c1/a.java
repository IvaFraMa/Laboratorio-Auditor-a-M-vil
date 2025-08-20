package c1;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Log;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import l0.e;
import l0.f;
import l0.i;
import v0.b;
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final e f482a = e.f1893b;

    /* renamed from: b  reason: collision with root package name */
    public static final Object f483b = new Object();
    public static Method c;

    /* renamed from: d  reason: collision with root package name */
    public static Method f484d;

    public static void a(Context context) {
        Context context2;
        Context context3;
        if (context != null) {
            f482a.getClass();
            AtomicBoolean atomicBoolean = i.f1894a;
            e eVar = e.f1893b;
            int b6 = eVar.b(context, 11925000);
            if (b6 != 0) {
                Intent a6 = eVar.a(context, b6, "e");
                Log.e("GooglePlayServicesUtil", "GooglePlayServices not available due to error " + b6);
                if (a6 == null) {
                    throw new f(b6);
                }
                throw new Exception("Google Play Services not available");
            }
            synchronized (f483b) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    context2 = v0.e.a(context, v0.e.c, "com.google.android.gms.providerinstaller.dynamite").f3129a;
                } catch (b e6) {
                    Log.w("ProviderInstaller", "Failed to load providerinstaller module: ".concat(String.valueOf(e6.getMessage())));
                    context2 = null;
                }
                if (context2 != null) {
                    b(context2, "com.google.android.gms.providerinstaller.ProviderInstallerImpl");
                    return;
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                try {
                    context3 = context.createPackageContext("com.google.android.gms", 3);
                } catch (PackageManager.NameNotFoundException unused) {
                    context3 = null;
                }
                if (context3 != null) {
                    try {
                        if (f484d == null) {
                            Class<?> cls = Long.TYPE;
                            f484d = context3.getClassLoader().loadClass("com.google.android.gms.common.security.ProviderInstallerImpl").getMethod("reportRequestStats", Context.class, cls, cls);
                        }
                        f484d.invoke(null, context, Long.valueOf(elapsedRealtime), Long.valueOf(elapsedRealtime2));
                    } catch (Exception e7) {
                        Log.w("ProviderInstaller", "Failed to report request stats: ".concat(String.valueOf(e7.getMessage())));
                    }
                }
                if (context3 != null) {
                    b(context3, "com.google.android.gms.common.security.ProviderInstallerImpl");
                    return;
                } else {
                    Log.e("ProviderInstaller", "Failed to get remote context");
                    throw new f(8);
                }
            }
        }
        throw new NullPointerException("Context must not be null");
    }

    public static void b(Context context, String str) {
        String message;
        try {
            if (c == null) {
                c = context.getClassLoader().loadClass(str).getMethod("insertProvider", Context.class);
            }
            c.invoke(null, context);
        } catch (Exception e6) {
            Throwable cause = e6.getCause();
            if (Log.isLoggable("ProviderInstaller", 6)) {
                if (cause == null) {
                    message = e6.getMessage();
                } else {
                    message = cause.getMessage();
                }
                Log.e("ProviderInstaller", "Failed to install provider: ".concat(String.valueOf(message)));
            }
            throw new f(8);
        }
    }
}
