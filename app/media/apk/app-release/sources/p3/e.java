package p3;

import f1.h;
import j3.g;
import java.util.HashMap;
/* loaded from: classes.dex */
public final /* synthetic */ class e implements f1.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f2446a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g f2447b;

    public /* synthetic */ e(f fVar, g gVar) {
        this.f2446a = fVar;
        this.f2447b = gVar;
    }

    @Override // f1.d
    public final void c(h hVar) {
        Exception exc;
        f fVar = this.f2446a;
        fVar.getClass();
        HashMap hashMap = new HashMap();
        if (hVar.i() == null && ((o3.h) hVar.j()).f2334a == null) {
            if (hVar.j() != null) {
                hashMap.put("complete", Boolean.TRUE);
            }
        } else {
            if (hVar.i() != null) {
                exc = hVar.i();
            } else {
                exc = ((o3.h) hVar.j()).f2334a;
            }
            l1.h hVar2 = fVar.f2449b.f639g;
            hVar2.a();
            hashMap.put("appName", hVar2.f1917b);
            hashMap.put("error", t0.a.s(exc));
        }
        fVar.f2454h.post(new n3.e(this.f2447b, 3, hashMap));
    }
}
