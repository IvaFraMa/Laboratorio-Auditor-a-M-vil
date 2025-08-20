package b3;

import android.content.Context;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.platform.o;
import java.util.ArrayList;
import java.util.List;
import x1.u0;
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f462a = new ArrayList();

    public h(a3.e eVar, String[] strArr) {
        e3.d dVar = z2.b.a().f4592a;
        if (!dVar.f1107b) {
            dVar.c(eVar.getApplicationContext());
            dVar.a(eVar.getApplicationContext(), strArr);
        }
    }

    public final c a(g gVar) {
        c cVar;
        Context context = gVar.f457a;
        c3.a aVar = gVar.f458b;
        String str = gVar.c;
        List<String> list = gVar.f459d;
        o oVar = new o();
        boolean z5 = gVar.f460e;
        boolean z6 = gVar.f461f;
        if (aVar == null) {
            e3.d dVar = z2.b.a().f4592a;
            if (dVar.f1107b) {
                aVar = new c3.a((String) ((u0) dVar.f1108d).f3541e, "main");
            } else {
                throw new AssertionError("DartEntrypoints can only be created once a FlutterEngine is created.");
            }
        }
        c3.a aVar2 = aVar;
        ArrayList arrayList = this.f462a;
        if (arrayList.size() == 0) {
            cVar = new c(context, null, oVar, z5, z6, this);
            if (str != null) {
                cVar.f431i.f1467a.d("setInitialRoute", str, null);
            }
            cVar.c.a(aVar2, list);
        } else {
            FlutterJNI flutterJNI = ((c) arrayList.get(0)).f424a;
            if (flutterJNI.isAttached()) {
                cVar = new c(context, flutterJNI.spawn(aVar2.c, aVar2.f489b, str, list), oVar, z5, z6, null);
            } else {
                throw new IllegalStateException("Spawn can only be called on a fully constructed FlutterEngine");
            }
        }
        arrayList.add(cVar);
        cVar.f440s.add(new f(this, cVar));
        return cVar;
    }
}
