package q2;

import b1.n;
import java.util.ArrayList;
import java.util.Collections;
import q.w;
import s3.c0;
import s3.s;
import s3.y0;
import s3.z;
import v0.j;
/* loaded from: classes.dex */
public final /* synthetic */ class b implements z0.f, z0.i, z0.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2539a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ i f2540b;

    public /* synthetic */ b(i iVar, int i5) {
        this.f2539a = i5;
        this.f2540b = iVar;
    }

    @Override // z0.f
    public final void a(n nVar) {
        int i5 = this.f2539a;
        this.f2540b.getClass();
    }

    @Override // z0.i
    public final boolean s(n nVar) {
        i iVar = this.f2540b;
        s3.f fVar = iVar.p;
        if (fVar != null) {
            o2.a aVar = (o2.a) iVar.f2581m.f2077b.get(nVar);
            if (aVar.c() > 0) {
                y0 k5 = z3.d.k(((s[]) aVar.b().toArray(new s[0]))[0].f2844b, aVar);
                j jVar = new j(28, 0);
                StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onClusterTap");
                f.e eVar = fVar.c;
                sb.append((String) eVar.c);
                String sb2 = sb.toString();
                new w((j3.f) eVar.f1222b, sb2, c0.f2655d, null).h(new ArrayList(Collections.singletonList(k5)), new z(jVar, sb2, 14));
            }
        }
        return false;
    }

    @Override // z0.e
    public final void z(n nVar) {
        this.f2540b.getClass();
    }
}
