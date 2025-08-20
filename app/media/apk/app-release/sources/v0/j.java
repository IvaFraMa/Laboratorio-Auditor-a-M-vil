package v0;

import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import com.google.firebase.components.ComponentRegistrar;
import dalvik.system.PathClassLoader;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import m2.h2;
import o3.e0;
import s3.z1;
import u1.x0;
import x4.x;
import z1.h0;
/* loaded from: classes.dex */
public final class j implements c, x0, h0, p1.g, z1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3133a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(int i5) {
        this(9, 0);
        this.f3133a = i5;
        if (i5 != 10) {
        } else {
            this(10, 0);
        }
    }

    @Override // v0.c
    public final int a(Context context, String str) {
        int i5 = 0;
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = loadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = loadClass.getDeclaredField("MODULE_VERSION");
            if (!x.m(declaredField.get(null), str)) {
                String valueOf = String.valueOf(declaredField.get(null));
                Log.e("DynamiteModule", "Module descriptor id '" + valueOf + "' didn't match expected id '" + str + "'");
            } else {
                i5 = declaredField2.getInt(null);
            }
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
        } catch (Exception e6) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e6.getMessage())));
        }
        return i5;
    }

    @Override // p1.g
    public final List b(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (p1.c cVar : componentRegistrar.getComponents()) {
            String str = cVar.f2386a;
            if (str != null) {
                cVar = new p1.c(str, cVar.f2387b, cVar.c, cVar.f2388d, cVar.f2389e, new j2.d(1, cVar, str), cVar.f2391g);
            }
            arrayList.add(cVar);
        }
        return arrayList;
    }

    @Override // v0.c
    public final int c(Context context, String str, boolean z5) {
        Field declaredField;
        Throwable th;
        RemoteException e6;
        int readInt;
        k kVar;
        Cursor cursor;
        try {
            synchronized (e.class) {
                Boolean bool = e.f3119d;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e7) {
                        String obj = e7.toString();
                        Log.w("DynamiteModule", "Failed to load module via V2: " + obj);
                        bool = Boolean.FALSE;
                    }
                    synchronized (declaredField.getDeclaringClass()) {
                        ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                        if (classLoader == ClassLoader.getSystemClassLoader()) {
                            bool = Boolean.FALSE;
                        } else if (classLoader != null) {
                            try {
                                e.c(classLoader);
                            } catch (b unused) {
                            }
                            bool = Boolean.TRUE;
                        } else if (!e.d(context)) {
                            return 0;
                        } else {
                            if (!e.f3121f) {
                                Boolean bool2 = Boolean.TRUE;
                                if (!bool2.equals(null)) {
                                    try {
                                        int b6 = e.b(context, str, z5, true);
                                        String str2 = e.f3120e;
                                        if (str2 != null && !str2.isEmpty()) {
                                            ClassLoader s5 = g.s();
                                            if (s5 == null) {
                                                if (Build.VERSION.SDK_INT >= 29) {
                                                    a.b();
                                                    String str3 = e.f3120e;
                                                    t0.a.k(str3);
                                                    s5 = a.a(str3, ClassLoader.getSystemClassLoader());
                                                } else {
                                                    String str4 = e.f3120e;
                                                    t0.a.k(str4);
                                                    s5 = new PathClassLoader(str4, ClassLoader.getSystemClassLoader());
                                                }
                                            }
                                            e.c(s5);
                                            declaredField.set(null, s5);
                                            e.f3119d = bool2;
                                            return b6;
                                        }
                                        return b6;
                                    } catch (b unused2) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                    }
                                }
                            }
                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                            bool = Boolean.FALSE;
                        }
                        e.f3119d = bool;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return e.b(context, str, z5, false);
                    } catch (b e8) {
                        String message = e8.getMessage();
                        Log.w("DynamiteModule", "Failed to retrieve remote module version: " + message);
                        return 0;
                    }
                }
                l e9 = e.e(context);
                try {
                    if (e9 == null) {
                        return 0;
                    }
                    try {
                        Parcel a6 = e9.a(e9.c(), 6);
                        int readInt2 = a6.readInt();
                        a6.recycle();
                        if (readInt2 >= 3) {
                            ThreadLocal threadLocal = e.f3124i;
                            k kVar2 = (k) threadLocal.get();
                            if (kVar2 != null && (cursor = kVar2.f3134a) != null) {
                                return cursor.getInt(0);
                            }
                            Cursor cursor3 = (Cursor) u0.b.c(e9.h(new u0.b(context), str, z5, ((Long) e.f3125j.get()).longValue()));
                            if (cursor3 != null) {
                                try {
                                    if (cursor3.moveToFirst()) {
                                        readInt = cursor3.getInt(0);
                                        if (readInt > 0 && (kVar = (k) threadLocal.get()) != null && kVar.f3134a == null) {
                                            kVar.f3134a = cursor3;
                                        } else {
                                            cursor2 = cursor3;
                                        }
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                    }
                                } catch (RemoteException e10) {
                                    e6 = e10;
                                    cursor2 = cursor3;
                                    String message2 = e6.getMessage();
                                    Log.w("DynamiteModule", "Failed to retrieve remote module version: " + message2);
                                    if (cursor2 == null) {
                                        return 0;
                                    }
                                    cursor2.close();
                                    return 0;
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursor2 = cursor3;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    throw th;
                                }
                            }
                            Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                            if (cursor3 == null) {
                                return 0;
                            }
                            cursor3.close();
                            return 0;
                        } else if (readInt2 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                            u0.b bVar = new u0.b(context);
                            Parcel c = e9.c();
                            x0.b.c(c, bVar);
                            c.writeString(str);
                            c.writeInt(z5 ? 1 : 0);
                            Parcel a7 = e9.a(c, 5);
                            readInt = a7.readInt();
                            a7.recycle();
                        } else {
                            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                            u0.b bVar2 = new u0.b(context);
                            Parcel c6 = e9.c();
                            x0.b.c(c6, bVar2);
                            c6.writeString(str);
                            c6.writeInt(z5 ? 1 : 0);
                            Parcel a8 = e9.a(c6, 3);
                            readInt = a8.readInt();
                            a8.recycle();
                        }
                        return readInt;
                    } catch (RemoteException e11) {
                        e6 = e11;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            try {
                t0.a.k(context);
            } catch (Exception e12) {
                Log.e("CrashUtils", "Error adding exception to DropBox!", e12);
            }
            throw th4;
        }
    }

    @Override // s3.z1
    public final void d() {
    }

    @Override // s3.z1
    public final void e(Throwable th) {
    }

    public final boolean equals(Object obj) {
        switch (this.f3133a) {
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                if (this == obj) {
                    return true;
                }
                if (obj != null && j.class == obj.getClass()) {
                    return true;
                }
                return false;
            default:
                return super.equals(obj);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
        if (r6 == 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
        if (r6 == 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006f, code lost:
        if (r6 == 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0090, code lost:
        if (r6 == 0) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final v0.d f(android.content.Context r6, java.lang.String r7, v0.c r8) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.j.f(android.content.Context, java.lang.String, v0.c):v0.d");
    }

    public final int hashCode() {
        switch (this.f3133a) {
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                return super.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // z1.h0
    public final void run() {
    }

    public final String toString() {
        switch (this.f3133a) {
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                return "MemoryEagerGcSettings{}";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ j(int i5, int i6) {
        this.f3133a = i5;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(Object obj) {
        this((e0) null);
        this.f3133a = 29;
    }

    public j(e0 e0Var) {
        this.f3133a = 29;
    }
}
