package b3;

import android.content.Context;
import android.os.Trace;
import android.util.Log;
import androidx.lifecycle.l0;
import androidx.lifecycle.t;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import io.flutter.plugin.platform.o;
import java.util.HashMap;
import java.util.HashSet;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: b  reason: collision with root package name */
    public final c f450b;
    public final l1.k c;

    /* renamed from: e  reason: collision with root package name */
    public a3.i f452e;

    /* renamed from: f  reason: collision with root package name */
    public d f453f;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f449a = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f451d = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    public boolean f454g = false;

    public e(Context context, c cVar, e3.d dVar, h hVar) {
        new HashMap();
        new HashMap();
        new HashMap();
        this.f450b = cVar;
        this.c = new l1.k(context, cVar, cVar.c, cVar.f425b, cVar.f439r.f1670a, new l0.j(dVar), hVar);
    }

    public final void a(g3.a aVar) {
        u3.a.b("FlutterEngineConnectionRegistry#add ".concat(aVar.getClass().getSimpleName()));
        try {
            Class<?> cls = aVar.getClass();
            HashMap hashMap = this.f449a;
            if (hashMap.containsKey(cls)) {
                Log.w("FlutterEngineCxnRegstry", "Attempted to register plugin (" + aVar + ") but it was already registered with this FlutterEngine (" + this.f450b + ").");
                Trace.endSection();
                return;
            }
            aVar.toString();
            hashMap.put(aVar.getClass(), aVar);
            aVar.a(this.c);
            if (aVar instanceof h3.a) {
                h3.a aVar2 = (h3.a) aVar;
                this.f451d.put(aVar.getClass(), aVar2);
                if (e()) {
                    aVar2.d(this.f453f);
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, b3.d] */
    public final void b(a3.e eVar, t tVar) {
        boolean z5;
        ?? obj = new Object();
        obj.c = new HashSet();
        obj.f444d = new HashSet();
        obj.f445e = new HashSet();
        obj.f446f = new HashSet();
        new HashSet();
        obj.f448h = new HashSet();
        obj.f442a = eVar;
        obj.f443b = new HiddenLifecycleReference(tVar);
        this.f453f = obj;
        if (eVar.getIntent() != null) {
            z5 = eVar.getIntent().getBooleanExtra("enable-software-rendering", false);
        } else {
            z5 = false;
        }
        c cVar = this.f450b;
        o oVar = cVar.f439r;
        oVar.f1688u = z5;
        if (oVar.c == null) {
            oVar.c = eVar;
            oVar.f1673e = cVar.f425b;
            l0 l0Var = new l0(cVar.c, 15);
            oVar.f1675g = l0Var;
            l0Var.f281b = oVar.f1689v;
            for (h3.a aVar : this.f451d.values()) {
                if (this.f454g) {
                    aVar.f(this.f453f);
                } else {
                    aVar.d(this.f453f);
                }
            }
            this.f454g = false;
            return;
        }
        throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
    }

    public final void c() {
        if (e()) {
            u3.a.b("FlutterEngineConnectionRegistry#detachFromActivity");
            try {
                for (h3.a aVar : this.f451d.values()) {
                    aVar.c();
                }
                o oVar = this.f450b.f439r;
                l0 l0Var = oVar.f1675g;
                if (l0Var != null) {
                    l0Var.f281b = null;
                }
                oVar.e();
                oVar.f1675g = null;
                oVar.c = null;
                oVar.f1673e = null;
                this.f452e = null;
                this.f453f = null;
                Trace.endSection();
                return;
            } catch (Throwable th) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
    }

    public final void d() {
        if (e()) {
            c();
        }
    }

    public final boolean e() {
        return this.f452e != null;
    }
}
