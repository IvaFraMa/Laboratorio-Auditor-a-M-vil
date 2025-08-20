package a3;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import x1.u0;
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public h f96a;

    /* renamed from: b  reason: collision with root package name */
    public b3.c f97b;
    public w c;

    /* renamed from: d  reason: collision with root package name */
    public io.flutter.plugin.platform.f f98d;

    /* renamed from: e  reason: collision with root package name */
    public g f99e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f100f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f101g;

    /* renamed from: i  reason: collision with root package name */
    public boolean f103i;

    /* renamed from: j  reason: collision with root package name */
    public Integer f104j;

    /* renamed from: k  reason: collision with root package name */
    public final f f105k = new f(0, this);

    /* renamed from: h  reason: collision with root package name */
    public boolean f102h = false;

    public i(h hVar) {
        this.f96a = hVar;
    }

    public final void a(b3.g gVar) {
        String a6 = ((e) this.f96a).a();
        if (a6 == null || a6.isEmpty()) {
            a6 = (String) ((u0) z2.b.a().f4592a.f1108d).f3541e;
        }
        c3.a aVar = new c3.a(a6, ((e) this.f96a).f());
        String g5 = ((e) this.f96a).g();
        if (g5 == null) {
            e eVar = (e) this.f96a;
            eVar.getClass();
            g5 = d(eVar.getIntent());
            if (g5 == null) {
                g5 = "/";
            }
        }
        gVar.f458b = aVar;
        gVar.c = g5;
        gVar.f459d = (List) ((e) this.f96a).getIntent().getSerializableExtra("dart_entrypoint_args");
    }

    public final void b() {
        if (!((e) this.f96a).j()) {
            e eVar = (e) this.f96a;
            eVar.getClass();
            Log.w("FlutterActivity", "FlutterActivity " + eVar + " connection to the engine " + eVar.f88b.f97b + " evicted by another attaching activity");
            i iVar = eVar.f88b;
            if (iVar != null) {
                iVar.e();
                eVar.f88b.f();
                return;
            }
            return;
        }
        throw new AssertionError("The internal FlutterEngine created by " + this.f96a + " has been attached to by another activity. To persist a FlutterEngine beyond the ownership of this activity, explicitly create a FlutterEngine");
    }

    public final void c() {
        if (this.f96a == null) {
            throw new IllegalStateException("Cannot execute method on a destroyed FlutterActivityAndFragmentDelegate.");
        }
    }

    public final String d(Intent intent) {
        e eVar = (e) this.f96a;
        eVar.getClass();
        try {
            Bundle h5 = eVar.h();
            if (h5 != null && h5.containsKey("flutter_deeplinking_enabled")) {
                if (!h5.getBoolean("flutter_deeplinking_enabled")) {
                    return null;
                }
            }
            Uri data = intent.getData();
            if (data != null) {
                return data.toString();
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final void e() {
        c();
        if (this.f99e != null) {
            this.c.getViewTreeObserver().removeOnPreDrawListener(this.f99e);
            this.f99e = null;
        }
        w wVar = this.c;
        if (wVar != null) {
            wVar.a();
            this.c.f135f.remove(this.f105k);
        }
    }

    public final void f() {
        if (!this.f103i) {
            return;
        }
        c();
        this.f96a.getClass();
        this.f96a.getClass();
        e eVar = (e) this.f96a;
        eVar.getClass();
        if (eVar.isChangingConfigurations()) {
            b3.e eVar2 = this.f97b.f426d;
            if (eVar2.e()) {
                u3.a.b("FlutterEngineConnectionRegistry#detachFromActivityForConfigChanges");
                try {
                    eVar2.f454g = true;
                    for (h3.a aVar : eVar2.f451d.values()) {
                        aVar.e();
                    }
                    io.flutter.plugin.platform.o oVar = eVar2.f450b.f439r;
                    androidx.lifecycle.l0 l0Var = oVar.f1675g;
                    if (l0Var != null) {
                        l0Var.f281b = null;
                    }
                    oVar.e();
                    oVar.f1675g = null;
                    oVar.c = null;
                    oVar.f1673e = null;
                    eVar2.f452e = null;
                    eVar2.f453f = null;
                    Trace.endSection();
                } finally {
                }
            } else {
                Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
            }
        } else {
            this.f97b.f426d.c();
        }
        io.flutter.plugin.platform.f fVar = this.f98d;
        if (fVar != null) {
            fVar.f1651b.f281b = null;
            this.f98d = null;
        }
        this.f96a.getClass();
        b3.c cVar = this.f97b;
        if (cVar != null) {
            i3.c cVar2 = i3.c.c;
            x1.i iVar = cVar.f429g;
            iVar.b(cVar2, iVar.f3433b);
        }
        if (((e) this.f96a).j()) {
            b3.c cVar3 = this.f97b;
            Iterator it = cVar3.f440s.iterator();
            while (it.hasNext()) {
                ((b3.b) it.next()).b();
            }
            b3.e eVar3 = cVar3.f426d;
            eVar3.d();
            HashMap hashMap = eVar3.f449a;
            Iterator it2 = new HashSet(hashMap.keySet()).iterator();
            while (it2.hasNext()) {
                Class cls = (Class) it2.next();
                g3.a aVar2 = (g3.a) hashMap.get(cls);
                if (aVar2 != null) {
                    u3.a.b("FlutterEngineConnectionRegistry#remove ".concat(cls.getSimpleName()));
                    try {
                        if (aVar2 instanceof h3.a) {
                            if (eVar3.e()) {
                                ((h3.a) aVar2).c();
                            }
                            eVar3.f451d.remove(cls);
                        }
                        aVar2.b(eVar3.c);
                        hashMap.remove(cls);
                        Trace.endSection();
                    } finally {
                    }
                }
            }
            hashMap.clear();
            while (true) {
                io.flutter.plugin.platform.o oVar2 = cVar3.f439r;
                SparseArray sparseArray = oVar2.f1679k;
                if (sparseArray.size() <= 0) {
                    break;
                }
                oVar2.f1689v.x(sparseArray.keyAt(0));
            }
            cVar3.c.f490a.setPlatformMessageHandler(null);
            FlutterJNI flutterJNI = cVar3.f424a;
            flutterJNI.removeEngineLifecycleListener(cVar3.f441t);
            flutterJNI.setDeferredComponentManager(null);
            flutterJNI.detachFromNativeAndReleaseResources();
            z2.b.a().getClass();
            if (((e) this.f96a).d() != null) {
                if (b3.i.c == null) {
                    b3.i.c = new b3.i(1);
                }
                b3.i iVar2 = b3.i.c;
                iVar2.f464a.remove(((e) this.f96a).d());
            }
            this.f97b = null;
        }
        this.f103i = false;
    }
}
