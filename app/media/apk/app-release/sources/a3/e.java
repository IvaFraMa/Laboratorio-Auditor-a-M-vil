package a3;

import a3.e;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import h4.i;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
/* loaded from: classes.dex */
public abstract class e extends Activity implements h, androidx.lifecycle.r {

    /* renamed from: e  reason: collision with root package name */
    public static final int f86e = View.generateViewId();

    /* renamed from: a  reason: collision with root package name */
    public boolean f87a = false;

    /* renamed from: b  reason: collision with root package name */
    public i f88b;
    public final androidx.lifecycle.t c;

    /* renamed from: d  reason: collision with root package name */
    public final OnBackInvokedCallback f89d;

    public e() {
        OnBackInvokedCallback onBackInvokedCallback;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 33) {
            onBackInvokedCallback = null;
        } else if (i5 >= 34) {
            onBackInvokedCallback = new d(this);
        } else {
            onBackInvokedCallback = new OnBackInvokedCallback() { // from class: b.c
                public final void onBackInvoked() {
                    switch (r1) {
                        case 0:
                            p4.a aVar = (p4.a) this;
                            i.g(aVar, "$onBackInvoked");
                            aVar.a();
                            return;
                        default:
                            ((e) this).onBackPressed();
                            return;
                    }
                }
            };
        }
        this.f89d = onBackInvokedCallback;
        this.c = new androidx.lifecycle.t(this);
    }

    public final String a() {
        String dataString;
        if ((getApplicationInfo().flags & 2) != 0 && "android.intent.action.RUN".equals(getIntent().getAction()) && (dataString = getIntent().getDataString()) != null) {
            return dataString;
        }
        return null;
    }

    public final int c() {
        if (getIntent().hasExtra("background_mode")) {
            return a2.l.E(getIntent().getStringExtra("background_mode"));
        }
        return 1;
    }

    public final String d() {
        return getIntent().getStringExtra("cached_engine_id");
    }

    @Override // androidx.lifecycle.r
    public final androidx.lifecycle.t e() {
        return this.c;
    }

    public final String f() {
        if (getIntent().hasExtra("dart_entrypoint")) {
            return getIntent().getStringExtra("dart_entrypoint");
        }
        try {
            Bundle h5 = h();
            String string = h5 != null ? h5.getString("io.flutter.Entrypoint") : null;
            return string != null ? string : "main";
        } catch (PackageManager.NameNotFoundException unused) {
            return "main";
        }
    }

    public final String g() {
        if (getIntent().hasExtra("route")) {
            return getIntent().getStringExtra("route");
        }
        try {
            Bundle h5 = h();
            if (h5 != null) {
                return h5.getString("io.flutter.InitialRoute");
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final Bundle h() {
        return getPackageManager().getActivityInfo(getComponentName(), 128).metaData;
    }

    public final void i(boolean z5) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedDispatcher onBackInvokedDispatcher2;
        OnBackInvokedCallback onBackInvokedCallback = this.f89d;
        if (z5 && !this.f87a) {
            if (Build.VERSION.SDK_INT >= 33) {
                onBackInvokedDispatcher2 = getOnBackInvokedDispatcher();
                onBackInvokedDispatcher2.registerOnBackInvokedCallback(0, onBackInvokedCallback);
                this.f87a = true;
            }
        } else if (!z5 && this.f87a && Build.VERSION.SDK_INT >= 33) {
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.unregisterOnBackInvokedCallback(onBackInvokedCallback);
            this.f87a = false;
        }
    }

    public final boolean j() {
        boolean booleanExtra = getIntent().getBooleanExtra("destroy_engine_with_activity", false);
        if (d() == null && !this.f88b.f100f) {
            return getIntent().getBooleanExtra("destroy_engine_with_activity", true);
        }
        return booleanExtra;
    }

    public final boolean k() {
        return getIntent().hasExtra("enable_state_restoration") ? getIntent().getBooleanExtra("enable_state_restoration", false) : d() == null;
    }

    public final boolean l(String str) {
        i iVar = this.f88b;
        if (iVar == null) {
            Log.w("FlutterActivity", "FlutterActivity " + hashCode() + " " + str + " called after release.");
            return false;
        } else if (!iVar.f103i) {
            Log.w("FlutterActivity", "FlutterActivity " + hashCode() + " " + str + " called after detach.");
            return false;
        } else {
            return true;
        }
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i5, int i6, Intent intent) {
        if (l("onActivityResult")) {
            i iVar = this.f88b;
            iVar.c();
            if (iVar.f97b != null) {
                Objects.toString(intent);
                b3.e eVar = iVar.f97b.f426d;
                if (eVar.e()) {
                    u3.a.b("FlutterEngineConnectionRegistry#onActivityResult");
                    try {
                        eVar.f453f.a(i5, i6, intent);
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
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onActivityResult, but no Activity was attached.");
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "onActivityResult() invoked before FlutterFragment was attached to an Activity.");
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        if (l("onBackPressed")) {
            i iVar = this.f88b;
            iVar.c();
            b3.c cVar = iVar.f97b;
            if (cVar != null) {
                cVar.f431i.f1467a.d("popRoute", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked onBackPressed() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(40:116|117|(1:119)|120|121|(1:123)|124|(1:126)(1:246)|127|(3:129|(1:131)(2:133|(1:135))|132)|136|(6:138|139|140|(4:143|(3:149|150|151)(3:145|146|147)|148|141)|152|153)(1:245)|154|(1:156)|157|(1:159)(1:236)|(1:161)(1:235)|162|(3:164|(1:166)(1:229)|167)(3:230|(1:232)(1:234)|233)|168|169|(6:171|(1:173)|174|(2:176|(3:178|(1:180)|181)(2:182|183))|184|185)|186|(1:188)|189|(1:191)|192|193|194|195|(1:197)|198|(2:(1:225)(1:202)|203)(1:226)|204|(2:205|(1:207)(1:208))|209|(2:210|(1:212)(1:213))|(2:214|(1:216)(1:217))|218|(6:220|(1:222)|174|(0)|184|185)(2:223|224)) */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0469, code lost:
        android.util.Log.e("FlutterView", "TextServicesManager not supported by device, spell check disabled.");
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01e2  */
    /* JADX WARN: Type inference failed for: r0v9, types: [androidx.lifecycle.l0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v23, types: [androidx.lifecycle.l0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v26, types: [androidx.lifecycle.l0, java.lang.Object] */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r15) {
        /*
            Method dump skipped, instructions count: 1587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a3.e.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        super.onDestroy();
        if (l("onDestroy")) {
            this.f88b.e();
            this.f88b.f();
        }
        if (Build.VERSION.SDK_INT >= 33) {
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.f89d);
            this.f87a = false;
        }
        i iVar = this.f88b;
        if (iVar != null) {
            iVar.f96a = null;
            iVar.f97b = null;
            iVar.c = null;
            iVar.f98d = null;
            this.f88b = null;
        }
        this.c.e(androidx.lifecycle.k.ON_DESTROY);
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (l("onNewIntent")) {
            i iVar = this.f88b;
            iVar.c();
            b3.c cVar = iVar.f97b;
            if (cVar != null) {
                b3.e eVar = cVar.f426d;
                if (eVar.e()) {
                    u3.a.b("FlutterEngineConnectionRegistry#onNewIntent");
                    try {
                        Iterator it = ((Set) eVar.f453f.f445e).iterator();
                        if (!it.hasNext()) {
                            Trace.endSection();
                        } else {
                            a2.l.u(it.next());
                            throw null;
                        }
                    } catch (Throwable th) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } else {
                    Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onNewIntent, but no Activity was attached.");
                }
                String d6 = iVar.d(intent);
                if (d6 != null && !d6.isEmpty()) {
                    i3.b bVar = iVar.f97b.f431i;
                    bVar.getClass();
                    HashMap hashMap = new HashMap();
                    hashMap.put("location", d6);
                    bVar.f1467a.d("pushRouteInformation", hashMap, null);
                    return;
                }
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "onNewIntent() invoked before FlutterFragment was attached to an Activity.");
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        if (l("onPause")) {
            i iVar = this.f88b;
            iVar.c();
            iVar.f96a.getClass();
            b3.c cVar = iVar.f97b;
            if (cVar != null) {
                i3.c cVar2 = i3.c.f1470e;
                x1.i iVar2 = cVar.f429g;
                iVar2.b(cVar2, iVar2.f3433b);
            }
        }
        this.c.e(androidx.lifecycle.k.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        if (l("onPostResume")) {
            i iVar = this.f88b;
            iVar.c();
            if (iVar.f97b != null) {
                io.flutter.plugin.platform.f fVar = iVar.f98d;
                if (fVar != null) {
                    fVar.b();
                }
                iVar.f97b.f439r.l();
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "onPostResume() invoked before FlutterFragment was attached to an Activity.");
        }
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i5, String[] strArr, int[] iArr) {
        if (l("onRequestPermissionsResult")) {
            i iVar = this.f88b;
            iVar.c();
            if (iVar.f97b != null) {
                Arrays.toString(strArr);
                Arrays.toString(iArr);
                b3.e eVar = iVar.f97b.f426d;
                if (eVar.e()) {
                    u3.a.b("FlutterEngineConnectionRegistry#onRequestPermissionsResult");
                    try {
                        Iterator it = ((Set) eVar.f453f.c).iterator();
                        if (!it.hasNext()) {
                            Trace.endSection();
                            return;
                        } else {
                            a2.l.u(it.next());
                            throw null;
                        }
                    } catch (Throwable th) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRequestPermissionsResult, but no Activity was attached.");
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "onRequestPermissionResult() invoked before FlutterFragment was attached to an Activity.");
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.c.e(androidx.lifecycle.k.ON_RESUME);
        if (l("onResume")) {
            i iVar = this.f88b;
            iVar.c();
            iVar.f96a.getClass();
            b3.c cVar = iVar.f97b;
            if (cVar != null) {
                i3.c cVar2 = i3.c.f1469d;
                x1.i iVar2 = cVar.f429g;
                iVar2.b(cVar2, iVar2.f3433b);
            }
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (l("onSaveInstanceState")) {
            i iVar = this.f88b;
            iVar.c();
            if (((e) iVar.f96a).k()) {
                bundle.putByteArray("framework", iVar.f97b.f433k.f1506b);
            }
            iVar.f96a.getClass();
            Bundle bundle2 = new Bundle();
            b3.e eVar = iVar.f97b.f426d;
            if (eVar.e()) {
                u3.a.b("FlutterEngineConnectionRegistry#onSaveInstanceState");
                try {
                    eVar.f453f.b(bundle2);
                    Trace.endSection();
                } catch (Throwable th) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } else {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onSaveInstanceState, but no Activity was attached.");
            }
            bundle.putBundle("plugins", bundle2);
            if (((e) iVar.f96a).d() != null && !((e) iVar.f96a).j()) {
                bundle.putBoolean("enableOnBackInvokedCallbackState", ((e) iVar.f96a).f87a);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a0  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStart() {
        /*
            r6 = this;
            super.onStart()
            androidx.lifecycle.t r0 = r6.c
            androidx.lifecycle.k r1 = androidx.lifecycle.k.ON_START
            r0.e(r1)
            java.lang.String r0 = "onStart"
            boolean r0 = r6.l(r0)
            if (r0 == 0) goto Ld2
            a3.i r0 = r6.f88b
            r0.c()
            a3.h r1 = r0.f96a
            a3.e r1 = (a3.e) r1
            java.lang.String r1 = r1.d()
            if (r1 == 0) goto L23
            goto Lc5
        L23:
            b3.c r1 = r0.f97b
            c3.b r1 = r1.c
            boolean r1 = r1.f493e
            if (r1 == 0) goto L2d
            goto Lc5
        L2d:
            a3.h r1 = r0.f96a
            a3.e r1 = (a3.e) r1
            java.lang.String r1 = r1.g()
            if (r1 != 0) goto L4a
            a3.h r1 = r0.f96a
            a3.e r1 = (a3.e) r1
            r1.getClass()
            android.content.Intent r1 = r1.getIntent()
            java.lang.String r1 = r0.d(r1)
            if (r1 != 0) goto L4a
            java.lang.String r1 = "/"
        L4a:
            a3.h r2 = r0.f96a
            a3.e r2 = (a3.e) r2
            r2.getClass()
            r3 = 0
            android.os.Bundle r2 = r2.h()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5f
            if (r2 == 0) goto L5f
            java.lang.String r4 = "io.flutter.EntrypointUri"
            java.lang.String r2 = r2.getString(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5f
            goto L60
        L5f:
            r2 = r3
        L60:
            a3.h r4 = r0.f96a
            a3.e r4 = (a3.e) r4
            r4.f()
            b3.c r4 = r0.f97b
            i3.b r4 = r4.f431i
            q.w r4 = r4.f1467a
            java.lang.String r5 = "setInitialRoute"
            r4.d(r5, r1, r3)
            a3.h r1 = r0.f96a
            a3.e r1 = (a3.e) r1
            java.lang.String r1 = r1.a()
            if (r1 == 0) goto L82
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L90
        L82:
            z2.b r1 = z2.b.a()
            e3.d r1 = r1.f4592a
            java.lang.Object r1 = r1.f1108d
            x1.u0 r1 = (x1.u0) r1
            java.lang.Object r1 = r1.f3541e
            java.lang.String r1 = (java.lang.String) r1
        L90:
            if (r2 != 0) goto La0
            c3.a r2 = new c3.a
            a3.h r3 = r0.f96a
            a3.e r3 = (a3.e) r3
            java.lang.String r3 = r3.f()
            r2.<init>(r1, r3)
            goto Lae
        La0:
            c3.a r3 = new c3.a
            a3.h r4 = r0.f96a
            a3.e r4 = (a3.e) r4
            java.lang.String r4 = r4.f()
            r3.<init>(r1, r2, r4)
            r2 = r3
        Lae:
            b3.c r1 = r0.f97b
            c3.b r1 = r1.c
            a3.h r3 = r0.f96a
            a3.e r3 = (a3.e) r3
            android.content.Intent r3 = r3.getIntent()
            java.lang.String r4 = "dart_entrypoint_args"
            java.io.Serializable r3 = r3.getSerializableExtra(r4)
            java.util.List r3 = (java.util.List) r3
            r1.a(r2, r3)
        Lc5:
            java.lang.Integer r1 = r0.f104j
            if (r1 == 0) goto Ld2
            a3.w r0 = r0.c
            int r1 = r1.intValue()
            r0.setVisibility(r1)
        Ld2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a3.e.onStart():void");
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (l("onStop")) {
            i iVar = this.f88b;
            iVar.c();
            iVar.f96a.getClass();
            b3.c cVar = iVar.f97b;
            if (cVar != null) {
                i3.c cVar2 = i3.c.f1471f;
                x1.i iVar2 = cVar.f429g;
                iVar2.b(cVar2, iVar2.f3433b);
            }
            iVar.f104j = Integer.valueOf(iVar.c.getVisibility());
            iVar.c.setVisibility(8);
            b3.c cVar3 = iVar.f97b;
            if (cVar3 != null) {
                cVar3.f425b.e(40);
            }
        }
        this.c.e(androidx.lifecycle.k.ON_STOP);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i5) {
        super.onTrimMemory(i5);
        if (l("onTrimMemory")) {
            i iVar = this.f88b;
            iVar.c();
            b3.c cVar = iVar.f97b;
            if (cVar != null) {
                if (iVar.f102h && i5 >= 10) {
                    FlutterJNI flutterJNI = cVar.c.f490a;
                    if (flutterJNI.isAttached()) {
                        flutterJNI.notifyLowMemoryWarning();
                    }
                    o.k kVar = iVar.f97b.p;
                    kVar.getClass();
                    HashMap hashMap = new HashMap(1);
                    hashMap.put("type", "memoryPressure");
                    ((q.w) kVar.f2173b).h(hashMap, null);
                }
                iVar.f97b.f425b.e(i5);
                io.flutter.plugin.platform.o oVar = iVar.f97b.f439r;
                if (i5 < 40) {
                    oVar.getClass();
                    return;
                }
                for (io.flutter.plugin.platform.z zVar : oVar.f1677i.values()) {
                    zVar.f1716h.setSurface(null);
                }
            }
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        if (l("onUserLeaveHint")) {
            i iVar = this.f88b;
            iVar.c();
            b3.c cVar = iVar.f97b;
            if (cVar != null) {
                b3.e eVar = cVar.f426d;
                if (eVar.e()) {
                    u3.a.b("FlutterEngineConnectionRegistry#onUserLeaveHint");
                    try {
                        Iterator it = ((Set) eVar.f453f.f446f).iterator();
                        if (!it.hasNext()) {
                            Trace.endSection();
                            return;
                        } else {
                            a2.l.u(it.next());
                            throw null;
                        }
                    } catch (Throwable th) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onUserLeaveHint, but no Activity was attached.");
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "onUserLeaveHint() invoked before FlutterFragment was attached to an Activity.");
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z5) {
        super.onWindowFocusChanged(z5);
        if (l("onWindowFocusChanged")) {
            i iVar = this.f88b;
            iVar.c();
            iVar.f96a.getClass();
            b3.c cVar = iVar.f97b;
            if (cVar != null) {
                x1.i iVar2 = cVar.f429g;
                if (z5) {
                    iVar2.b((i3.c) iVar2.c, true);
                } else {
                    iVar2.b((i3.c) iVar2.c, false);
                }
            }
        }
    }
}
