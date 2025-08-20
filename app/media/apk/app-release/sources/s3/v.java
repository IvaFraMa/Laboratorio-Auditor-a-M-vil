package s3;

import android.content.res.AssetManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
/* loaded from: classes.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f2868a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f2869b = new HashMap();
    public final HashMap c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public final f.e f2870d;

    /* renamed from: e  reason: collision with root package name */
    public r2.a f2871e;

    /* renamed from: f  reason: collision with root package name */
    public final f f2872f;

    /* renamed from: g  reason: collision with root package name */
    public final AssetManager f2873g;

    /* renamed from: h  reason: collision with root package name */
    public final float f2874h;

    /* renamed from: i  reason: collision with root package name */
    public final v0.j f2875i;

    public v(f.e eVar, f fVar, AssetManager assetManager, float f6, v0.j jVar) {
        this.f2870d = eVar;
        this.f2872f = fVar;
        this.f2873g = assetManager;
        this.f2874h = f6;
        this.f2875i = jVar;
    }

    public final void a(n1 n1Var) {
        String str = n1Var.f2812l;
        String str2 = n1Var.f2813m;
        s sVar = new s(str, str2);
        z3.d.D(n1Var, sVar, this.f2873g, this.f2874h, this.f2875i);
        this.f2868a.put(str, sVar);
        if (str2 == null) {
            b1.n a6 = this.f2871e.a(sVar.f2843a);
            this.f2869b.put(str, new t(a6, sVar.f2845d));
            this.c.put(a6.a(), str);
            return;
        }
        o2.d dVar = (o2.d) this.f2872f.f2687b.get(str2);
        if (dVar != null) {
            p2.e eVar = dVar.f2297d;
            ((ReadWriteLock) eVar.f2465a).writeLock().lock();
            try {
                eVar.f2431b.e(sVar);
                eVar.h();
                dVar.a();
            } catch (Throwable th) {
                eVar.h();
                throw th;
            }
        }
    }

    public final boolean b(String str) {
        v0.j jVar = new v0.j(28, 0);
        StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerTap");
        f.e eVar = this.f2870d;
        sb.append((String) eVar.c);
        String sb2 = sb.toString();
        new q.w((j3.f) eVar.f1222b, sb2, c0.f2655d, null).h(new ArrayList(Collections.singletonList(str)), new z(jVar, sb2, 7));
        t tVar = (t) this.f2869b.get(str);
        if (tVar == null) {
            return false;
        }
        return tVar.c;
    }

    public final void c(String str) {
        r2.a aVar;
        b1.n nVar;
        s sVar = (s) this.f2868a.remove(str);
        if (sVar == null) {
            return;
        }
        t tVar = (t) this.f2869b.remove(str);
        String str2 = sVar.f2844b;
        if (str2 != null) {
            o2.d dVar = (o2.d) this.f2872f.f2687b.get(str2);
            if (dVar != null) {
                p2.e eVar = dVar.f2297d;
                ((ReadWriteLock) eVar.f2465a).writeLock().lock();
                try {
                    eVar.f2431b.b(sVar);
                    eVar.h();
                    dVar.a();
                } catch (Throwable th) {
                    eVar.h();
                    throw th;
                }
            }
        } else if (tVar != null && (aVar = this.f2871e) != null && (nVar = (b1.n) tVar.f2858a.get()) != null && aVar.f2625a.remove(nVar)) {
            g.k kVar = aVar.f2626b;
            ((Map) kVar.c).remove(nVar);
            kVar.n(nVar);
        }
        if (tVar != null) {
            this.c.remove(tVar.f2859b);
        }
    }
}
