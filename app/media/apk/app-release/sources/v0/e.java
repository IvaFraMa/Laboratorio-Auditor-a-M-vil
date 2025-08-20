package v0;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: d  reason: collision with root package name */
    public static Boolean f3119d = null;

    /* renamed from: e  reason: collision with root package name */
    public static String f3120e = null;

    /* renamed from: f  reason: collision with root package name */
    public static boolean f3121f = false;

    /* renamed from: g  reason: collision with root package name */
    public static int f3122g = -1;

    /* renamed from: h  reason: collision with root package name */
    public static Boolean f3123h;

    /* renamed from: l  reason: collision with root package name */
    public static l f3127l;

    /* renamed from: m  reason: collision with root package name */
    public static m f3128m;

    /* renamed from: a  reason: collision with root package name */
    public final Context f3129a;

    /* renamed from: i  reason: collision with root package name */
    public static final ThreadLocal f3124i = new ThreadLocal();

    /* renamed from: j  reason: collision with root package name */
    public static final i f3125j = new i(0);

    /* renamed from: k  reason: collision with root package name */
    public static final j f3126k = new j(0, 0);

    /* renamed from: b  reason: collision with root package name */
    public static final j f3118b = new j(1, 0);
    public static final j c = new j(5, 0);

    public e(Context context) {
        this.f3129a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [v0.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.google.protobuf.j, v0.c, java.lang.Object] */
    public static e a(Context context, j jVar, String str) {
        e eVar;
        Boolean bool;
        u0.a e6;
        e eVar2;
        m mVar;
        Boolean valueOf;
        u0.a e7;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            ThreadLocal threadLocal = f3124i;
            k kVar = (k) threadLocal.get();
            ?? obj = new Object();
            threadLocal.set(obj);
            i iVar = f3125j;
            long longValue = ((Long) iVar.get()).longValue();
            try {
                iVar.set(Long.valueOf(SystemClock.elapsedRealtime()));
                d f6 = jVar.f(context, str, f3126k);
                int i5 = f6.f3116a;
                int i6 = f6.f3117b;
                try {
                    Log.i("DynamiteModule", "Considering local module " + str + ":" + i5 + " and remote module " + str + ":" + i6);
                    int i7 = f6.c;
                    if (i7 != 0) {
                        if (i7 == -1) {
                            if (f6.f3116a != 0) {
                                i7 = -1;
                            }
                        }
                        if (i7 != 1 || f6.f3117b != 0) {
                            if (i7 == -1) {
                                Log.i("DynamiteModule", "Selected local version of ".concat(str));
                                eVar = new e(applicationContext);
                            } else if (i7 == 1) {
                                try {
                                    int i8 = f6.f3117b;
                                    try {
                                        synchronized (e.class) {
                                            if (!d(context)) {
                                                throw new Exception("Remote loading disabled");
                                            }
                                            bool = f3119d;
                                        }
                                        if (bool == null) {
                                            throw new Exception("Failed to determine which loading route to use.");
                                        }
                                        if (bool.booleanValue()) {
                                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i8);
                                            synchronized (e.class) {
                                                mVar = f3128m;
                                            }
                                            if (mVar == null) {
                                                throw new Exception("DynamiteLoaderV2 was not cached.");
                                            }
                                            k kVar2 = (k) threadLocal.get();
                                            if (kVar2 != null && kVar2.f3134a != null) {
                                                Context applicationContext2 = context.getApplicationContext();
                                                Cursor cursor = kVar2.f3134a;
                                                new u0.b(null);
                                                synchronized (e.class) {
                                                    valueOf = Boolean.valueOf(f3122g >= 2);
                                                }
                                                if (valueOf.booleanValue()) {
                                                    Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                    e7 = mVar.f(new u0.b(applicationContext2), str, i8, new u0.b(cursor));
                                                } else {
                                                    Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                    e7 = mVar.e(new u0.b(applicationContext2), str, i8, new u0.b(cursor));
                                                }
                                                Context context2 = (Context) u0.b.c(e7);
                                                if (context2 == null) {
                                                    throw new Exception("Failed to get module context");
                                                }
                                                eVar2 = new e(context2);
                                            } else {
                                                throw new Exception("No result cursor");
                                            }
                                        } else {
                                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i8);
                                            l e8 = e(context);
                                            if (e8 != null) {
                                                Parcel a6 = e8.a(e8.c(), 6);
                                                int readInt = a6.readInt();
                                                a6.recycle();
                                                if (readInt >= 3) {
                                                    k kVar3 = (k) threadLocal.get();
                                                    if (kVar3 != null) {
                                                        e6 = e8.f(new u0.b(context), str, i8, new u0.b(kVar3.f3134a));
                                                    } else {
                                                        throw new Exception("No cached result cursor holder");
                                                    }
                                                } else if (readInt == 2) {
                                                    Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                    e6 = e8.g(new u0.b(context), str, i8);
                                                } else {
                                                    Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                    e6 = e8.e(new u0.b(context), str, i8);
                                                }
                                                Object c6 = u0.b.c(e6);
                                                if (c6 == null) {
                                                    throw new Exception("Failed to load remote module.");
                                                }
                                                eVar2 = new e((Context) c6);
                                            } else {
                                                throw new Exception("Failed to create IDynamiteLoader.");
                                            }
                                        }
                                        eVar = eVar2;
                                    } catch (RemoteException e9) {
                                        throw new Exception("Failed to load remote module.", e9);
                                    } catch (b e10) {
                                        throw e10;
                                    } catch (Throwable th) {
                                        throw new Exception("Failed to load remote module.", th);
                                    }
                                } catch (b e11) {
                                    String message = e11.getMessage();
                                    Log.w("DynamiteModule", "Failed to load remote module: " + message);
                                    int i9 = f6.f3116a;
                                    if (i9 != 0) {
                                        try {
                                            ?? obj2 = new Object();
                                            obj2.f686a = i9;
                                            if (jVar.f(context, str, obj2).c == -1) {
                                                Log.i("DynamiteModule", "Selected local version of ".concat(str));
                                                eVar = new e(applicationContext);
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            kVar = kVar;
                                            int i10 = (longValue > 0L ? 1 : (longValue == 0L ? 0 : -1));
                                            i iVar2 = f3125j;
                                            if (i10 == 0) {
                                                iVar2.remove();
                                            } else {
                                                iVar2.set(Long.valueOf(longValue));
                                            }
                                            Cursor cursor2 = obj.f3134a;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            f3124i.set(kVar);
                                            throw th;
                                        }
                                    }
                                    throw new Exception("Remote load failed. No local fallback found.", e11);
                                }
                            } else {
                                throw new Exception("VersionPolicy returned invalid code:" + i7);
                            }
                            int i11 = (longValue > 0L ? 1 : (longValue == 0L ? 0 : -1));
                            i iVar3 = f3125j;
                            if (i11 == 0) {
                                iVar3.remove();
                            } else {
                                iVar3.set(Long.valueOf(longValue));
                            }
                            Cursor cursor3 = obj.f3134a;
                            if (cursor3 != null) {
                                cursor3.close();
                            }
                            f3124i.set(kVar);
                            return eVar;
                        }
                    }
                    int i12 = f6.f3116a;
                    int i13 = f6.f3117b;
                    throw new Exception("No acceptable module " + str + " found. Local version is " + i12 + " and remote version is " + i13 + ".");
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } else {
            throw new Exception("null application Context");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int b(android.content.Context r8, java.lang.String r9, boolean r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.e.b(android.content.Context, java.lang.String, boolean, boolean):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c(ClassLoader classLoader) {
        m aVar;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                aVar = 0;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                if (queryLocalInterface instanceof m) {
                    aVar = (m) queryLocalInterface;
                } else {
                    aVar = new w0.a(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", 1);
                }
            }
            f3128m = aVar;
        } catch (ClassNotFoundException e6) {
            e = e6;
            throw new Exception("Failed to instantiate dynamite loader", e);
        } catch (IllegalAccessException e7) {
            e = e7;
            throw new Exception("Failed to instantiate dynamite loader", e);
        } catch (InstantiationException e8) {
            e = e8;
            throw new Exception("Failed to instantiate dynamite loader", e);
        } catch (NoSuchMethodException e9) {
            e = e9;
            throw new Exception("Failed to instantiate dynamite loader", e);
        } catch (InvocationTargetException e10) {
            e = e10;
            throw new Exception("Failed to instantiate dynamite loader", e);
        }
    }

    public static boolean d(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f3123h)) {
            return true;
        }
        boolean z5 = false;
        if (f3123h == null) {
            ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (l0.e.f1893b.b(context, 10000000) == 0 && resolveContentProvider != null && "com.google.android.gms".equals(resolveContentProvider.packageName)) {
                z5 = true;
            }
            Boolean valueOf = Boolean.valueOf(z5);
            f3123h = valueOf;
            z5 = valueOf.booleanValue();
            if (z5 && (applicationInfo = resolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f3121f = true;
            }
        }
        if (!z5) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static l e(Context context) {
        l lVar;
        synchronized (e.class) {
            l lVar2 = f3127l;
            if (lVar2 != null) {
                return lVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    lVar = 0;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    if (queryLocalInterface instanceof l) {
                        lVar = (l) queryLocalInterface;
                    } else {
                        lVar = new w0.a(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", 1);
                    }
                }
                if (lVar != 0) {
                    f3127l = lVar;
                    return lVar;
                }
            } catch (Exception e6) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e6.getMessage());
            }
            return null;
        }
    }
}
