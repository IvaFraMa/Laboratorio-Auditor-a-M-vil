package b3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import androidx.lifecycle.l0;
import i3.m;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.platform.o;
import j3.r;
import j3.s;
import java.util.HashMap;
import java.util.HashSet;
import o.a0;
import q.w;
import x1.u0;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final FlutterJNI f424a;

    /* renamed from: b  reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.l f425b;
    public final c3.b c;

    /* renamed from: d  reason: collision with root package name */
    public final e f426d;

    /* renamed from: e  reason: collision with root package name */
    public final k3.a f427e;

    /* renamed from: f  reason: collision with root package name */
    public final w f428f;

    /* renamed from: g  reason: collision with root package name */
    public final x1.i f429g;

    /* renamed from: h  reason: collision with root package name */
    public final l0 f430h;

    /* renamed from: i  reason: collision with root package name */
    public final i3.b f431i;

    /* renamed from: j  reason: collision with root package name */
    public final i3.b f432j;

    /* renamed from: k  reason: collision with root package name */
    public final i3.k f433k;

    /* renamed from: l  reason: collision with root package name */
    public final l0 f434l;

    /* renamed from: m  reason: collision with root package name */
    public final l0 f435m;

    /* renamed from: n  reason: collision with root package name */
    public final m f436n;

    /* renamed from: o  reason: collision with root package name */
    public final l0 f437o;
    public final o.k p;

    /* renamed from: q  reason: collision with root package name */
    public final l0 f438q;

    /* renamed from: r  reason: collision with root package name */
    public final o f439r;

    /* renamed from: s  reason: collision with root package name */
    public final HashSet f440s = new HashSet();

    /* renamed from: t  reason: collision with root package name */
    public final a f441t = new a(this);

    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, q.w] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, q.w] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object, q.w] */
    public c(Context context, FlutterJNI flutterJNI, o oVar, boolean z5, boolean z6, h hVar) {
        AssetManager assets;
        FlutterJNI flutterJNI2;
        try {
            assets = context.createPackageContext(context.getPackageName(), 0).getAssets();
        } catch (PackageManager.NameNotFoundException unused) {
            assets = context.getAssets();
        }
        z2.b a6 = z2.b.a();
        if (flutterJNI == null) {
            a6.f4593b.getClass();
            flutterJNI2 = new FlutterJNI();
        } else {
            flutterJNI2 = flutterJNI;
        }
        this.f424a = flutterJNI2;
        c3.b bVar = new c3.b(flutterJNI2, assets);
        this.c = bVar;
        flutterJNI2.setPlatformMessageHandler(bVar.c);
        z2.b.a().getClass();
        ?? obj = new Object();
        l0.j jVar = new l0.j(17, obj);
        obj.f2503d = jVar;
        w wVar = new w(bVar, "flutter/accessibility", r.f1845a, null);
        obj.f2501a = wVar;
        wVar.i(jVar);
        obj.f2502b = flutterJNI2;
        this.f428f = obj;
        ?? obj2 = new Object();
        a0 a0Var = new a0(12, obj2);
        obj2.f2503d = a0Var;
        s sVar = s.f1847b;
        w wVar2 = new w(bVar, "flutter/deferredcomponent", sVar, null);
        obj2.f2501a = wVar2;
        wVar2.j(a0Var);
        z2.b.a().getClass();
        obj2.f2502b = null;
        obj2.c = new HashMap();
        this.f429g = new x1.i(bVar);
        l0 l0Var = new l0(bVar, 12);
        this.f430h = new l0(bVar, 13);
        this.f431i = new i3.b(bVar, 1);
        this.f432j = new i3.b(bVar, 0);
        this.f434l = new l0(bVar, 14);
        PackageManager packageManager = context.getPackageManager();
        ?? obj3 = new Object();
        l0.j jVar2 = new l0.j(20, obj3);
        obj3.f2503d = jVar2;
        obj3.f2502b = packageManager;
        w wVar3 = new w(bVar, "flutter/processtext", sVar, null);
        obj3.f2501a = wVar3;
        wVar3.j(jVar2);
        this.f433k = new i3.k(bVar, z6);
        this.f435m = new l0(bVar, 16);
        this.f436n = new m(bVar);
        this.f437o = new l0(bVar, 19);
        this.p = new o.k(bVar);
        this.f438q = new l0(bVar, 20);
        k3.a aVar = new k3.a(context, l0Var);
        this.f427e = aVar;
        e3.d dVar = a6.f4592a;
        if (!flutterJNI2.isAttached()) {
            dVar.c(context.getApplicationContext());
            dVar.a(context, null);
        }
        flutterJNI2.addEngineLifecycleListener(this.f441t);
        flutterJNI2.setPlatformViewsController(oVar);
        flutterJNI2.setLocalizationPlugin(aVar);
        a6.getClass();
        flutterJNI2.setDeferredComponentManager(null);
        if (!flutterJNI2.isAttached()) {
            flutterJNI2.attachToNative();
            if (!flutterJNI2.isAttached()) {
                throw new RuntimeException("FlutterEngine failed to attach to its native Object reference.");
            }
        }
        this.f425b = new io.flutter.embedding.engine.renderer.l(flutterJNI2);
        this.f439r = oVar;
        e eVar = new e(context.getApplicationContext(), this, dVar, hVar);
        this.f426d = eVar;
        aVar.b(context.getResources().getConfiguration());
        if (z5 && ((u0) dVar.f1108d).f3538a) {
            h4.i.t(this);
        }
        t0.a.e(context, this);
        eVar.a(new m3.a(obj3));
    }
}
