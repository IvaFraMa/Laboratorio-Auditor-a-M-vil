package s3;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public final class f implements z0.a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2686a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f2687b = new HashMap();
    public final f.e c;

    /* renamed from: d  reason: collision with root package name */
    public r2.b f2688d;

    /* renamed from: e  reason: collision with root package name */
    public z0.m f2689e;

    /* renamed from: f  reason: collision with root package name */
    public i f2690f;

    /* renamed from: g  reason: collision with root package name */
    public i f2691g;

    public f(Context context, f.e eVar) {
        this.f2686a = context;
        this.c = eVar;
    }

    public final void a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((z0) it.next()).f2907a;
            z0.m mVar = this.f2689e;
            r2.b bVar = this.f2688d;
            Context context = this.f2686a;
            o2.d dVar = new o2.d(context, mVar, bVar);
            e eVar = new e(context, this.f2689e, dVar, this);
            q2.i iVar = (q2.i) dVar.f2298e;
            iVar.p = null;
            iVar.f2584q = null;
            dVar.c.b();
            dVar.f2296b.b();
            o2.d dVar2 = ((q2.i) dVar.f2298e).c;
            r2.a aVar = dVar2.f2296b;
            aVar.f2628e = null;
            aVar.c = null;
            aVar.f2627d = null;
            r2.a aVar2 = dVar2.c;
            aVar2.f2628e = null;
            aVar2.c = null;
            aVar2.f2627d = null;
            dVar.f2298e = eVar;
            eVar.c();
            q2.a aVar3 = dVar.f2298e;
            ((q2.i) aVar3).p = dVar.f2304k;
            aVar3.getClass();
            dVar.f2298e.getClass();
            q2.a aVar4 = dVar.f2298e;
            ((q2.i) aVar4).f2584q = dVar.f2303j;
            aVar4.getClass();
            dVar.f2298e.getClass();
            dVar.a();
            i iVar2 = this.f2690f;
            dVar.f2304k = this;
            q2.i iVar3 = (q2.i) dVar.f2298e;
            iVar3.p = this;
            dVar.f2303j = iVar2;
            iVar3.f2584q = iVar2;
            this.f2687b.put(str, dVar);
        }
    }

    @Override // z0.a
    public final void x() {
        for (Map.Entry entry : this.f2687b.entrySet()) {
            ((o2.d) entry.getValue()).x();
        }
    }
}
