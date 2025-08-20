package s3;

import android.content.Context;
/* loaded from: classes.dex */
public final class e extends q2.i {

    /* renamed from: t  reason: collision with root package name */
    public final f f2676t;

    public e(Context context, z0.m mVar, o2.d dVar, f fVar) {
        super(context, mVar, dVar);
        this.f2676t = fVar;
    }

    @Override // q2.i
    public final void d(o2.b bVar, b1.o oVar) {
        b1.o oVar2 = ((s) bVar).f2843a;
        oVar.f360o = oVar2.f360o;
        float f6 = oVar2.f352g;
        float f7 = oVar2.f353h;
        oVar.f352g = f6;
        oVar.f353h = f7;
        oVar.f354i = oVar2.f354i;
        oVar.f356k = oVar2.f356k;
        oVar.f351f = oVar2.f351f;
        float f8 = oVar2.f358m;
        float f9 = oVar2.f359n;
        oVar.f358m = f8;
        oVar.f359n = f9;
        oVar.f349d = oVar2.f349d;
        oVar.f350e = oVar2.f350e;
        oVar.a(oVar2.c);
        oVar.f357l = oVar2.f357l;
        oVar.f355j = oVar2.f355j;
        oVar.p = oVar2.p;
    }

    @Override // q2.i
    public final void e(o2.b bVar, b1.n nVar) {
        s sVar = (s) bVar;
        i iVar = this.f2676t.f2691g;
        if (iVar != null) {
            v vVar = iVar.f2744s;
            vVar.getClass();
            if (vVar.f2868a.get(sVar.c) == sVar) {
                boolean z5 = sVar.f2845d;
                String str = sVar.c;
                vVar.f2869b.put(str, new t(nVar, z5));
                vVar.c.put(nVar.a(), str);
            }
        }
    }
}
