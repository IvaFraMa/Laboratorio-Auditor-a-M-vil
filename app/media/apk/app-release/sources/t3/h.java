package t3;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import o3.e0;
/* loaded from: classes.dex */
public final class h implements g3.a, h3.a {

    /* renamed from: a  reason: collision with root package name */
    public g f2946a;

    @Override // g3.a
    public final void a(l1.k kVar) {
        g gVar = new g((Context) kVar.f1929a);
        this.f2946a = gVar;
        e0.l((j3.f) kVar.c, gVar);
    }

    @Override // g3.a
    public final void b(l1.k kVar) {
        if (this.f2946a == null) {
            Log.wtf("UrlLauncherPlugin", "Already detached from the engine.");
            return;
        }
        e0.l((j3.f) kVar.c, null);
        this.f2946a = null;
    }

    @Override // h3.a
    public final void c() {
        g gVar = this.f2946a;
        if (gVar == null) {
            Log.wtf("UrlLauncherPlugin", "urlLauncher was never set.");
        } else {
            gVar.c = null;
        }
    }

    @Override // h3.a
    public final void d(b3.d dVar) {
        g gVar = this.f2946a;
        if (gVar == null) {
            Log.wtf("UrlLauncherPlugin", "urlLauncher was never set.");
        } else {
            gVar.c = (Activity) dVar.f442a;
        }
    }

    @Override // h3.a
    public final void e() {
        c();
    }

    @Override // h3.a
    public final void f(b3.d dVar) {
        d(dVar);
    }
}
