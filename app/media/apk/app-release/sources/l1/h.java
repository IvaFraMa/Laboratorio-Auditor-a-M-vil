package l1;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.firestore.FirebaseFirestore;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import u1.n0;
/* loaded from: classes.dex */
public final class h {

    /* renamed from: k  reason: collision with root package name */
    public static final Object f1914k = new Object();

    /* renamed from: l  reason: collision with root package name */
    public static final g.b f1915l = new g.l();

    /* renamed from: a  reason: collision with root package name */
    public final Context f1916a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1917b;
    public final l c;

    /* renamed from: d  reason: collision with root package name */
    public final p1.i f1918d;

    /* renamed from: g  reason: collision with root package name */
    public final p1.p f1921g;

    /* renamed from: h  reason: collision with root package name */
    public final g2.c f1922h;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicBoolean f1919e = new AtomicBoolean(false);

    /* renamed from: f  reason: collision with root package name */
    public final AtomicBoolean f1920f = new AtomicBoolean();

    /* renamed from: i  reason: collision with root package name */
    public final CopyOnWriteArrayList f1923i = new CopyOnWriteArrayList();

    /* renamed from: j  reason: collision with root package name */
    public final CopyOnWriteArrayList f1924j = new CopyOnWriteArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00bd A[LOOP:0: B:24:0x00b7->B:26:0x00bd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0173  */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public h(android.content.Context r9, l1.l r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l1.h.<init>(android.content.Context, l1.l, java.lang.String):void");
    }

    public static ArrayList c() {
        ArrayList arrayList = new ArrayList();
        synchronized (f1914k) {
            try {
                Iterator it = ((g.j) f1915l.values()).iterator();
                while (it.hasNext()) {
                    h hVar = (h) it.next();
                    hVar.a();
                    arrayList.add(hVar.f1917b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static h d() {
        h hVar;
        synchronized (f1914k) {
            try {
                hVar = (h) f1915l.getOrDefault("[DEFAULT]", null);
                if (hVar != null) {
                    ((f2.a) hVar.f1922h.get()).a();
                } else {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + z0.o.b() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    public static h e(String str) {
        h hVar;
        ArrayList c;
        String str2;
        synchronized (f1914k) {
            try {
                hVar = (h) f1915l.getOrDefault(str.trim(), null);
                if (hVar != null) {
                    ((f2.a) hVar.f1922h.get()).a();
                } else {
                    if (c().isEmpty()) {
                        str2 = "";
                    } else {
                        str2 = "Available app names: " + TextUtils.join(", ", c);
                    }
                    throw new IllegalStateException(String.format("FirebaseApp with name %s doesn't exist. %s", str, str2));
                }
            } finally {
            }
        }
        return hVar;
    }

    public static h h(Context context) {
        synchronized (f1914k) {
            try {
                if (f1915l.containsKey("[DEFAULT]")) {
                    return d();
                }
                l a6 = l.a(context);
                if (a6 == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return i(context, a6, "[DEFAULT]");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [n0.b, java.lang.Object] */
    public static h i(Context context, l lVar, String str) {
        h hVar;
        AtomicReference atomicReference = f.f1911a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = f.f1911a;
            if (atomicReference2.get() == null) {
                ?? obj = new Object();
                while (true) {
                    if (atomicReference2.compareAndSet(null, obj)) {
                        n0.c.b(application);
                        n0.c.f2044e.a(obj);
                        break;
                    } else if (atomicReference2.get() != null) {
                        break;
                    }
                }
            }
        }
        String trim = str.trim();
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f1914k) {
            g.b bVar = f1915l;
            t0.a.l("FirebaseApp name " + trim + " already exists!", !bVar.containsKey(trim));
            t0.a.j(context, "Application context cannot be null.");
            hVar = new h(context, lVar, trim);
            bVar.put(trim, hVar);
        }
        hVar.g();
        return hVar;
    }

    public final void a() {
        t0.a.l("FirebaseApp was deleted", !this.f1920f.get());
    }

    public final void b() {
        if (this.f1920f.compareAndSet(false, true)) {
            synchronized (f1914k) {
                f1915l.remove(this.f1917b);
            }
            k();
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        hVar.a();
        return this.f1917b.equals(hVar.f1917b);
    }

    public final String f() {
        String encodeToString;
        StringBuilder sb = new StringBuilder();
        a();
        byte[] bytes = this.f1917b.getBytes(Charset.defaultCharset());
        String str = null;
        if (bytes == null) {
            encodeToString = null;
        } else {
            encodeToString = Base64.encodeToString(bytes, 11);
        }
        sb.append(encodeToString);
        sb.append("+");
        a();
        byte[] bytes2 = this.c.f1936b.getBytes(Charset.defaultCharset());
        if (bytes2 != null) {
            str = Base64.encodeToString(bytes2, 11);
        }
        sb.append(str);
        return sb.toString();
    }

    public final void g() {
        boolean z5;
        HashMap hashMap;
        Context context = this.f1916a;
        if (Build.VERSION.SDK_INT >= 24) {
            z5 = m.i.a(context);
        } else {
            z5 = true;
        }
        if (!z5) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(this.f1917b);
            Log.i("FirebaseApp", sb.toString());
            Context context2 = this.f1916a;
            AtomicReference atomicReference = g.f1912b;
            if (atomicReference.get() == null) {
                g gVar = new g(context2);
                while (!atomicReference.compareAndSet(null, gVar)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context2.registerReceiver(gVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        a();
        sb2.append(this.f1917b);
        Log.i("FirebaseApp", sb2.toString());
        p1.i iVar = this.f1918d;
        a();
        boolean equals = "[DEFAULT]".equals(this.f1917b);
        AtomicReference atomicReference2 = iVar.f2400f;
        Boolean valueOf = Boolean.valueOf(equals);
        while (true) {
            if (atomicReference2.compareAndSet(null, valueOf)) {
                synchronized (iVar) {
                    hashMap = new HashMap(iVar.f2396a);
                }
                iVar.h(hashMap, equals);
                break;
            } else if (atomicReference2.get() != null) {
                break;
            }
        }
        ((f2.a) this.f1922h.get()).a();
    }

    public final int hashCode() {
        return this.f1917b.hashCode();
    }

    public final void j(boolean z5) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator it = this.f1923i.iterator();
        while (it.hasNext()) {
            h hVar = ((e) it.next()).f1910a;
            if (!z5) {
                ((f2.a) hVar.f1922h.get()).a();
            } else {
                hVar.getClass();
            }
        }
    }

    public final void k() {
        Iterator it = this.f1924j.iterator();
        while (it.hasNext()) {
            n0 n0Var = (n0) it.next();
            synchronized (n0Var) {
                Iterator it2 = new ArrayList(n0Var.f3069a.entrySet()).iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    ((FirebaseFirestore) entry.getValue()).i();
                    z3.d.x("terminate() should have removed its entry from `instances` for key: %s", !n0Var.f3069a.containsKey(entry.getKey()), entry.getKey());
                }
            }
        }
    }

    public final void l(Boolean bool) {
        boolean equals;
        a();
        h2.a aVar = (h2.a) this.f1921g.get();
        synchronized (aVar) {
            try {
                if (bool == null) {
                    aVar.f1419b.edit().remove("firebase_data_collection_default_enabled").apply();
                    equals = aVar.a();
                } else {
                    equals = Boolean.TRUE.equals(bool);
                    aVar.f1419b.edit().putBoolean("firebase_data_collection_default_enabled", equals).apply();
                }
                aVar.b(equals);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        f.e eVar = new f.e(this);
        eVar.l(this.f1917b, "name");
        eVar.l(this.c, "options");
        return eVar.toString();
    }
}
