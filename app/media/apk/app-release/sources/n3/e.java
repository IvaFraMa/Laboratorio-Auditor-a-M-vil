package n3;

import com.google.firebase.firestore.FirebaseFirestore;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import o3.d0;
import p1.r;
import q.w;
import s3.c0;
import s3.h2;
import s3.i2;
import s3.q1;
import x4.x;
/* loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ int c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f2133d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f2134e;

    public /* synthetic */ e(Object obj, int i5, Object obj2) {
        this.c = i5;
        this.f2134e = obj;
        this.f2133d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.e eVar;
        switch (this.c) {
            case 0:
                FlutterFirebasePluginRegistry.lambda$getPluginConstantsForFirebaseApp$0((l1.h) this.f2134e, (f1.i) this.f2133d);
                return;
            case 1:
                o3.g gVar = (o3.g) this.f2134e;
                f1.i iVar = (f1.i) this.f2133d;
                HashMap hashMap = o3.g.f2326h;
                gVar.getClass();
                try {
                    HashMap hashMap2 = o3.g.f2326h;
                    synchronized (hashMap2) {
                        for (Map.Entry entry : hashMap2.entrySet()) {
                            FirebaseFirestore firebaseFirestore = (FirebaseFirestore) entry.getKey();
                            x.a(firebaseFirestore.i());
                            o3.g.g(firebaseFirestore);
                        }
                    }
                    gVar.n();
                    iVar.b(null);
                    return;
                } catch (Exception e6) {
                    iVar.a(e6);
                    return;
                }
            case 2:
                Boolean bool = (Boolean) this.f2134e;
                d0 d0Var = (d0) this.f2133d;
                HashMap hashMap3 = o3.g.f2326h;
                try {
                    if (bool.booleanValue()) {
                        z3.d.f4620a = 1;
                    } else {
                        z3.d.f4620a = 2;
                    }
                    ((g) d0Var).a(null);
                    return;
                } catch (Exception e7) {
                    t0.a.O(d0Var, e7);
                    return;
                }
            case 3:
                j3.g gVar2 = (j3.g) this.f2134e;
                gVar2.c((HashMap) this.f2133d);
                gVar2.a();
                return;
            case 4:
                ((j3.g) this.f2134e).c((Map) this.f2133d);
                return;
            default:
                h2 h2Var = (h2) this.f2134e;
                i2 i2Var = h2Var.f2727f;
                String str = "dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.getTileOverlayTile" + ((String) eVar.c);
                new w((j3.f) i2Var.c.f1222b, str, c0.f2655d, null).h(new ArrayList(Arrays.asList(i2Var.f2758b, (q1) this.f2133d, Long.valueOf(h2Var.f2725d))), new r(h2Var, 12, str));
                return;
        }
    }
}
