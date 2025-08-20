package h4;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import io.flutter.plugins.GeneratedPluginRegistrant;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import o3.e0;
import o3.s;
import org.json.JSONArray;
import org.json.JSONObject;
import x4.b0;
import x4.i1;
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    public static Context f1428a;

    /* renamed from: b  reason: collision with root package name */
    public static a1.n f1429b;

    public static final void A(i4.e eVar, i4.j jVar) {
        if ((eVar instanceof k4.d) && jVar.p(i1.c) != null) {
            k4.d dVar = (k4.d) eVar;
            do {
                dVar = dVar.e();
            } while (dVar != null);
        }
    }

    public static Object B(Object obj) {
        if (obj == null) {
            return JSONObject.NULL;
        }
        if ((obj instanceof JSONArray) || (obj instanceof JSONObject) || obj.equals(JSONObject.NULL)) {
            return obj;
        }
        if (obj instanceof Collection) {
            JSONArray jSONArray = new JSONArray();
            for (Object obj2 : (Collection) obj) {
                jSONArray.put(B(obj2));
            }
            return jSONArray;
        } else if (obj.getClass().isArray()) {
            JSONArray jSONArray2 = new JSONArray();
            int length = Array.getLength(obj);
            for (int i5 = 0; i5 < length; i5++) {
                jSONArray2.put(B(Array.get(obj, i5)));
            }
            return jSONArray2;
        } else if (obj instanceof Map) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                jSONObject.put((String) entry.getKey(), B(entry.getValue()));
            }
            return jSONObject;
        } else {
            if (!(obj instanceof Boolean) && !(obj instanceof Byte) && !(obj instanceof Character) && !(obj instanceof Double) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Short) && !(obj instanceof String)) {
                if (obj.getClass().getPackage().getName().startsWith("java.")) {
                    return obj.toString();
                }
                return null;
            }
            return obj;
        }
    }

    public static ArrayList C(Throwable th) {
        Object obj;
        ArrayList arrayList = new ArrayList(3);
        if (th instanceof s) {
            s sVar = (s) th;
            arrayList.add(sVar.c);
            arrayList.add(sVar.getMessage());
            obj = sVar.f2356d;
        } else {
            arrayList.add(th.toString());
            arrayList.add(th.getClass().getSimpleName());
            obj = "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th);
        }
        arrayList.add(obj);
        return arrayList;
    }

    public static ArrayList D(Throwable th) {
        Object obj;
        ArrayList arrayList = new ArrayList(3);
        if (th instanceof t3.b) {
            t3.b bVar = (t3.b) th;
            arrayList.add(bVar.c);
            arrayList.add(bVar.getMessage());
            obj = bVar.f2938d;
        } else {
            arrayList.add(th.toString());
            arrayList.add(th.getClass().getSimpleName());
            obj = "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th);
        }
        arrayList.add(obj);
        return arrayList;
    }

    public static a1.n E(Context context, int i5) {
        t0.a.k(context);
        Log.d("i", "preferredRenderer: ".concat(e0.u(i5)));
        a1.n nVar = f1429b;
        if (nVar == null) {
            int i6 = l0.h.c;
            int a6 = l0.i.a(context, 13400000);
            if (a6 == 0) {
                a1.n G = G(context, i5);
                f1429b = G;
                try {
                    Parcel b6 = G.b(G.c(), 9);
                    int readInt = b6.readInt();
                    b6.recycle();
                    if (readInt == 2) {
                        try {
                            a1.n nVar2 = f1429b;
                            u0.b bVar = new u0.b(F(context, i5));
                            Parcel c = nVar2.c();
                            y0.p.d(c, bVar);
                            nVar2.d(c, 11);
                        } catch (RemoteException e6) {
                            throw new RuntimeException(e6);
                        } catch (UnsatisfiedLinkError unused) {
                            Log.w("i", "Caught UnsatisfiedLinkError attempting to load the LATEST renderer's native library. Attempting to use the LEGACY renderer instead.");
                            f1428a = null;
                            f1429b = G(context, 1);
                        }
                    }
                    try {
                        a1.n nVar3 = f1429b;
                        Context F = F(context, i5);
                        F.getClass();
                        u0.b bVar2 = new u0.b(F.getResources());
                        Parcel c6 = nVar3.c();
                        y0.p.d(c6, bVar2);
                        c6.writeInt(18020000);
                        nVar3.d(c6, 6);
                        return f1429b;
                    } catch (RemoteException e7) {
                        throw new RuntimeException(e7);
                    }
                } catch (RemoteException e8) {
                    throw new RuntimeException(e8);
                }
            }
            throw new l0.f(a6);
        }
        return nVar;
    }

    public static Context F(Context context, int i5) {
        String str;
        Context context2;
        Context context3 = f1428a;
        if (context3 == null) {
            if (i5 == 1) {
                str = "com.google.android.gms.maps_legacy_dynamite";
            } else {
                str = "com.google.android.gms.maps_core_dynamite";
            }
            try {
                context2 = v0.e.a(context, v0.e.f3118b, str).f3129a;
            } catch (Exception e6) {
                if (!str.equals("com.google.android.gms.maps_dynamite")) {
                    try {
                        Log.d("i", "Attempting to load maps_dynamite again.");
                        context2 = v0.e.a(context, v0.e.f3118b, "com.google.android.gms.maps_dynamite").f3129a;
                    } catch (Exception e7) {
                        Log.e("i", "Failed to load maps module, use pre-Chimera", e7);
                        int i6 = l0.h.c;
                        context2 = context.createPackageContext("com.google.android.gms", 3);
                        f1428a = context2;
                        return context2;
                    }
                } else {
                    Log.e("i", "Failed to load maps module, use pre-Chimera", e6);
                    int i7 = l0.h.c;
                }
                try {
                    context2 = context.createPackageContext("com.google.android.gms", 3);
                } catch (PackageManager.NameNotFoundException unused) {
                    context2 = null;
                }
            }
            f1428a = context2;
            return context2;
        }
        return context3;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [w0.a, a1.n] */
    public static a1.n G(Context context, int i5) {
        Class cls;
        Class cls2;
        Log.i("i", "Making Creator dynamically");
        ClassLoader classLoader = F(context, i5).getClassLoader();
        try {
            t0.a.k(classLoader);
            try {
                IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl").newInstance();
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                if (queryLocalInterface instanceof a1.n) {
                    return (a1.n) queryLocalInterface;
                }
                return new w0.a(iBinder, "com.google.android.gms.maps.internal.ICreator", 2);
            } catch (IllegalAccessException e6) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(cls2.getName()), e6);
            } catch (InstantiationException e7) {
                throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(cls.getName()), e7);
            }
        } catch (ClassNotFoundException e8) {
            throw new IllegalStateException("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl", e8);
        }
    }

    public static void a(Throwable th, Throwable th2) {
        g(th, "<this>");
        g(th2, "exception");
        if (th != th2) {
            Integer num = n4.a.f2158a;
            if (num != null && num.intValue() < 19) {
                Method method = m4.a.f2031a;
                if (method != null) {
                    method.invoke(th, th2);
                    return;
                }
                return;
            }
            th.addSuppressed(th2);
        }
    }

    public static boolean b(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static final boolean c(int i5, int i6, int i7, byte[] bArr, byte[] bArr2) {
        g(bArr, "a");
        g(bArr2, "b");
        for (int i8 = 0; i8 < i7; i8++) {
            if (bArr[i8 + i5] != bArr2[i8 + i6]) {
                return false;
            }
        }
        return true;
    }

    public static void d(Object obj) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException();
        w(i.class.getName(), nullPointerException);
        throw nullPointerException;
    }

    public static void e(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str);
        w(i.class.getName(), nullPointerException);
        throw nullPointerException;
    }

    public static void f(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str.concat(" must not be null"));
        w(i.class.getName(), nullPointerException);
        throw nullPointerException;
    }

    public static void g(Object obj, String str) {
        if (obj == null) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = i.class.getName();
            int i5 = 0;
            while (!stackTrace[i5].getClassName().equals(name)) {
                i5++;
            }
            while (stackTrace[i5].getClassName().equals(name)) {
                i5++;
            }
            StackTraceElement stackTraceElement = stackTrace[i5];
            String className = stackTraceElement.getClassName();
            String methodName = stackTraceElement.getMethodName();
            NullPointerException nullPointerException = new NullPointerException("Parameter specified as non-null is null: method " + className + "." + methodName + ", parameter " + str);
            w(i.class.getName(), nullPointerException);
            throw nullPointerException;
        }
    }

    public static final void h(long j5, long j6, long j7) {
        if ((j6 | j7) < 0 || j6 > j5 || j5 - j6 < j7) {
            throw new ArrayIndexOutOfBoundsException("size=" + j5 + " offset=" + j6 + " byteCount=" + j7);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [a2.e, a2.p] */
    public static a2.p i(String str) {
        boolean z5;
        List list;
        boolean z6;
        int length = str.length();
        if (length >= 2) {
            z5 = true;
        } else {
            z5 = false;
        }
        z3.d.x("Invalid path \"%s\"", z5, str);
        if (length == 2) {
            if (str.charAt(0) == 1 && str.charAt(1) == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            z3.d.x("Non-empty path \"%s\" had length 2", z6, str);
            list = Collections.emptyList();
        } else {
            int length2 = str.length() - 2;
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            int i5 = 0;
            while (i5 < length) {
                int indexOf = str.indexOf(1, i5);
                if (indexOf >= 0 && indexOf <= length2) {
                    int i6 = indexOf + 1;
                    char charAt = str.charAt(i6);
                    if (charAt != 1) {
                        if (charAt != 16) {
                            if (charAt == 17) {
                                sb.append(str.substring(i5, i6));
                            } else {
                                throw new IllegalArgumentException(a2.l.n("Invalid encoded resource path: \"", str, "\""));
                            }
                        } else {
                            sb.append(str.substring(i5, indexOf));
                            sb.append((char) 0);
                        }
                    } else {
                        String substring = str.substring(i5, indexOf);
                        if (sb.length() != 0) {
                            sb.append(substring);
                            substring = sb.toString();
                            sb.setLength(0);
                        }
                        arrayList.add(substring);
                    }
                    i5 = indexOf + 2;
                } else {
                    throw new IllegalArgumentException(a2.l.n("Invalid encoded resource path: \"", str, "\""));
                }
            }
            list = arrayList;
        }
        a2.p pVar = a2.p.f51d;
        if (list.isEmpty()) {
            return a2.p.f51d;
        }
        return new a2.e(list);
    }

    public static void j(File file) {
        Path path;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                path = file.toPath();
                Files.deleteIfExists(path);
            } catch (IOException e6) {
                throw new IOException("Failed to delete file " + file + ": " + e6);
            }
        } else if (!file.delete() && file.exists()) {
            throw new IOException("Failed to delete file " + file);
        }
    }

    public static String k(a2.e eVar) {
        StringBuilder sb = new StringBuilder();
        int size = eVar.c.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (sb.length() > 0) {
                sb.append((char) 1);
                sb.append((char) 1);
            }
            String g5 = eVar.g(i5);
            int length = g5.length();
            for (int i6 = 0; i6 < length; i6++) {
                char charAt = g5.charAt(i6);
                if (charAt != 0) {
                    if (charAt == 1) {
                        sb.append((char) 1);
                        charAt = 17;
                    }
                } else {
                    sb.append((char) 1);
                    charAt = 16;
                }
                sb.append(charAt);
            }
        }
        sb.append((char) 1);
        sb.append((char) 1);
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [p4.p, q4.h] */
    public static final i4.j l(i4.j jVar, i4.j jVar2, boolean z5) {
        Boolean bool = Boolean.FALSE;
        x4.o oVar = x4.o.f4206f;
        boolean booleanValue = ((Boolean) jVar.B(bool, oVar)).booleanValue();
        boolean booleanValue2 = ((Boolean) jVar2.B(bool, oVar)).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return jVar.q(jVar2);
        }
        i4.k kVar = i4.k.c;
        i4.j jVar3 = (i4.j) jVar.B(kVar, new q4.h(2));
        i4.j jVar4 = jVar2;
        if (booleanValue2) {
            jVar4 = jVar2.B(kVar, x4.o.f4205e);
        }
        return jVar3.q(jVar4);
    }

    public static final Class m(u4.b bVar) {
        g(bVar, "<this>");
        Class a6 = ((q4.c) bVar).a();
        if (a6.isPrimitive()) {
            String name = a6.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    return !name.equals("double") ? a6 : Double.class;
                case 104431:
                    return !name.equals("int") ? a6 : Integer.class;
                case 3039496:
                    return !name.equals("byte") ? a6 : Byte.class;
                case 3052374:
                    return !name.equals("char") ? a6 : Character.class;
                case 3327612:
                    return !name.equals("long") ? a6 : Long.class;
                case 3625364:
                    return !name.equals("void") ? a6 : Void.class;
                case 64711720:
                    return !name.equals("boolean") ? a6 : Boolean.class;
                case 97526364:
                    return !name.equals("float") ? a6 : Float.class;
                case 109413500:
                    return !name.equals("short") ? a6 : Short.class;
                default:
                    return a6;
            }
        }
        return a6;
    }

    public static final boolean p(int i5) {
        return i5 == 1 || i5 == 2;
    }

    public static List q(Object obj) {
        List singletonList = Collections.singletonList(obj);
        f(singletonList, "singletonList(...)");
        return singletonList;
    }

    public static List r(Object... objArr) {
        if (objArr.length > 0) {
            List asList = Arrays.asList(objArr);
            f(asList, "asList(...)");
            return asList;
        }
        return o.c;
    }

    public static i4.j s(i4.j jVar, i4.j jVar2) {
        g(jVar2, "context");
        return jVar2 == i4.k.c ? jVar : (i4.j) jVar2.B(jVar, i4.c.f1533f);
    }

    public static void t(b3.c cVar) {
        try {
            GeneratedPluginRegistrant.class.getDeclaredMethod("registerWith", b3.c.class).invoke(null, cVar);
        } catch (Exception e6) {
            Log.e("GeneratedPluginsRegister", "Tried to automatically register plugins with FlutterEngine (" + cVar + ") but could not find or invoke the GeneratedPluginRegistrant.");
            Log.e("GeneratedPluginsRegister", "Received exception while registering", e6);
        }
    }

    public static final void v(b0 b0Var, i4.e eVar, boolean z5) {
        Object i5 = b0Var.i();
        Throwable d6 = b0Var.d(i5);
        Object t5 = d6 != null ? t0.a.t(d6) : b0Var.g(i5);
        if (!z5) {
            eVar.j(t5);
            return;
        }
        e(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        c5.h hVar = (c5.h) eVar;
        i4.e eVar2 = hVar.f538g;
        i4.j f6 = eVar2.f();
        Object c = c5.b0.c(f6, hVar.f540i);
        if (c != c5.b0.f525a) {
            A(eVar2, f6);
        }
        try {
            eVar2.j(t5);
        } finally {
            c5.b0.a(f6, c);
        }
    }

    public static void w(String str, RuntimeException runtimeException) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i5 = -1;
        for (int i6 = 0; i6 < length; i6++) {
            if (str.equals(stackTrace[i6].getClassName())) {
                i5 = i6;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i5 + 1, length));
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
        if (r9 == '+') goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ef  */
    /* JADX WARN: Type inference failed for: r7v0, types: [t4.c, t4.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long y(java.lang.String r24, long r25, long r27, long r29) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h4.i.y(java.lang.String, long, long, long):long");
    }

    public static int z(String str, int i5, int i6, int i7, int i8) {
        if ((i8 & 4) != 0) {
            i6 = 1;
        }
        if ((i8 & 8) != 0) {
            i7 = Integer.MAX_VALUE;
        }
        return (int) y(str, i5, i6, i7);
    }

    public abstract f1.p n();

    public abstract void o();

    public abstract void u();

    public abstract void x(e2.p pVar);
}
