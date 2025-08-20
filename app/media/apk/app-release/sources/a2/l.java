package a2;

import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import m2.a2;
import m2.h2;
import q.c0;
import q.w;
import x1.u;
import x4.x;
/* loaded from: classes.dex */
public abstract /* synthetic */ class l {
    public static /* synthetic */ String A(int i5) {
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? "null" : "RESULT_NOT_SET" : "MISSING" : "FOUND";
    }

    public static /* synthetic */ String B(int i5) {
        switch (i5) {
            case 1:
                return "NULL_VALUE";
            case 2:
                return "BOOLEAN_VALUE";
            case 3:
                return "INTEGER_VALUE";
            case 4:
                return "DOUBLE_VALUE";
            case 5:
                return "TIMESTAMP_VALUE";
            case 6:
                return "STRING_VALUE";
            case 7:
                return "BYTES_VALUE";
            case 8:
                return "REFERENCE_VALUE";
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                return "GEO_POINT_VALUE";
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                return "ARRAY_VALUE";
            case 11:
                return "MAP_VALUE";
            case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                return "VALUETYPE_NOT_SET";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String C(int i5) {
        switch (i5) {
            case 1:
                return "BEGIN_ARRAY";
            case 2:
                return "END_ARRAY";
            case 3:
                return "BEGIN_OBJECT";
            case 4:
                return "END_OBJECT";
            case 5:
                return "NAME";
            case 6:
                return "STRING";
            case 7:
                return "NUMBER";
            case 8:
                return "BOOLEAN";
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                return "NULL";
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                return "END_DOCUMENT";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String D(int i5) {
        return i5 != 1 ? i5 != 2 ? "null" : "CACHE" : "DEFAULT_SOURCE";
    }

    public static /* synthetic */ int E(String str) {
        if (str != null) {
            if (str.equals("opaque")) {
                return 1;
            }
            if (str.equals("transparent")) {
                return 2;
            }
            throw new IllegalArgumentException("No enum constant io.flutter.embedding.android.FlutterActivityLaunchConfigs.BackgroundMode.".concat(str));
        }
        throw new NullPointerException("Name is null");
    }

    public static int a(String str) {
        int[] e6;
        for (int i5 : c0.e(5)) {
            String d6 = d(i5);
            if ((d6 == null && str == null) || (d6 != null && d6.equals(str))) {
                return i5;
            }
        }
        throw new NoSuchFieldException(m("No such HapticFeedbackType: ", str));
    }

    public static int b(String str) {
        int[] e6;
        for (int i5 : c0.e(2)) {
            if (e(i5).equals(str)) {
                return i5;
            }
        }
        throw new NoSuchFieldException(m("No such SoundType: ", str));
    }

    public static /* synthetic */ String c(int i5) {
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 != 3) {
                    if (i5 == 4) {
                        return "DeviceOrientation.landscapeRight";
                    }
                    throw null;
                }
                return "DeviceOrientation.landscapeLeft";
            }
            return "DeviceOrientation.portraitDown";
        }
        return "DeviceOrientation.portraitUp";
    }

    public static /* synthetic */ String d(int i5) {
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 != 3) {
                    if (i5 != 4) {
                        if (i5 == 5) {
                            return "HapticFeedbackType.selectionClick";
                        }
                        throw null;
                    }
                    return "HapticFeedbackType.heavyImpact";
                }
                return "HapticFeedbackType.mediumImpact";
            }
            return "HapticFeedbackType.lightImpact";
        }
        return null;
    }

    public static /* synthetic */ String e(int i5) {
        if (i5 != 1) {
            if (i5 == 2) {
                return "SystemSoundType.alert";
            }
            throw null;
        }
        return "SystemSoundType.click";
    }

    public static /* synthetic */ String f(int i5) {
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 != 3) {
                    if (i5 == 4) {
                        return "SystemUiMode.edgeToEdge";
                    }
                    throw null;
                }
                return "SystemUiMode.immersiveSticky";
            }
            return "SystemUiMode.immersive";
        }
        return "SystemUiMode.leanBack";
    }

    public static /* synthetic */ String g(int i5) {
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 != 3) {
                    if (i5 == 4) {
                        return "TextCapitalization.none";
                    }
                    throw null;
                }
                return "TextCapitalization.sentences";
            }
            return "TextCapitalization.words";
        }
        return "TextCapitalization.characters";
    }

    public static /* synthetic */ String h(int i5) {
        switch (i5) {
            case 1:
                return "TextInputType.text";
            case 2:
                return "TextInputType.datetime";
            case 3:
                return "TextInputType.name";
            case 4:
                return "TextInputType.address";
            case 5:
                return "TextInputType.number";
            case 6:
                return "TextInputType.phone";
            case 7:
                return "TextInputType.multiline";
            case 8:
                return "TextInputType.emailAddress";
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                return "TextInputType.url";
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                return "TextInputType.visiblePassword";
            case 11:
                return "TextInputType.none";
            case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                return "TextInputType.webSearch";
            case 13:
                return "TextInputType.twitter";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String i(int i5) {
        if (i5 != 1) {
            if (i5 == 2) {
                return "dark";
            }
            throw null;
        }
        return "light";
    }

    public static /* synthetic */ int j(int i5) {
        switch (i5) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 8;
            case 5:
                return 16;
            case 6:
                return 32;
            case 7:
                return 64;
            case 8:
                return 128;
            case h2.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                return 256;
            case h2.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                return 512;
            case 11:
                return 1024;
            case a2.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                return 2048;
            case 13:
                return 4096;
            case 14:
                return 8192;
            case 15:
                return 16384;
            case 16:
                return 32768;
            case h2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return 65536;
            case h2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return 131072;
            case 19:
                return 262144;
            case 20:
                return 524288;
            case 21:
                return 1048576;
            case 22:
                return 2097152;
            case 23:
                return 4194304;
            case 24:
                return 8388608;
            case 25:
                return 16777216;
            case 26:
                return 33554432;
            case 27:
                return 67108864;
            case 28:
                return 134217728;
            case 29:
                return 268435456;
            default:
                throw null;
        }
    }

    public static /* synthetic */ long k(int i5) {
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 != 3) {
                    if (i5 != 4) {
                        if (i5 == 5) {
                            return 4L;
                        }
                        throw null;
                    }
                    return 3L;
                }
                return 2L;
            }
            return 1L;
        }
        return 0L;
    }

    public static /* synthetic */ long l(int i5) {
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 == 3) {
                    return 2L;
                }
                throw null;
            }
            return 1L;
        }
        return 0L;
    }

    public static String m(String str, String str2) {
        return str + str2;
    }

    public static String n(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String o(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder p(String str, int i5, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i5);
        sb.append(str2);
        return sb;
    }

    public static /* synthetic */ Iterator q() {
        try {
            return Arrays.asList(new y4.b()).iterator();
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static /* synthetic */ void r(int i5, String str) {
        if (i5 == 0) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = h4.i.class.getName();
            int i6 = 0;
            while (!stackTrace[i6].getClassName().equals(name)) {
                i6++;
            }
            while (stackTrace[i6].getClassName().equals(name)) {
                i6++;
            }
            StackTraceElement stackTraceElement = stackTrace[i6];
            String className = stackTraceElement.getClassName();
            String methodName = stackTraceElement.getMethodName();
            NullPointerException nullPointerException = new NullPointerException("Parameter specified as non-null is null: method " + className + "." + methodName + ", parameter " + str);
            h4.i.w(h4.i.class.getName(), nullPointerException);
            throw nullPointerException;
        }
    }

    public static /* synthetic */ void s(Object obj) {
        throw new ClassCastException();
    }

    public static /* synthetic */ Iterator t() {
        try {
            return Arrays.asList(new y4.a()).iterator();
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static /* synthetic */ void u(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void v(j3.f fVar, final n3.h hVar) {
        w wVar = new w(fVar, "dev.flutter.pigeon.FirebaseAppHostApi.setAutomaticDataCollectionEnabled", new Object(), null);
        if (hVar != null) {
            wVar.i(new j3.b() { // from class: n3.f
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    int i5 = r2;
                    h hVar2 = hVar;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj;
                            final String str = (String) arrayList2.get(0);
                            final Boolean bool = (Boolean) arrayList2.get(1);
                            g gVar = new g(arrayList, eVar, 0);
                            ((c) hVar2).getClass();
                            final f1.i iVar = new f1.i();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: n3.b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i6 = r4;
                                    f1.i iVar2 = iVar;
                                    Boolean bool2 = bool;
                                    String str2 = str;
                                    switch (i6) {
                                        case 0:
                                            HashMap hashMap = c.c;
                                            try {
                                                l1.h.e(str2).l(bool2);
                                                iVar2.b(null);
                                                return;
                                            } catch (Exception e6) {
                                                iVar2.a(e6);
                                                return;
                                            }
                                        default:
                                            HashMap hashMap2 = c.c;
                                            try {
                                                l1.h e7 = l1.h.e(str2);
                                                boolean booleanValue = bool2.booleanValue();
                                                e7.a();
                                                if (e7.f1919e.compareAndSet(!booleanValue, booleanValue)) {
                                                    boolean z5 = n0.c.f2044e.f2045a.get();
                                                    if (booleanValue && z5) {
                                                        e7.j(true);
                                                    } else if (!booleanValue && z5) {
                                                        e7.j(false);
                                                    }
                                                }
                                                iVar2.b(null);
                                                return;
                                            } catch (Exception e8) {
                                                iVar2.a(e8);
                                                return;
                                            }
                                    }
                                }
                            });
                            c.d(iVar, gVar);
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj;
                            final String str2 = (String) arrayList4.get(0);
                            final Boolean bool2 = (Boolean) arrayList4.get(1);
                            g gVar2 = new g(arrayList3, eVar, 1);
                            ((c) hVar2).getClass();
                            final f1.i iVar2 = new f1.i();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: n3.b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i6 = r4;
                                    f1.i iVar22 = iVar2;
                                    Boolean bool22 = bool2;
                                    String str22 = str2;
                                    switch (i6) {
                                        case 0:
                                            HashMap hashMap = c.c;
                                            try {
                                                l1.h.e(str22).l(bool22);
                                                iVar22.b(null);
                                                return;
                                            } catch (Exception e6) {
                                                iVar22.a(e6);
                                                return;
                                            }
                                        default:
                                            HashMap hashMap2 = c.c;
                                            try {
                                                l1.h e7 = l1.h.e(str22);
                                                boolean booleanValue = bool22.booleanValue();
                                                e7.a();
                                                if (e7.f1919e.compareAndSet(!booleanValue, booleanValue)) {
                                                    boolean z5 = n0.c.f2044e.f2045a.get();
                                                    if (booleanValue && z5) {
                                                        e7.j(true);
                                                    } else if (!booleanValue && z5) {
                                                        e7.j(false);
                                                    }
                                                }
                                                iVar22.b(null);
                                                return;
                                            } catch (Exception e8) {
                                                iVar22.a(e8);
                                                return;
                                            }
                                    }
                                }
                            });
                            c.d(iVar2, gVar2);
                            return;
                        default:
                            g gVar3 = new g(new ArrayList(), eVar, 2);
                            ((c) hVar2).getClass();
                            f1.i iVar3 = new f1.i();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new q.b((String) ((ArrayList) obj).get(0), 29, iVar3));
                            c.d(iVar3, gVar3);
                            return;
                    }
                }
            });
        } else {
            wVar.i(null);
        }
        w wVar2 = new w(fVar, "dev.flutter.pigeon.FirebaseAppHostApi.setAutomaticResourceManagementEnabled", new Object(), null);
        if (hVar != null) {
            wVar2.i(new j3.b() { // from class: n3.f
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    int i5 = r2;
                    h hVar2 = hVar;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj;
                            final String str = (String) arrayList2.get(0);
                            final Boolean bool = (Boolean) arrayList2.get(1);
                            g gVar = new g(arrayList, eVar, 0);
                            ((c) hVar2).getClass();
                            final f1.i iVar = new f1.i();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: n3.b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i6 = r4;
                                    f1.i iVar22 = iVar;
                                    Boolean bool22 = bool;
                                    String str22 = str;
                                    switch (i6) {
                                        case 0:
                                            HashMap hashMap = c.c;
                                            try {
                                                l1.h.e(str22).l(bool22);
                                                iVar22.b(null);
                                                return;
                                            } catch (Exception e6) {
                                                iVar22.a(e6);
                                                return;
                                            }
                                        default:
                                            HashMap hashMap2 = c.c;
                                            try {
                                                l1.h e7 = l1.h.e(str22);
                                                boolean booleanValue = bool22.booleanValue();
                                                e7.a();
                                                if (e7.f1919e.compareAndSet(!booleanValue, booleanValue)) {
                                                    boolean z5 = n0.c.f2044e.f2045a.get();
                                                    if (booleanValue && z5) {
                                                        e7.j(true);
                                                    } else if (!booleanValue && z5) {
                                                        e7.j(false);
                                                    }
                                                }
                                                iVar22.b(null);
                                                return;
                                            } catch (Exception e8) {
                                                iVar22.a(e8);
                                                return;
                                            }
                                    }
                                }
                            });
                            c.d(iVar, gVar);
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj;
                            final String str2 = (String) arrayList4.get(0);
                            final Boolean bool2 = (Boolean) arrayList4.get(1);
                            g gVar2 = new g(arrayList3, eVar, 1);
                            ((c) hVar2).getClass();
                            final f1.i iVar2 = new f1.i();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: n3.b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i6 = r4;
                                    f1.i iVar22 = iVar2;
                                    Boolean bool22 = bool2;
                                    String str22 = str2;
                                    switch (i6) {
                                        case 0:
                                            HashMap hashMap = c.c;
                                            try {
                                                l1.h.e(str22).l(bool22);
                                                iVar22.b(null);
                                                return;
                                            } catch (Exception e6) {
                                                iVar22.a(e6);
                                                return;
                                            }
                                        default:
                                            HashMap hashMap2 = c.c;
                                            try {
                                                l1.h e7 = l1.h.e(str22);
                                                boolean booleanValue = bool22.booleanValue();
                                                e7.a();
                                                if (e7.f1919e.compareAndSet(!booleanValue, booleanValue)) {
                                                    boolean z5 = n0.c.f2044e.f2045a.get();
                                                    if (booleanValue && z5) {
                                                        e7.j(true);
                                                    } else if (!booleanValue && z5) {
                                                        e7.j(false);
                                                    }
                                                }
                                                iVar22.b(null);
                                                return;
                                            } catch (Exception e8) {
                                                iVar22.a(e8);
                                                return;
                                            }
                                    }
                                }
                            });
                            c.d(iVar2, gVar2);
                            return;
                        default:
                            g gVar3 = new g(new ArrayList(), eVar, 2);
                            ((c) hVar2).getClass();
                            f1.i iVar3 = new f1.i();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new q.b((String) ((ArrayList) obj).get(0), 29, iVar3));
                            c.d(iVar3, gVar3);
                            return;
                    }
                }
            });
        } else {
            wVar2.i(null);
        }
        w wVar3 = new w(fVar, "dev.flutter.pigeon.FirebaseAppHostApi.delete", new Object(), null);
        if (hVar != null) {
            wVar3.i(new j3.b() { // from class: n3.f
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    int i5 = r2;
                    h hVar2 = hVar;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj;
                            final String str = (String) arrayList2.get(0);
                            final Boolean bool = (Boolean) arrayList2.get(1);
                            g gVar = new g(arrayList, eVar, 0);
                            ((c) hVar2).getClass();
                            final f1.i iVar = new f1.i();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: n3.b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i6 = r4;
                                    f1.i iVar22 = iVar;
                                    Boolean bool22 = bool;
                                    String str22 = str;
                                    switch (i6) {
                                        case 0:
                                            HashMap hashMap = c.c;
                                            try {
                                                l1.h.e(str22).l(bool22);
                                                iVar22.b(null);
                                                return;
                                            } catch (Exception e6) {
                                                iVar22.a(e6);
                                                return;
                                            }
                                        default:
                                            HashMap hashMap2 = c.c;
                                            try {
                                                l1.h e7 = l1.h.e(str22);
                                                boolean booleanValue = bool22.booleanValue();
                                                e7.a();
                                                if (e7.f1919e.compareAndSet(!booleanValue, booleanValue)) {
                                                    boolean z5 = n0.c.f2044e.f2045a.get();
                                                    if (booleanValue && z5) {
                                                        e7.j(true);
                                                    } else if (!booleanValue && z5) {
                                                        e7.j(false);
                                                    }
                                                }
                                                iVar22.b(null);
                                                return;
                                            } catch (Exception e8) {
                                                iVar22.a(e8);
                                                return;
                                            }
                                    }
                                }
                            });
                            c.d(iVar, gVar);
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj;
                            final String str2 = (String) arrayList4.get(0);
                            final Boolean bool2 = (Boolean) arrayList4.get(1);
                            g gVar2 = new g(arrayList3, eVar, 1);
                            ((c) hVar2).getClass();
                            final f1.i iVar2 = new f1.i();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: n3.b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i6 = r4;
                                    f1.i iVar22 = iVar2;
                                    Boolean bool22 = bool2;
                                    String str22 = str2;
                                    switch (i6) {
                                        case 0:
                                            HashMap hashMap = c.c;
                                            try {
                                                l1.h.e(str22).l(bool22);
                                                iVar22.b(null);
                                                return;
                                            } catch (Exception e6) {
                                                iVar22.a(e6);
                                                return;
                                            }
                                        default:
                                            HashMap hashMap2 = c.c;
                                            try {
                                                l1.h e7 = l1.h.e(str22);
                                                boolean booleanValue = bool22.booleanValue();
                                                e7.a();
                                                if (e7.f1919e.compareAndSet(!booleanValue, booleanValue)) {
                                                    boolean z5 = n0.c.f2044e.f2045a.get();
                                                    if (booleanValue && z5) {
                                                        e7.j(true);
                                                    } else if (!booleanValue && z5) {
                                                        e7.j(false);
                                                    }
                                                }
                                                iVar22.b(null);
                                                return;
                                            } catch (Exception e8) {
                                                iVar22.a(e8);
                                                return;
                                            }
                                    }
                                }
                            });
                            c.d(iVar2, gVar2);
                            return;
                        default:
                            g gVar3 = new g(new ArrayList(), eVar, 2);
                            ((c) hVar2).getClass();
                            f1.i iVar3 = new f1.i();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new q.b((String) ((ArrayList) obj).get(0), 29, iVar3));
                            c.d(iVar3, gVar3);
                            return;
                    }
                }
            });
        } else {
            wVar3.i(null);
        }
    }

    public static void w(j3.f fVar, final n3.j jVar) {
        n3.k kVar = n3.k.f2141d;
        w wVar = new w(fVar, "dev.flutter.pigeon.FirebaseCoreHostApi.initializeApp", kVar, null);
        if (jVar != null) {
            wVar.i(new j3.b() { // from class: n3.i
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    int i5 = r2;
                    j jVar2 = jVar;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj;
                            l lVar = (l) arrayList2.get(1);
                            g gVar = new g(arrayList, eVar, 3);
                            c cVar = (c) jVar2;
                            cVar.getClass();
                            f1.i iVar = new f1.i();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new u(cVar, lVar, (String) arrayList2.get(0), iVar, 1));
                            c.d(iVar, gVar);
                            return;
                        case 1:
                            g gVar2 = new g(new ArrayList(), eVar, 4);
                            final c cVar2 = (c) jVar2;
                            cVar2.getClass();
                            final f1.i iVar2 = new f1.i();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: n3.a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ArrayList arrayList3;
                                    switch (r3) {
                                        case 0:
                                            f1.i iVar3 = iVar2;
                                            HashMap hashMap = c.c;
                                            c cVar3 = cVar2;
                                            cVar3.getClass();
                                            try {
                                                l1.l a6 = l1.l.a(cVar3.f2130a);
                                                if (a6 == null) {
                                                    iVar3.a(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
                                                } else {
                                                    iVar3.b(c.c(a6));
                                                }
                                                return;
                                            } catch (Exception e6) {
                                                iVar3.a(e6);
                                                return;
                                            }
                                        default:
                                            c cVar4 = cVar2;
                                            f1.i iVar4 = iVar2;
                                            HashMap hashMap2 = c.c;
                                            cVar4.getClass();
                                            try {
                                                if (!cVar4.f2131b) {
                                                    cVar4.f2131b = true;
                                                } else {
                                                    x.a(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
                                                }
                                                synchronized (l1.h.f1914k) {
                                                    arrayList3 = new ArrayList(l1.h.f1915l.values());
                                                }
                                                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                                                Iterator it = arrayList3.iterator();
                                                while (it.hasNext()) {
                                                    f1.i iVar5 = new f1.i();
                                                    FlutterFirebasePlugin.cachedThreadPool.execute(new q.c(cVar4, (l1.h) it.next(), iVar5, 10));
                                                    arrayList4.add((m) x.a(iVar5.f1234a));
                                                }
                                                iVar4.b(arrayList4);
                                                return;
                                            } catch (Exception e7) {
                                                iVar4.a(e7);
                                                return;
                                            }
                                    }
                                }
                            });
                            c.d(iVar2, gVar2);
                            return;
                        default:
                            g gVar3 = new g(new ArrayList(), eVar, 5);
                            final c cVar3 = (c) jVar2;
                            cVar3.getClass();
                            final f1.i iVar3 = new f1.i();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: n3.a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ArrayList arrayList3;
                                    switch (r3) {
                                        case 0:
                                            f1.i iVar32 = iVar3;
                                            HashMap hashMap = c.c;
                                            c cVar32 = cVar3;
                                            cVar32.getClass();
                                            try {
                                                l1.l a6 = l1.l.a(cVar32.f2130a);
                                                if (a6 == null) {
                                                    iVar32.a(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
                                                } else {
                                                    iVar32.b(c.c(a6));
                                                }
                                                return;
                                            } catch (Exception e6) {
                                                iVar32.a(e6);
                                                return;
                                            }
                                        default:
                                            c cVar4 = cVar3;
                                            f1.i iVar4 = iVar3;
                                            HashMap hashMap2 = c.c;
                                            cVar4.getClass();
                                            try {
                                                if (!cVar4.f2131b) {
                                                    cVar4.f2131b = true;
                                                } else {
                                                    x.a(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
                                                }
                                                synchronized (l1.h.f1914k) {
                                                    arrayList3 = new ArrayList(l1.h.f1915l.values());
                                                }
                                                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                                                Iterator it = arrayList3.iterator();
                                                while (it.hasNext()) {
                                                    f1.i iVar5 = new f1.i();
                                                    FlutterFirebasePlugin.cachedThreadPool.execute(new q.c(cVar4, (l1.h) it.next(), iVar5, 10));
                                                    arrayList4.add((m) x.a(iVar5.f1234a));
                                                }
                                                iVar4.b(arrayList4);
                                                return;
                                            } catch (Exception e7) {
                                                iVar4.a(e7);
                                                return;
                                            }
                                    }
                                }
                            });
                            c.d(iVar3, gVar3);
                            return;
                    }
                }
            });
        } else {
            wVar.i(null);
        }
        w wVar2 = new w(fVar, "dev.flutter.pigeon.FirebaseCoreHostApi.initializeCore", kVar, null);
        if (jVar != null) {
            wVar2.i(new j3.b() { // from class: n3.i
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    int i5 = r2;
                    j jVar2 = jVar;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj;
                            l lVar = (l) arrayList2.get(1);
                            g gVar = new g(arrayList, eVar, 3);
                            c cVar = (c) jVar2;
                            cVar.getClass();
                            f1.i iVar = new f1.i();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new u(cVar, lVar, (String) arrayList2.get(0), iVar, 1));
                            c.d(iVar, gVar);
                            return;
                        case 1:
                            g gVar2 = new g(new ArrayList(), eVar, 4);
                            final c cVar2 = (c) jVar2;
                            cVar2.getClass();
                            final f1.i iVar2 = new f1.i();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: n3.a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ArrayList arrayList3;
                                    switch (r3) {
                                        case 0:
                                            f1.i iVar32 = iVar2;
                                            HashMap hashMap = c.c;
                                            c cVar32 = cVar2;
                                            cVar32.getClass();
                                            try {
                                                l1.l a6 = l1.l.a(cVar32.f2130a);
                                                if (a6 == null) {
                                                    iVar32.a(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
                                                } else {
                                                    iVar32.b(c.c(a6));
                                                }
                                                return;
                                            } catch (Exception e6) {
                                                iVar32.a(e6);
                                                return;
                                            }
                                        default:
                                            c cVar4 = cVar2;
                                            f1.i iVar4 = iVar2;
                                            HashMap hashMap2 = c.c;
                                            cVar4.getClass();
                                            try {
                                                if (!cVar4.f2131b) {
                                                    cVar4.f2131b = true;
                                                } else {
                                                    x.a(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
                                                }
                                                synchronized (l1.h.f1914k) {
                                                    arrayList3 = new ArrayList(l1.h.f1915l.values());
                                                }
                                                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                                                Iterator it = arrayList3.iterator();
                                                while (it.hasNext()) {
                                                    f1.i iVar5 = new f1.i();
                                                    FlutterFirebasePlugin.cachedThreadPool.execute(new q.c(cVar4, (l1.h) it.next(), iVar5, 10));
                                                    arrayList4.add((m) x.a(iVar5.f1234a));
                                                }
                                                iVar4.b(arrayList4);
                                                return;
                                            } catch (Exception e7) {
                                                iVar4.a(e7);
                                                return;
                                            }
                                    }
                                }
                            });
                            c.d(iVar2, gVar2);
                            return;
                        default:
                            g gVar3 = new g(new ArrayList(), eVar, 5);
                            final c cVar3 = (c) jVar2;
                            cVar3.getClass();
                            final f1.i iVar3 = new f1.i();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: n3.a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ArrayList arrayList3;
                                    switch (r3) {
                                        case 0:
                                            f1.i iVar32 = iVar3;
                                            HashMap hashMap = c.c;
                                            c cVar32 = cVar3;
                                            cVar32.getClass();
                                            try {
                                                l1.l a6 = l1.l.a(cVar32.f2130a);
                                                if (a6 == null) {
                                                    iVar32.a(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
                                                } else {
                                                    iVar32.b(c.c(a6));
                                                }
                                                return;
                                            } catch (Exception e6) {
                                                iVar32.a(e6);
                                                return;
                                            }
                                        default:
                                            c cVar4 = cVar3;
                                            f1.i iVar4 = iVar3;
                                            HashMap hashMap2 = c.c;
                                            cVar4.getClass();
                                            try {
                                                if (!cVar4.f2131b) {
                                                    cVar4.f2131b = true;
                                                } else {
                                                    x.a(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
                                                }
                                                synchronized (l1.h.f1914k) {
                                                    arrayList3 = new ArrayList(l1.h.f1915l.values());
                                                }
                                                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                                                Iterator it = arrayList3.iterator();
                                                while (it.hasNext()) {
                                                    f1.i iVar5 = new f1.i();
                                                    FlutterFirebasePlugin.cachedThreadPool.execute(new q.c(cVar4, (l1.h) it.next(), iVar5, 10));
                                                    arrayList4.add((m) x.a(iVar5.f1234a));
                                                }
                                                iVar4.b(arrayList4);
                                                return;
                                            } catch (Exception e7) {
                                                iVar4.a(e7);
                                                return;
                                            }
                                    }
                                }
                            });
                            c.d(iVar3, gVar3);
                            return;
                    }
                }
            });
        } else {
            wVar2.i(null);
        }
        w wVar3 = new w(fVar, "dev.flutter.pigeon.FirebaseCoreHostApi.optionsFromResource", kVar, null);
        if (jVar != null) {
            wVar3.i(new j3.b() { // from class: n3.i
                @Override // j3.b
                public final void m(Object obj, f.e eVar) {
                    int i5 = r2;
                    j jVar2 = jVar;
                    switch (i5) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj;
                            l lVar = (l) arrayList2.get(1);
                            g gVar = new g(arrayList, eVar, 3);
                            c cVar = (c) jVar2;
                            cVar.getClass();
                            f1.i iVar = new f1.i();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new u(cVar, lVar, (String) arrayList2.get(0), iVar, 1));
                            c.d(iVar, gVar);
                            return;
                        case 1:
                            g gVar2 = new g(new ArrayList(), eVar, 4);
                            final c cVar2 = (c) jVar2;
                            cVar2.getClass();
                            final f1.i iVar2 = new f1.i();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: n3.a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ArrayList arrayList3;
                                    switch (r3) {
                                        case 0:
                                            f1.i iVar32 = iVar2;
                                            HashMap hashMap = c.c;
                                            c cVar32 = cVar2;
                                            cVar32.getClass();
                                            try {
                                                l1.l a6 = l1.l.a(cVar32.f2130a);
                                                if (a6 == null) {
                                                    iVar32.a(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
                                                } else {
                                                    iVar32.b(c.c(a6));
                                                }
                                                return;
                                            } catch (Exception e6) {
                                                iVar32.a(e6);
                                                return;
                                            }
                                        default:
                                            c cVar4 = cVar2;
                                            f1.i iVar4 = iVar2;
                                            HashMap hashMap2 = c.c;
                                            cVar4.getClass();
                                            try {
                                                if (!cVar4.f2131b) {
                                                    cVar4.f2131b = true;
                                                } else {
                                                    x.a(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
                                                }
                                                synchronized (l1.h.f1914k) {
                                                    arrayList3 = new ArrayList(l1.h.f1915l.values());
                                                }
                                                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                                                Iterator it = arrayList3.iterator();
                                                while (it.hasNext()) {
                                                    f1.i iVar5 = new f1.i();
                                                    FlutterFirebasePlugin.cachedThreadPool.execute(new q.c(cVar4, (l1.h) it.next(), iVar5, 10));
                                                    arrayList4.add((m) x.a(iVar5.f1234a));
                                                }
                                                iVar4.b(arrayList4);
                                                return;
                                            } catch (Exception e7) {
                                                iVar4.a(e7);
                                                return;
                                            }
                                    }
                                }
                            });
                            c.d(iVar2, gVar2);
                            return;
                        default:
                            g gVar3 = new g(new ArrayList(), eVar, 5);
                            final c cVar3 = (c) jVar2;
                            cVar3.getClass();
                            final f1.i iVar3 = new f1.i();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: n3.a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ArrayList arrayList3;
                                    switch (r3) {
                                        case 0:
                                            f1.i iVar32 = iVar3;
                                            HashMap hashMap = c.c;
                                            c cVar32 = cVar3;
                                            cVar32.getClass();
                                            try {
                                                l1.l a6 = l1.l.a(cVar32.f2130a);
                                                if (a6 == null) {
                                                    iVar32.a(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
                                                } else {
                                                    iVar32.b(c.c(a6));
                                                }
                                                return;
                                            } catch (Exception e6) {
                                                iVar32.a(e6);
                                                return;
                                            }
                                        default:
                                            c cVar4 = cVar3;
                                            f1.i iVar4 = iVar3;
                                            HashMap hashMap2 = c.c;
                                            cVar4.getClass();
                                            try {
                                                if (!cVar4.f2131b) {
                                                    cVar4.f2131b = true;
                                                } else {
                                                    x.a(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
                                                }
                                                synchronized (l1.h.f1914k) {
                                                    arrayList3 = new ArrayList(l1.h.f1915l.values());
                                                }
                                                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                                                Iterator it = arrayList3.iterator();
                                                while (it.hasNext()) {
                                                    f1.i iVar5 = new f1.i();
                                                    FlutterFirebasePlugin.cachedThreadPool.execute(new q.c(cVar4, (l1.h) it.next(), iVar5, 10));
                                                    arrayList4.add((m) x.a(iVar5.f1234a));
                                                }
                                                iVar4.b(arrayList4);
                                                return;
                                            } catch (Exception e7) {
                                                iVar4.a(e7);
                                                return;
                                            }
                                    }
                                }
                            });
                            c.d(iVar3, gVar3);
                            return;
                    }
                }
            });
        } else {
            wVar3.i(null);
        }
    }

    public static /* synthetic */ String x(int i5) {
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? "null" : "CONTAINS" : "DESCENDING" : "ASCENDING";
    }

    public static /* synthetic */ String y(int i5) {
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? "null" : "SYNCED" : "HAS_COMMITTED_MUTATIONS" : "HAS_LOCAL_MUTATIONS";
    }

    public static /* synthetic */ String z(int i5) {
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? "null" : "UNKNOWN_DOCUMENT" : "NO_DOCUMENT" : "FOUND_DOCUMENT" : "INVALID";
    }
}
