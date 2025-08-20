package w;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import com.example.proyectomovilesii.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d  reason: collision with root package name */
    public static volatile a f3337d;

    /* renamed from: e  reason: collision with root package name */
    public static final Object f3338e = new Object();
    public final Context c;

    /* renamed from: b  reason: collision with root package name */
    public final HashSet f3340b = new HashSet();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f3339a = new HashMap();

    public a(Context context) {
        this.c = context.getApplicationContext();
    }

    public static a c(Context context) {
        if (f3337d == null) {
            synchronized (f3338e) {
                try {
                    if (f3337d == null) {
                        f3337d = new a(context);
                    }
                } finally {
                }
            }
        }
        return f3337d;
    }

    public final void a(Bundle bundle) {
        HashSet hashSet;
        String string = this.c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    hashSet = this.f3340b;
                    if (!hasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (b.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e6) {
                throw new RuntimeException(e6);
            }
        }
    }

    public final void b(Class cls, HashSet hashSet) {
        boolean booleanValue;
        if (Build.VERSION.SDK_INT >= 29) {
            booleanValue = x.a.c();
        } else {
            try {
                if (t0.a.f2911d == null) {
                    t0.a.c = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                    t0.a.f2911d = Trace.class.getMethod("isTagEnabled", Long.TYPE);
                }
                booleanValue = ((Boolean) t0.a.f2911d.invoke(null, Long.valueOf(t0.a.c))).booleanValue();
            } catch (Exception e6) {
                t0.a.C("isTagEnabled", e6);
            }
        }
        if (booleanValue) {
            try {
                Trace.beginSection(t0.a.U(cls.getSimpleName()));
            } finally {
                Trace.endSection();
            }
        }
        if (!hashSet.contains(cls)) {
            HashMap hashMap = this.f3339a;
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                b bVar = (b) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                List<Class> a6 = bVar.a();
                if (!a6.isEmpty()) {
                    for (Class cls2 : a6) {
                        if (!hashMap.containsKey(cls2)) {
                            b(cls2, hashSet);
                        }
                    }
                }
                Object b6 = bVar.b(this.c);
                hashSet.remove(cls);
                hashMap.put(cls, b6);
            } else {
                hashMap.get(cls);
            }
            return;
        }
        throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
    }
}
