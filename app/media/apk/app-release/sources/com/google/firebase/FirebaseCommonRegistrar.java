package com.google.firebase;

import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import f2.d;
import j2.a;
import j2.b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import l1.h;
import p1.c;
import p1.l;
import p1.u;
/* loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        Class[] clsArr;
        String str;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(u.a(b.class));
        for (Class cls : new Class[0]) {
            if (cls != null) {
                hashSet.add(u.a(cls));
            } else {
                throw new NullPointerException("Null interface");
            }
        }
        l lVar = new l(a.class, 2, 0);
        if (!hashSet.contains(lVar.f2406a)) {
            hashSet2.add(lVar);
            arrayList.add(new c(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new o.c(5), hashSet3));
            u uVar = new u(m1.a.class, Executor.class);
            p1.b bVar = new p1.b(f2.a.class, new Class[]{f2.c.class, d.class});
            bVar.a(new l(Context.class, 1, 0));
            bVar.a(new l(h.class, 1, 0));
            bVar.a(new l(f2.b.class, 2, 0));
            bVar.a(new l(b.class, 1, 1));
            bVar.a(new l(uVar, 1, 0));
            bVar.f2384e = new p1.a(2, uVar);
            arrayList.add(bVar.b());
            arrayList.add(t0.a.q("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
            arrayList.add(t0.a.q("fire-core", "21.0.0"));
            arrayList.add(t0.a.q("device-name", a(Build.PRODUCT)));
            arrayList.add(t0.a.q("device-model", a(Build.DEVICE)));
            arrayList.add(t0.a.q("device-brand", a(Build.BRAND)));
            arrayList.add(t0.a.x("android-target-sdk", new o.c(1)));
            arrayList.add(t0.a.x("android-min-sdk", new o.c(2)));
            arrayList.add(t0.a.x("android-platform", new o.c(3)));
            arrayList.add(t0.a.x("android-installer", new o.c(4)));
            try {
                g4.b.f1352d.getClass();
                str = "1.9.24";
            } catch (NoClassDefFoundError unused) {
                str = null;
            }
            if (str != null) {
                arrayList.add(t0.a.q("kotlin", str));
            }
            return arrayList;
        }
        throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
    }
}
